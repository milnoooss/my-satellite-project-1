package org.apache.cordova.engine;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.cordova.CordovaDialogsHelper;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public class SystemWebChromeClient extends WebChromeClient {
    private static final int FILECHOOSER_RESULTCODE = 5173;
    private static final String LOG_TAG = "SystemWebChromeClient";
    private long MAX_QUOTA = 104857600;
    private Context appContext;
    private CordovaDialogsHelper dialogsHelper;
    private View mCustomView;
    private WebChromeClient.CustomViewCallback mCustomViewCallback;
    private View mVideoProgressView;
    protected final SystemWebViewEngine parentEngine;

    public SystemWebChromeClient(SystemWebViewEngine parentEngine) {
        this.parentEngine = parentEngine;
        this.appContext = parentEngine.webView.getContext();
        this.dialogsHelper = new CordovaDialogsHelper(this.appContext);
    }

    class 1 implements CordovaDialogsHelper.Result {
        final /* synthetic */ JsResult val$result;

        1(JsResult jsResult) {
            this.val$result = jsResult;
        }

        public void gotResult(boolean success, String value) {
            if (success) {
                this.val$result.confirm();
            } else {
                this.val$result.cancel();
            }
        }
    }

    public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
        this.dialogsHelper.showAlert(message, new 1(result));
        return true;
    }

    class 2 implements CordovaDialogsHelper.Result {
        final /* synthetic */ JsResult val$result;

        2(JsResult jsResult) {
            this.val$result = jsResult;
        }

        public void gotResult(boolean success, String value) {
            if (success) {
                this.val$result.confirm();
            } else {
                this.val$result.cancel();
            }
        }
    }

    public boolean onJsConfirm(WebView view, String url, String message, JsResult result) {
        this.dialogsHelper.showConfirm(message, new 2(result));
        return true;
    }

    public boolean onJsPrompt(WebView view, String origin, String message, String defaultValue, JsPromptResult result) {
        String handledRet = this.parentEngine.bridge.promptOnJsPrompt(origin, message, defaultValue);
        if (handledRet != null) {
            result.confirm(handledRet);
            return true;
        }
        this.dialogsHelper.showPrompt(message, defaultValue, new 3(result));
        return true;
    }

    class 3 implements CordovaDialogsHelper.Result {
        final /* synthetic */ JsPromptResult val$result;

        3(JsPromptResult jsPromptResult) {
            this.val$result = jsPromptResult;
        }

        public void gotResult(boolean success, String value) {
            if (success) {
                this.val$result.confirm(value);
            } else {
                this.val$result.cancel();
            }
        }
    }

    public void onExceededDatabaseQuota(String url, String databaseIdentifier, long currentQuota, long estimatedSize, long totalUsedQuota, WebStorage.QuotaUpdater quotaUpdater) {
        LOG.d("SystemWebChromeClient", "onExceededDatabaseQuota estimatedSize: %d  currentQuota: %d  totalUsedQuota: %d", Long.valueOf(estimatedSize), Long.valueOf(currentQuota), Long.valueOf(totalUsedQuota));
        quotaUpdater.updateQuota(this.MAX_QUOTA);
    }

    public void onGeolocationPermissionsShowPrompt(String origin, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(origin, callback);
        callback.invoke(origin, true, false);
        CordovaPlugin geolocation = this.parentEngine.pluginManager.getPlugin("Geolocation");
        if (geolocation != null && !geolocation.hasPermisssion()) {
            geolocation.requestPermissions(0);
        }
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        this.parentEngine.getCordovaWebView().showCustomView(view, callback);
    }

    public void onHideCustomView() {
        this.parentEngine.getCordovaWebView().hideCustomView();
    }

    public View getVideoLoadingProgressView() {
        if (this.mVideoProgressView == null) {
            LinearLayout layout = new LinearLayout(this.parentEngine.getView().getContext());
            layout.setOrientation(1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            layout.setLayoutParams(layoutParams);
            ProgressBar bar = new ProgressBar(this.parentEngine.getView().getContext());
            LinearLayout.LayoutParams barLayoutParams = new LinearLayout.LayoutParams(-2, -2);
            barLayoutParams.gravity = 17;
            bar.setLayoutParams(barLayoutParams);
            layout.addView(bar);
            this.mVideoProgressView = layout;
        }
        return this.mVideoProgressView;
    }

    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Serializable serializable;
        Intent captureIntent;
        Intent fileIntent = fileChooserParams.createIntent();
        if (fileChooserParams.getMode() != 1) {
            serializable = false;
        } else {
            serializable = true;
        }
        fileIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", serializable);
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (acceptTypes.length > 1) {
            fileIntent.setType("*/*");
            fileIntent.putExtra("android.intent.extra.MIME_TYPES", acceptTypes);
        }
        Parcelable parcelable = null;
        if (!fileChooserParams.isCaptureEnabled()) {
            captureIntent = null;
        } else {
            captureIntent = new Intent("android.media.action.IMAGE_CAPTURE");
            Context context = this.parentEngine.getView().getContext();
            if (context.getPackageManager().hasSystemFeature("android.hardware.camera.any") && captureIntent.resolveActivity(context.getPackageManager()) != null) {
                try {
                    File tempFile = createTempFile(context);
                    LOG.d("SystemWebChromeClient", "Temporary photo capture file: " + tempFile);
                    parcelable = createUriForFile(context, tempFile);
                    LOG.d("SystemWebChromeClient", "Temporary photo capture URI: " + parcelable);
                    captureIntent.putExtra("output", parcelable);
                } catch (IOException e) {
                    LOG.e("SystemWebChromeClient", "Unable to create temporary file for photo capture", (Throwable) e);
                    captureIntent = null;
                }
            } else {
                LOG.w("SystemWebChromeClient", "Device does not support photo capture");
                captureIntent = null;
            }
        }
        Parcelable parcelable2 = parcelable;
        Intent chooserIntent = Intent.createChooser(fileIntent, (CharSequence) null);
        if (captureIntent != null) {
            chooserIntent.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{captureIntent});
        }
        try {
            LOG.i("SystemWebChromeClient", "Starting intent for file chooser");
            this.parentEngine.cordova.startActivityForResult(new 4(parcelable2, valueCallback), chooserIntent, 5173);
        } catch (ActivityNotFoundException e2) {
            LOG.w("SystemWebChromeClient", "No activity found to handle file chooser intent.", (Throwable) e2);
            valueCallback.onReceiveValue((Object) null);
        }
        return true;
    }

    class 4 extends CordovaPlugin {
        final /* synthetic */ Uri val$captureUri;
        final /* synthetic */ ValueCallback val$filePathsCallback;

        4(Uri uri, ValueCallback valueCallback) {
            this.val$captureUri = uri;
            this.val$filePathsCallback = valueCallback;
        }

        public void onActivityResult(int requestCode, int resultCode, Intent intent) {
            Uri[] result = null;
            if (resultCode == -1) {
                ArrayList arrayList = new ArrayList();
                if (intent != null && intent.getData() != null) {
                    LOG.v("SystemWebChromeClient", "Adding file (single): " + intent.getData());
                    arrayList.add(intent.getData());
                } else if (this.val$captureUri != null) {
                    LOG.v("SystemWebChromeClient", "Adding camera capture: " + this.val$captureUri);
                    arrayList.add(this.val$captureUri);
                } else if (intent != null && intent.getClipData() != null) {
                    ClipData clipData = intent.getClipData();
                    int count = clipData.getItemCount();
                    for (int i = 0; i < count; i++) {
                        Uri uri = clipData.getItemAt(i).getUri();
                        LOG.v("SystemWebChromeClient", "Adding file (multiple): " + uri);
                        if (uri != null) {
                            arrayList.add(uri);
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    LOG.d("SystemWebChromeClient", "Receive file chooser URL: " + arrayList.toString());
                    result = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
                }
            }
            this.val$filePathsCallback.onReceiveValue(result);
        }
    }

    private File createTempFile(Context context) throws IOException {
        File tempFile = File.createTempFile("temp", ".jpg", context.getCacheDir());
        return tempFile;
    }

    private Uri createUriForFile(Context context, File tempFile) throws IOException {
        String appId = context.getPackageName();
        Uri uri = FileProvider.getUriForFile(context, appId + ".cdv.core.file.provider", tempFile);
        return uri;
    }

    public void onPermissionRequest(PermissionRequest request) {
        LOG.d("SystemWebChromeClient", "onPermissionRequest: " + Arrays.toString(request.getResources()));
        request.grant(request.getResources());
    }

    public void destroyLastDialog() {
        this.dialogsHelper.destroyLastDialog();
    }
}
