package org.apache.cordova;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import java.lang.reflect.Constructor;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.cordova.CordovaWebViewEngine;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.engine.SystemWebViewEngine;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public class CordovaWebViewImpl implements CordovaWebView {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final String TAG = "CordovaWebViewImpl";
    private CoreAndroid appPlugin;
    private CordovaInterface cordova;
    protected final CordovaWebViewEngine engine;
    private boolean hasPausedEver;
    String loadedUrl;
    private View mCustomView;
    private WebChromeClient.CustomViewCallback mCustomViewCallback;
    private NativeToJsMessageQueue nativeToJsMessageQueue;
    private PluginManager pluginManager;
    private CordovaPreferences preferences;
    private CordovaResourceApi resourceApi;
    private int loadUrlTimeout = 0;
    private EngineClient engineClient = new EngineClient();
    private Set boundKeyCodes = new HashSet();

    static /* bridge */ /* synthetic */ Set -$$Nest$fgetboundKeyCodes(CordovaWebViewImpl cordovaWebViewImpl) {
        return cordovaWebViewImpl.boundKeyCodes;
    }

    static /* bridge */ /* synthetic */ CordovaInterface -$$Nest$fgetcordova(CordovaWebViewImpl cordovaWebViewImpl) {
        return cordovaWebViewImpl.cordova;
    }

    static /* bridge */ /* synthetic */ int -$$Nest$fgetloadUrlTimeout(CordovaWebViewImpl cordovaWebViewImpl) {
        return cordovaWebViewImpl.loadUrlTimeout;
    }

    static /* bridge */ /* synthetic */ View -$$Nest$fgetmCustomView(CordovaWebViewImpl cordovaWebViewImpl) {
        return cordovaWebViewImpl.mCustomView;
    }

    static /* bridge */ /* synthetic */ PluginManager -$$Nest$fgetpluginManager(CordovaWebViewImpl cordovaWebViewImpl) {
        return cordovaWebViewImpl.pluginManager;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$fputloadUrlTimeout(CordovaWebViewImpl cordovaWebViewImpl, int i) {
        cordovaWebViewImpl.loadUrlTimeout = i;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$msendJavascriptEvent(CordovaWebViewImpl cordovaWebViewImpl, String str) {
        cordovaWebViewImpl.sendJavascriptEvent(str);
    }

    public static CordovaWebViewEngine createEngine(Context context, CordovaPreferences preferences) {
        String className = preferences.getString("webview", SystemWebViewEngine.class.getCanonicalName());
        try {
            Class<?> webViewClass = Class.forName(className);
            Constructor<?> constructor = webViewClass.getConstructor(new Class[]{Context.class, CordovaPreferences.class});
            return (CordovaWebViewEngine) constructor.newInstance(new Object[]{context, preferences});
        } catch (Exception e) {
            throw new RuntimeException("Failed to create webview. ", e);
        }
    }

    public CordovaWebViewImpl(CordovaWebViewEngine cordovaWebViewEngine) {
        this.engine = cordovaWebViewEngine;
    }

    public void init(CordovaInterface cordova) {
        init(cordova, new ArrayList(), new CordovaPreferences());
    }

    public void init(CordovaInterface cordova, List list, CordovaPreferences preferences) {
        if (this.cordova != null) {
            throw new IllegalStateException();
        }
        this.cordova = cordova;
        this.preferences = preferences;
        this.pluginManager = new PluginManager(this, this.cordova, list);
        this.resourceApi = new CordovaResourceApi(this.engine.getView().getContext(), this.pluginManager);
        this.nativeToJsMessageQueue = new NativeToJsMessageQueue();
        this.nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.NoOpBridgeMode());
        this.nativeToJsMessageQueue.addBridgeMode(new NativeToJsMessageQueue.LoadUrlBridgeMode(this.engine, cordova));
        if (preferences.getBoolean("DisallowOverscroll", false)) {
            this.engine.getView().setOverScrollMode(2);
        }
        this.engine.init(this, cordova, this.engineClient, this.resourceApi, this.pluginManager, this.nativeToJsMessageQueue);
        if (!(this.engine.getView() instanceof CordovaWebViewEngine.EngineView)) {
            throw new AssertionError();
        }
        this.pluginManager.addService("CoreAndroid", "org.apache.cordova.CoreAndroid", true);
        this.pluginManager.init();
    }

    public boolean isInitialized() {
        return this.cordova != null;
    }

    public void loadUrlIntoView(String url, boolean recreatePlugins) {
        LOG.d("CordovaWebViewImpl", ">>> loadUrl(" + url + ")");
        if (url.equals("about:blank") || url.startsWith("javascript:")) {
            this.engine.loadUrl(url, false);
            return;
        }
        boolean recreatePlugins2 = recreatePlugins || this.loadedUrl == null;
        if (recreatePlugins2) {
            if (this.loadedUrl != null) {
                this.appPlugin = null;
                this.pluginManager.init();
            }
            this.loadedUrl = url;
        }
        int currentLoadUrlTimeout = this.loadUrlTimeout;
        int loadUrlTimeoutValue = this.preferences.getInteger("LoadUrlTimeoutValue", 20000);
        Runnable loadError = new 1(url);
        Runnable timeoutCheck = new 2(loadUrlTimeoutValue, currentLoadUrlTimeout, loadError);
        if (this.cordova.getActivity() != null) {
            this.cordova.getActivity().runOnUiThread(new 3(loadUrlTimeoutValue, timeoutCheck, url, recreatePlugins2));
        } else {
            LOG.d("CordovaWebViewImpl", "Cordova activity does not exist.");
        }
    }

    class 1 implements Runnable {
        final /* synthetic */ String val$url;

        1(String str) {
            this.val$url = str;
        }

        public void run() {
            CordovaWebViewImpl.this.stopLoading();
            LOG.e("CordovaWebViewImpl", "CordovaWebView: TIMEOUT ERROR!");
            JSONObject data = new JSONObject();
            try {
                data.put("errorCode", -6);
                data.put("description", "The connection to the server was unsuccessful.");
                data.put("url", this.val$url);
            } catch (JSONException e) {
            }
            CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("onReceivedError", data);
        }
    }

    class 2 implements Runnable {
        final /* synthetic */ int val$currentLoadUrlTimeout;
        final /* synthetic */ Runnable val$loadError;
        final /* synthetic */ int val$loadUrlTimeoutValue;

        2(int i, int i2, Runnable runnable) {
            this.val$loadUrlTimeoutValue = i;
            this.val$currentLoadUrlTimeout = i2;
            this.val$loadError = runnable;
        }

        public void run() {
            try {
                synchronized (this) {
                    wait(this.val$loadUrlTimeoutValue);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (CordovaWebViewImpl.-$$Nest$fgetloadUrlTimeout(CordovaWebViewImpl.this) == this.val$currentLoadUrlTimeout && CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getActivity() != null) {
                CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getActivity().runOnUiThread(this.val$loadError);
            } else if (CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getActivity() == null) {
                LOG.d("CordovaWebViewImpl", "Cordova activity does not exist.");
            }
        }
    }

    class 3 implements Runnable {
        final /* synthetic */ boolean val$_recreatePlugins;
        final /* synthetic */ int val$loadUrlTimeoutValue;
        final /* synthetic */ Runnable val$timeoutCheck;
        final /* synthetic */ String val$url;

        3(int i, Runnable runnable, String str, boolean z) {
            this.val$loadUrlTimeoutValue = i;
            this.val$timeoutCheck = runnable;
            this.val$url = str;
            this.val$_recreatePlugins = z;
        }

        public void run() {
            if (this.val$loadUrlTimeoutValue > 0) {
                CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getThreadPool().execute(this.val$timeoutCheck);
            }
            CordovaWebViewImpl.this.engine.loadUrl(this.val$url, this.val$_recreatePlugins);
        }
    }

    public void loadUrl(String url) {
        loadUrlIntoView(url, true);
    }

    public void showWebPage(String url, boolean openExternal, boolean clearHistory, Map map) {
        Intent intent;
        LOG.d("CordovaWebViewImpl", "showWebPage(%s, %b, %b, HashMap)", url, Boolean.valueOf(openExternal), Boolean.valueOf(clearHistory));
        if (clearHistory) {
            this.engine.clearHistory();
        }
        if (!openExternal) {
            if (this.pluginManager.shouldAllowNavigation(url)) {
                loadUrlIntoView(url, true);
                return;
            } else {
                LOG.w("CordovaWebViewImpl", "showWebPage: Refusing to load URL into webview since it is not in the <allow-navigation> allow list. URL=" + url);
                return;
            }
        }
        if (!this.pluginManager.shouldOpenExternalUrl(url).booleanValue()) {
            LOG.w("CordovaWebViewImpl", "showWebPage: Refusing to send intent for URL since it is not in the <allow-intent> allow list. URL=" + url);
            return;
        }
        Intent intent2 = null;
        try {
            if (url.startsWith("intent://")) {
                intent = Intent.parseUri(url, 1);
            } else {
                intent = new Intent("android.intent.action.VIEW");
                intent.addCategory("android.intent.category.BROWSABLE");
                Uri uri = Uri.parse(url);
                if ("file".equals(uri.getScheme())) {
                    intent.setDataAndType(uri, this.resourceApi.getMimeType(uri));
                } else {
                    intent.setData(uri);
                }
            }
            if (this.cordova.getActivity() != null) {
                this.cordova.getActivity().startActivity(intent);
            } else {
                LOG.d("CordovaWebViewImpl", "Cordova activity does not exist.");
            }
        } catch (URISyntaxException e) {
            LOG.e("CordovaWebViewImpl", "Error parsing url " + url, (Throwable) e);
        } catch (ActivityNotFoundException e2) {
            if (url.startsWith("intent://") && 0 != 0 && intent2.getStringExtra("browser_fallback_url") != null) {
                showWebPage(intent2.getStringExtra("browser_fallback_url"), openExternal, clearHistory, map);
            } else {
                LOG.e("CordovaWebViewImpl", "Error loading url " + url, (Throwable) e2);
            }
        }
    }

    private static class WrapperView extends FrameLayout {
        private final CordovaWebViewEngine engine;

        public WrapperView(Context context, CordovaWebViewEngine engine) {
            super(context);
            this.engine = engine;
        }

        public boolean dispatchKeyEvent(KeyEvent event) {
            boolean ret = this.engine.getView().dispatchKeyEvent(event);
            if (!ret) {
                return super.dispatchKeyEvent(event);
            }
            return ret;
        }
    }

    @Deprecated
    public void showCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        LOG.d("CordovaWebViewImpl", "showing Custom View");
        if (this.mCustomView != null) {
            callback.onCustomViewHidden();
            return;
        }
        WrapperView wrapperView = new WrapperView(getContext(), this.engine);
        wrapperView.addView(view);
        this.mCustomView = wrapperView;
        this.mCustomViewCallback = callback;
        ViewGroup parent = this.engine.getView().getParent();
        parent.addView(wrapperView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.engine.getView().setVisibility(8);
        parent.setVisibility(0);
        parent.bringToFront();
    }

    @Deprecated
    public void hideCustomView() {
        if (this.mCustomView == null) {
            return;
        }
        LOG.d("CordovaWebViewImpl", "Hiding Custom View");
        this.mCustomView.setVisibility(8);
        ViewGroup parent = this.engine.getView().getParent();
        parent.removeView(this.mCustomView);
        this.mCustomView = null;
        this.mCustomViewCallback.onCustomViewHidden();
        this.engine.getView().setVisibility(0);
        this.engine.getView().requestFocus();
    }

    @Deprecated
    public boolean isCustomViewShowing() {
        return this.mCustomView != null;
    }

    @Deprecated
    public void sendJavascript(String statement) {
        this.nativeToJsMessageQueue.addJavaScript(statement);
    }

    public void sendPluginResult(PluginResult cr, String callbackId) {
        this.nativeToJsMessageQueue.addPluginResult(cr, callbackId);
    }

    public PluginManager getPluginManager() {
        return this.pluginManager;
    }

    public CordovaPreferences getPreferences() {
        return this.preferences;
    }

    public ICordovaCookieManager getCookieManager() {
        return this.engine.getCookieManager();
    }

    public CordovaResourceApi getResourceApi() {
        return this.resourceApi;
    }

    public CordovaWebViewEngine getEngine() {
        return this.engine;
    }

    public View getView() {
        return this.engine.getView();
    }

    public Context getContext() {
        return this.engine.getView().getContext();
    }

    private void sendJavascriptEvent(String event) {
        if (this.appPlugin == null) {
            this.appPlugin = (CoreAndroid) this.pluginManager.getPlugin("CoreAndroid");
        }
        if (this.appPlugin == null) {
            LOG.w("CordovaWebViewImpl", "Unable to fire event without existing plugin");
        } else {
            this.appPlugin.fireJavascriptEvent(event);
        }
    }

    public void setButtonPlumbedToJs(int keyCode, boolean override) {
        switch (keyCode) {
            case 4:
            case 24:
            case 25:
            case 82:
                if (override) {
                    this.boundKeyCodes.add(Integer.valueOf(keyCode));
                    return;
                } else {
                    this.boundKeyCodes.remove(Integer.valueOf(keyCode));
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported keycode: " + keyCode);
        }
    }

    public boolean isButtonPlumbedToJs(int keyCode) {
        return this.boundKeyCodes.contains(Integer.valueOf(keyCode));
    }

    public Object postMessage(String id, Object data) {
        return this.pluginManager.postMessage(id, data);
    }

    public String getUrl() {
        return this.engine.getUrl();
    }

    public void stopLoading() {
        this.loadUrlTimeout++;
    }

    public boolean canGoBack() {
        return this.engine.canGoBack();
    }

    public void clearCache() {
        this.engine.clearCache();
    }

    @Deprecated
    public void clearCache(boolean b) {
        this.engine.clearCache();
    }

    public void clearHistory() {
        this.engine.clearHistory();
    }

    public boolean backHistory() {
        return this.engine.goBack();
    }

    public void onNewIntent(Intent intent) {
        if (this.pluginManager != null) {
            this.pluginManager.onNewIntent(intent);
        }
    }

    public void handlePause(boolean keepRunning) {
        if (!isInitialized()) {
            return;
        }
        this.hasPausedEver = true;
        this.pluginManager.onPause(keepRunning);
        sendJavascriptEvent("pause");
        if (!keepRunning) {
            this.engine.setPaused(true);
        }
    }

    public void handleResume(boolean keepRunning) {
        if (!isInitialized()) {
            return;
        }
        this.engine.setPaused(false);
        this.pluginManager.onResume(keepRunning);
        if (this.hasPausedEver) {
            sendJavascriptEvent("resume");
        }
    }

    public void handleStart() {
        if (!isInitialized()) {
            return;
        }
        this.pluginManager.onStart();
    }

    public void handleStop() {
        if (!isInitialized()) {
            return;
        }
        this.pluginManager.onStop();
    }

    public void handleDestroy() {
        if (!isInitialized()) {
            return;
        }
        this.loadUrlTimeout++;
        this.pluginManager.onDestroy();
        loadUrl("about:blank");
        this.engine.destroy();
        hideCustomView();
    }

    protected class EngineClient implements CordovaWebViewEngine.Client {
        protected EngineClient() {
        }

        public void clearLoadTimeoutTimer() {
            CordovaWebViewImpl cordovaWebViewImpl = CordovaWebViewImpl.this;
            CordovaWebViewImpl.-$$Nest$fputloadUrlTimeout(cordovaWebViewImpl, CordovaWebViewImpl.-$$Nest$fgetloadUrlTimeout(cordovaWebViewImpl) + 1);
        }

        public void onPageStarted(String newUrl) {
            LOG.d("CordovaWebViewImpl", "onPageDidNavigate(" + newUrl + ")");
            CordovaWebViewImpl.-$$Nest$fgetboundKeyCodes(CordovaWebViewImpl.this).clear();
            CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).onReset();
            CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("onPageStarted", newUrl);
        }

        public void onReceivedError(int errorCode, String description, String failingUrl) {
            clearLoadTimeoutTimer();
            JSONObject data = new JSONObject();
            try {
                data.put("errorCode", errorCode);
                data.put("description", description);
                data.put("url", failingUrl);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("onReceivedError", data);
        }

        public void onPageFinishedLoading(String url) {
            LOG.d("CordovaWebViewImpl", "onPageFinished(" + url + ")");
            clearLoadTimeoutTimer();
            CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("onPageFinished", url);
            if (CordovaWebViewImpl.this.engine.getView().getVisibility() != 0) {
                Thread t = new Thread(new 1());
                t.start();
            }
            if (url.equals("about:blank")) {
                CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("exit", null);
            }
        }

        class 1 implements Runnable {
            1() {
            }

            public void run() {
                try {
                    Thread.sleep(2000L);
                    if (CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getActivity() != null) {
                        CordovaWebViewImpl.-$$Nest$fgetcordova(CordovaWebViewImpl.this).getActivity().runOnUiThread(new 1());
                    } else {
                        LOG.d("CordovaWebViewImpl", "Cordova activity does not exist.");
                    }
                } catch (InterruptedException e) {
                }
            }

            class 1 implements Runnable {
                1() {
                }

                public void run() {
                    CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).postMessage("spinner", "stop");
                }
            }
        }

        public Boolean onDispatchKeyEvent(KeyEvent event) {
            int keyCode = event.getKeyCode();
            boolean isBackButton = keyCode == 4;
            if (event.getAction() == 0) {
                if ((isBackButton && CordovaWebViewImpl.-$$Nest$fgetmCustomView(CordovaWebViewImpl.this) != null) || CordovaWebViewImpl.-$$Nest$fgetboundKeyCodes(CordovaWebViewImpl.this).contains(Integer.valueOf(keyCode))) {
                    return true;
                }
                if (isBackButton) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.engine.canGoBack());
                }
                return null;
            }
            if (event.getAction() == 1) {
                if (isBackButton && CordovaWebViewImpl.-$$Nest$fgetmCustomView(CordovaWebViewImpl.this) != null) {
                    CordovaWebViewImpl.this.hideCustomView();
                    return true;
                }
                if (CordovaWebViewImpl.-$$Nest$fgetboundKeyCodes(CordovaWebViewImpl.this).contains(Integer.valueOf(keyCode))) {
                    String eventName = null;
                    switch (keyCode) {
                        case 4:
                            eventName = "backbutton";
                            break;
                        case 24:
                            eventName = "volumeupbutton";
                            break;
                        case 25:
                            eventName = "volumedownbutton";
                            break;
                        case 82:
                            eventName = "menubutton";
                            break;
                        case 84:
                            eventName = "searchbutton";
                            break;
                    }
                    if (eventName != null) {
                        CordovaWebViewImpl.-$$Nest$msendJavascriptEvent(CordovaWebViewImpl.this, eventName);
                        return true;
                    }
                    return null;
                }
                if (isBackButton) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.engine.goBack());
                }
                return null;
            }
            return null;
        }

        public boolean onNavigationAttempt(String url) {
            if (CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).onOverrideUrlLoading(url)) {
                return true;
            }
            if (CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).shouldAllowNavigation(url)) {
                return false;
            }
            if (CordovaWebViewImpl.-$$Nest$fgetpluginManager(CordovaWebViewImpl.this).shouldOpenExternalUrl(url).booleanValue()) {
                CordovaWebViewImpl.this.showWebPage(url, true, false, null);
                return true;
            }
            LOG.w("CordovaWebViewImpl", "Blocked (possibly sub-frame) navigation to non-allowed URL: " + url);
            return true;
        }
    }
}
