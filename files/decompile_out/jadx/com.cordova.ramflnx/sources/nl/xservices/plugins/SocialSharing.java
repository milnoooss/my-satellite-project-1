package nl.xservices.plugins;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.LabeledIntent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Parcelable;
import android.text.Html;
import android.util.Base64;
import android.widget.Toast;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class SocialSharing extends CordovaPlugin {
    private static final String ACTION_AVAILABLE_EVENT = "available";
    private static final String ACTION_CAN_SHARE_VIA = "canShareVia";
    private static final String ACTION_CAN_SHARE_VIA_EMAIL = "canShareViaEmail";
    private static final String ACTION_SHARE_EVENT = "share";
    private static final String ACTION_SHARE_VIA = "shareVia";
    private static final String ACTION_SHARE_VIA_EMAIL_EVENT = "shareViaEmail";
    private static final String ACTION_SHARE_VIA_FACEBOOK_EVENT = "shareViaFacebook";
    private static final String ACTION_SHARE_VIA_FACEBOOK_WITH_PASTEMESSAGEHINT = "shareViaFacebookWithPasteMessageHint";
    private static final String ACTION_SHARE_VIA_INSTAGRAM_EVENT = "shareViaInstagram";
    private static final String ACTION_SHARE_VIA_SMS_EVENT = "shareViaSMS";
    private static final String ACTION_SHARE_VIA_TWITTER_EVENT = "shareViaTwitter";
    private static final String ACTION_SHARE_VIA_WHATSAPP_EVENT = "shareViaWhatsApp";
    private static final String ACTION_SHARE_WITH_OPTIONS_EVENT = "shareWithOptions";
    private static final int ACTIVITY_CODE_SENDVIAEMAIL = 3;
    private static final int ACTIVITY_CODE_SENDVIAWHATSAPP = 4;
    private static final int ACTIVITY_CODE_SEND__BOOLRESULT = 1;
    private static final int ACTIVITY_CODE_SEND__OBJECT = 2;
    private static final Map MIME_Map = new HashMap();
    private CallbackContext _callbackContext;
    private String pasteMessage;

    static /* bridge */ /* synthetic */ String -$$Nest$fgetpasteMessage(SocialSharing socialSharing) {
        return socialSharing.pasteMessage;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mcopyHintToClipboard(SocialSharing socialSharing, String str, String str2) {
        socialSharing.copyHintToClipboard(str, str2);
    }

    static /* bridge */ /* synthetic */ ActivityInfo -$$Nest$mgetActivity(SocialSharing socialSharing, CallbackContext callbackContext, Intent intent, String str, String str2) {
        return socialSharing.getActivity(callbackContext, intent, str, str2);
    }

    static /* bridge */ /* synthetic */ String -$$Nest$mgetDownloadDir(SocialSharing socialSharing) {
        return socialSharing.getDownloadDir();
    }

    static /* bridge */ /* synthetic */ Uri -$$Nest$mgetFileUriAndSetType(SocialSharing socialSharing, Intent intent, String str, String str2, String str3, int i) {
        return socialSharing.getFileUriAndSetType(intent, str, str2, str3, i);
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mshowPasteMessage(SocialSharing socialSharing, String str) {
        socialSharing.showPasteMessage(str);
    }

    static /* bridge */ /* synthetic */ boolean -$$Nest$smnotEmpty(String str) {
        return notEmpty(str);
    }

    static /* bridge */ /* synthetic */ String[] -$$Nest$smtoStringArray(JSONArray jSONArray) {
        return toStringArray(jSONArray);
    }

    private abstract class SocialSharingRunnable implements Runnable {
        public CallbackContext callbackContext;

        SocialSharingRunnable(CallbackContext cb) {
            this.callbackContext = cb;
        }
    }

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        this._callbackContext = callbackContext;
        this.pasteMessage = null;
        if ("available".equals(action)) {
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
            return true;
        }
        if ("share".equals(action)) {
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), null, null, false, true);
        }
        if ("shareWithOptions".equals(action)) {
            return shareWithOptions(callbackContext, args.getJSONObject(0));
        }
        if ("shareViaTwitter".equals(action)) {
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), "twitter", null, false, true);
        }
        if ("shareViaFacebook".equals(action)) {
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.isNull(3) ? args.getJSONArray(2) : new JSONArray(), args.getString(3), "com.facebook.katana", null, false, true, "com.facebook.composer.shareintent");
        }
        if ("shareViaFacebookWithPasteMessageHint".equals(action)) {
            this.pasteMessage = args.getString(4);
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.isNull(3) ? args.getJSONArray(2) : new JSONArray(), args.getString(3), "com.facebook.katana", null, false, true, "com.facebook.composer.shareintent");
        }
        if ("shareViaWhatsApp".equals(action)) {
            if (notEmpty(args.getString(4))) {
                return shareViaWhatsAppDirectly(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), args.getString(4));
            }
            if (notEmpty(args.getString(5))) {
                return shareViaWhatsAppDirectly(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), args.getString(5));
            }
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), "whatsapp", null, false, true);
        }
        if ("shareViaInstagram".equals(action)) {
            if (notEmpty(args.getString(0))) {
                copyHintToClipboard(args.getString(0), "Instagram paste message");
            }
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), "com.instagram.android", null, false, true, "com.instagram.share.handleractivity.ShareHandlerActivity");
        }
        if ("canShareVia".equals(action)) {
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), args.getString(4), null, true, true);
        }
        if ("canShareViaEmail".equals(action)) {
            if (isEmailAvailable()) {
                callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
                return true;
            }
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, "not available"));
            return false;
        }
        if ("shareVia".equals(action)) {
            return doSendIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.getString(3), args.getString(4), null, false, true);
        }
        if ("shareViaSMS".equals(action)) {
            return invokeSMSIntent(callbackContext, args.getJSONObject(0), args.getString(1));
        }
        if (!"shareViaEmail".equals(action)) {
            callbackContext.error("socialSharing." + action + " is not a supported function. Did you mean 'share'?");
            return false;
        }
        return invokeEmailIntent(callbackContext, args.getString(0), args.getString(1), args.getJSONArray(2), args.isNull(3) ? null : args.getJSONArray(3), args.isNull(4) ? null : args.getJSONArray(4), args.isNull(5) ? null : args.getJSONArray(5));
    }

    private boolean isEmailAvailable() {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", "someone@domain.com", (String) null));
        return this.cordova.getActivity().getPackageManager().queryIntentActivities(intent, 0).size() > 0;
    }

    class 1 extends SocialSharingRunnable {
        final /* synthetic */ JSONArray val$bcc;
        final /* synthetic */ JSONArray val$cc;
        final /* synthetic */ JSONArray val$files;
        final /* synthetic */ String val$message;
        final /* synthetic */ SocialSharing val$plugin;
        final /* synthetic */ String val$subject;
        final /* synthetic */ JSONArray val$to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        1(CallbackContext cb, String str, String str2, JSONArray jSONArray, JSONArray jSONArray2, JSONArray jSONArray3, JSONArray jSONArray4, SocialSharing socialSharing) {
            super(cb);
            this.val$message = str;
            this.val$subject = str2;
            this.val$to = jSONArray;
            this.val$cc = jSONArray2;
            this.val$bcc = jSONArray3;
            this.val$files = jSONArray4;
            this.val$plugin = socialSharing;
        }

        public void run() {
            String dir;
            Intent draft = new Intent("android.intent.action.SENDTO");
            if (SocialSharing.-$$Nest$smnotEmpty(this.val$message)) {
                Pattern htmlPattern = Pattern.compile(".*\\<[^>]+>.*", 32);
                if (htmlPattern.matcher(this.val$message).matches()) {
                    draft.putExtra("android.intent.extra.TEXT", Html.fromHtml(this.val$message));
                    draft.setType("text/html");
                } else {
                    draft.putExtra("android.intent.extra.TEXT", this.val$message);
                    draft.setType("text/plain");
                }
            }
            if (SocialSharing.-$$Nest$smnotEmpty(this.val$subject)) {
                draft.putExtra("android.intent.extra.SUBJECT", this.val$subject);
            }
            try {
                if (this.val$to != null && this.val$to.length() > 0) {
                    draft.putExtra("android.intent.extra.EMAIL", SocialSharing.-$$Nest$smtoStringArray(this.val$to));
                }
                if (this.val$cc != null && this.val$cc.length() > 0) {
                    draft.putExtra("android.intent.extra.CC", SocialSharing.-$$Nest$smtoStringArray(this.val$cc));
                }
                if (this.val$bcc != null && this.val$bcc.length() > 0) {
                    draft.putExtra("android.intent.extra.BCC", SocialSharing.-$$Nest$smtoStringArray(this.val$bcc));
                }
                if (this.val$files.length() > 0 && (dir = SocialSharing.-$$Nest$mgetDownloadDir(SocialSharing.this)) != null) {
                    ArrayList<Uri> fileUris = new ArrayList<>();
                    for (int i = 0; i < this.val$files.length(); i++) {
                        Uri fileUri = FileProvider.getUriForFile(SocialSharing.this.webView.getContext(), SocialSharing.this.cordova.getActivity().getPackageName() + ".sharing.provider", new File(SocialSharing.-$$Nest$mgetFileUriAndSetType(SocialSharing.this, draft, dir, this.val$files.getString(i), this.val$subject, i).getPath()));
                        if (fileUri != null) {
                            fileUris.add(fileUri);
                        }
                    }
                    if (!fileUris.isEmpty()) {
                        draft.putExtra("android.intent.extra.STREAM", fileUris);
                    }
                }
                draft.addFlags(268435456);
                draft.setData(Uri.parse("mailto:"));
                List<ResolveInfo> emailAppList = SocialSharing.this.cordova.getActivity().getPackageManager().queryIntentActivities(draft, 0);
                ArrayList arrayList = new ArrayList();
                for (ResolveInfo info : emailAppList) {
                    draft.setAction("android.intent.action.SEND_MULTIPLE");
                    draft.setType("application/octet-stream");
                    draft.setComponent(new ComponentName(info.activityInfo.packageName, info.activityInfo.name));
                    arrayList.add(new LabeledIntent(draft, info.activityInfo.packageName, info.loadLabel(SocialSharing.this.cordova.getActivity().getPackageManager()), info.icon));
                }
                Intent emailAppLists = Intent.createChooser((Intent) arrayList.remove(arrayList.size() - 1), "Choose Email App");
                emailAppLists.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new LabeledIntent[arrayList.size()]));
                SocialSharing.this.cordova.getActivity().runOnUiThread(new 1(emailAppLists));
            } catch (Exception e) {
                this.callbackContext.error(e.getMessage());
            }
        }

        class 1 implements Runnable {
            final /* synthetic */ Intent val$emailAppLists;

            1(Intent intent) {
                this.val$emailAppLists = intent;
            }

            public void run() {
                SocialSharing.this.cordova.startActivityForResult(1.this.val$plugin, this.val$emailAppLists, 3);
            }
        }
    }

    private boolean invokeEmailIntent(CallbackContext callbackContext, String message, String subject, JSONArray to, JSONArray cc, JSONArray bcc, JSONArray files) throws JSONException {
        this.cordova.getThreadPool().execute(new 1(callbackContext, message, subject, to, cc, bcc, files, this));
        return true;
    }

    private String getDownloadDir() throws IOException {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return null;
        }
        String dir = this.webView.getContext().getExternalFilesDir((String) null) + "/socialsharing-downloads";
        createOrCleanDir(dir);
        return dir;
    }

    private boolean shareWithOptions(CallbackContext callbackContext, JSONObject jsonObject) {
        return doSendIntent(callbackContext, jsonObject.optString("message", (String) null), jsonObject.optString("subject", (String) null), jsonObject.optJSONArray("files") == null ? new JSONArray() : jsonObject.optJSONArray("files"), jsonObject.optString("url", (String) null), jsonObject.optString("appPackageName", (String) null), jsonObject.optString("chooserTitle", (String) null), false, false);
    }

    private boolean doSendIntent(CallbackContext callbackContext, String msg, String subject, JSONArray files, String url, String appPackageName, String chooserTitle, boolean peek, boolean boolResult) {
        return doSendIntent(callbackContext, msg, subject, files, url, appPackageName, chooserTitle, peek, boolResult, null);
    }

    private boolean doSendIntent(CallbackContext callbackContext, String msg, String subject, JSONArray files, String url, String appPackageName, String chooserTitle, boolean peek, boolean boolResult, String appName) {
        CordovaInterface mycordova = this.cordova;
        this.cordova.getThreadPool().execute(new 2(callbackContext, msg, files, subject, url, appPackageName, appName, peek, mycordova, this, chooserTitle, boolResult));
        return true;
    }

    class 2 extends SocialSharingRunnable {
        final /* synthetic */ String val$appName;
        final /* synthetic */ String val$appPackageName;
        final /* synthetic */ boolean val$boolResult;
        final /* synthetic */ String val$chooserTitle;
        final /* synthetic */ JSONArray val$files;
        final /* synthetic */ String val$msg;
        final /* synthetic */ CordovaInterface val$mycordova;
        final /* synthetic */ boolean val$peek;
        final /* synthetic */ CordovaPlugin val$plugin;
        final /* synthetic */ String val$subject;
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        2(CallbackContext cb, String str, JSONArray jSONArray, String str2, String str3, String str4, String str5, boolean z, CordovaInterface cordovaInterface, CordovaPlugin cordovaPlugin, String str6, boolean z2) {
            super(cb);
            this.val$msg = str;
            this.val$files = jSONArray;
            this.val$subject = str2;
            this.val$url = str3;
            this.val$appPackageName = str4;
            this.val$appName = str5;
            this.val$peek = z;
            this.val$mycordova = cordovaInterface;
            this.val$plugin = cordovaPlugin;
            this.val$chooserTitle = str6;
            this.val$boolResult = z2;
        }

        public void run() {
            String message = this.val$msg;
            boolean hasMultipleAttachments = this.val$files.length() > 1;
            Intent sendIntent = new Intent(hasMultipleAttachments ? "android.intent.action.SEND_MULTIPLE" : "android.intent.action.SEND");
            Intent receiverIntent = new Intent(SocialSharing.this.cordova.getActivity().getApplicationContext(), ShareChooserPendingIntent.class);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(SocialSharing.this.cordova.getActivity().getApplicationContext(), 0, receiverIntent, 201326592);
            sendIntent.addFlags(524288);
            try {
                if (this.val$files.length() > 0 && !"".equals(this.val$files.getString(0))) {
                    String dir = SocialSharing.-$$Nest$mgetDownloadDir(SocialSharing.this);
                    if (dir != null) {
                        ArrayList<Uri> fileUris = new ArrayList<>();
                        Uri fileUri = null;
                        int i = 0;
                        while (i < this.val$files.length()) {
                            int i2 = i;
                            Uri fileUri2 = SocialSharing.-$$Nest$mgetFileUriAndSetType(SocialSharing.this, sendIntent, dir, this.val$files.getString(i), this.val$subject, i2);
                            fileUri = FileProvider.getUriForFile(SocialSharing.this.webView.getContext(), SocialSharing.this.cordova.getActivity().getPackageName() + ".sharing.provider", new File(fileUri2.getPath()));
                            fileUris.add(fileUri);
                            i = i2 + 1;
                        }
                        Uri fileUri3 = fileUri;
                        if (!fileUris.isEmpty()) {
                            if (hasMultipleAttachments) {
                                sendIntent.putExtra("android.intent.extra.STREAM", fileUris);
                            } else {
                                sendIntent.putExtra("android.intent.extra.STREAM", fileUri3);
                            }
                        }
                    } else {
                        sendIntent.setType("text/plain");
                    }
                } else {
                    sendIntent.setType("text/plain");
                }
            } catch (Exception e) {
                this.callbackContext.error(e.getMessage());
            }
            if (SocialSharing.-$$Nest$smnotEmpty(this.val$subject)) {
                sendIntent.putExtra("android.intent.extra.SUBJECT", this.val$subject);
            }
            if (SocialSharing.-$$Nest$smnotEmpty(this.val$url)) {
                message = SocialSharing.-$$Nest$smnotEmpty(message) ? message + " " + this.val$url : this.val$url;
            }
            if (SocialSharing.-$$Nest$smnotEmpty(message)) {
                sendIntent.putExtra("android.intent.extra.TEXT", message);
            }
            sendIntent.addFlags(268435456);
            if (this.val$appPackageName != null) {
                String packageName = this.val$appPackageName;
                String passedActivityName = null;
                if (packageName.contains("/")) {
                    String[] items = this.val$appPackageName.split("/");
                    packageName = items[0];
                    passedActivityName = items[1];
                }
                ActivityInfo activity = SocialSharing.-$$Nest$mgetActivity(SocialSharing.this, this.callbackContext, sendIntent, packageName, this.val$appName);
                if (activity != null) {
                    if (this.val$peek) {
                        this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
                        return;
                    }
                    sendIntent.addCategory("android.intent.category.LAUNCHER");
                    sendIntent.setComponent(new ComponentName(activity.applicationInfo.packageName, passedActivityName != null ? passedActivityName : activity.name));
                    SocialSharing.this.cordova.getActivity().runOnUiThread(new 1(sendIntent));
                    if (SocialSharing.-$$Nest$fgetpasteMessage(SocialSharing.this) != null) {
                        new Timer().schedule(new 2(), 2000L);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.val$peek) {
                SocialSharing.this.cordova.getActivity().runOnUiThread(new 3(sendIntent, pendingIntent));
            } else {
                this.callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
            }
        }

        class 1 implements Runnable {
            final /* synthetic */ Intent val$sendIntent;

            1(Intent intent) {
                this.val$sendIntent = intent;
            }

            public void run() {
                2.this.val$mycordova.startActivityForResult(2.this.val$plugin, this.val$sendIntent, 0);
            }
        }

        class 2 extends TimerTask {
            2() {
            }

            class 1 implements Runnable {
                1() {
                }

                public void run() {
                    SocialSharing.-$$Nest$mcopyHintToClipboard(SocialSharing.this, 2.this.val$msg, SocialSharing.-$$Nest$fgetpasteMessage(SocialSharing.this));
                    SocialSharing.-$$Nest$mshowPasteMessage(SocialSharing.this, SocialSharing.-$$Nest$fgetpasteMessage(SocialSharing.this));
                }
            }

            public void run() {
                SocialSharing.this.cordova.getActivity().runOnUiThread(new 1());
            }
        }

        class 3 implements Runnable {
            final /* synthetic */ PendingIntent val$pendingIntent;
            final /* synthetic */ Intent val$sendIntent;

            3(Intent intent, PendingIntent pendingIntent) {
                this.val$sendIntent = intent;
                this.val$pendingIntent = pendingIntent;
            }

            public void run() {
                Intent chooseIntent = Intent.createChooser(this.val$sendIntent, 2.this.val$chooserTitle, this.val$pendingIntent.getIntentSender());
                2.this.val$mycordova.startActivityForResult(2.this.val$plugin, chooseIntent, 2.this.val$boolResult ? 1 : 2);
            }
        }
    }

    private void copyHintToClipboard(String msg, String label) {
        ClipboardManager clipboard = (ClipboardManager) this.cordova.getActivity().getSystemService("clipboard");
        ClipData clip = ClipData.newPlainText(label, msg);
        clipboard.setPrimaryClip(clip);
    }

    private void showPasteMessage(String label) {
        Toast toast = Toast.makeText(this.webView.getContext(), label, 1);
        toast.setGravity(17, 0, 0);
        toast.show();
    }

    private Uri getFileUriAndSetType(Intent sendIntent, String dir, String image, String subject, int nthFile) throws IOException {
        String fileName;
        String localImage = image;
        if (image.endsWith("mp4") || image.endsWith("mov") || image.endsWith("3gp")) {
            sendIntent.setType("video/*");
        } else if (image.endsWith("mp3")) {
            sendIntent.setType("audio/x-mpeg");
        } else {
            sendIntent.setType("image/*");
        }
        if (image.startsWith("http") || image.startsWith("www/")) {
            String filename = getFileName(image);
            localImage = "file://" + dir + "/" + filename.replaceAll("[^a-zA-Z0-9._-]", "");
            if (!image.startsWith("http")) {
                saveFile(getBytes(this.webView.getContext().getAssets().open(image)), dir, filename);
            } else {
                URLConnection connection = new URL(image).openConnection();
                String disposition = connection.getHeaderField("Content-Disposition");
                if (disposition != null) {
                    Pattern dispositionPattern = Pattern.compile("filename=([^;]+)");
                    Matcher matcher = dispositionPattern.matcher(disposition);
                    if (matcher.find()) {
                        filename = matcher.group(1).replaceAll("[^a-zA-Z0-9._-]", "");
                        if (filename.length() == 0) {
                            filename = "file";
                        }
                        localImage = "file://" + dir + "/" + filename;
                    }
                }
                saveFile(getBytes(connection.getInputStream()), dir, filename);
                String fileType = getMIMEType(image);
                sendIntent.setType(fileType);
            }
        } else if (image.startsWith("data:")) {
            if (!image.contains(";base64,")) {
                sendIntent.setType("text/plain");
                return null;
            }
            String encodedImg = image.substring(image.indexOf(";base64,") + 8);
            if (!image.contains("data:image/")) {
                sendIntent.setType(image.substring(image.indexOf("data:") + 5, image.indexOf(";base64")));
            }
            String imgExtension = image.substring(image.indexOf("/") + 1, image.indexOf(";base64"));
            if (notEmpty(subject)) {
                fileName = sanitizeFilename(subject) + (nthFile != 0 ? "_" + nthFile : "") + "." + imgExtension;
            } else {
                fileName = "file" + (nthFile != 0 ? "_" + nthFile : "") + "." + imgExtension;
            }
            saveFile(Base64.decode(encodedImg, 0), dir, fileName);
            localImage = "file://" + dir + "/" + fileName;
        } else if (image.startsWith("df:")) {
            if (!image.contains(";base64,")) {
                sendIntent.setType("text/plain");
                return null;
            }
            String fileName2 = image.substring(image.indexOf("df:") + 3, image.indexOf(";data:"));
            String fileType2 = image.substring(image.indexOf(";data:") + 6, image.indexOf(";base64,"));
            String encodedImg2 = image.substring(image.indexOf(";base64,") + 8);
            sendIntent.setType(fileType2);
            saveFile(Base64.decode(encodedImg2, 0), dir, sanitizeFilename(fileName2));
            localImage = "file://" + dir + "/" + sanitizeFilename(fileName2);
        } else {
            if (!image.startsWith("file://")) {
                throw new IllegalArgumentException("URL_NOT_SUPPORTED");
            }
            String type = getMIMEType(image);
            sendIntent.setType(type);
        }
        return Uri.parse(localImage);
    }

    private String getMIMEType(String fileName) {
        int dotIndex = fileName.lastIndexOf(".");
        if (dotIndex == -1) {
            return "*/*";
        }
        String end = fileName.substring(dotIndex + 1, fileName.length()).toLowerCase();
        String fromMap = (String) MIME_Map.get(end);
        return fromMap == null ? "*/*" : fromMap;
    }

    static {
        MIME_Map.put("3gp", "video/3gpp");
        MIME_Map.put("apk", "application/vnd.android.package-archive");
        MIME_Map.put("asf", "video/x-ms-asf");
        MIME_Map.put("avi", "video/x-msvideo");
        MIME_Map.put("bin", "application/octet-stream");
        MIME_Map.put("bmp", "image/bmp");
        MIME_Map.put("c", "text/plain");
        MIME_Map.put("class", "application/octet-stream");
        MIME_Map.put("conf", "text/plain");
        MIME_Map.put("cpp", "text/plain");
        MIME_Map.put("doc", "application/msword");
        MIME_Map.put("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        MIME_Map.put("xls", "application/vnd.ms-excel");
        MIME_Map.put("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        MIME_Map.put("exe", "application/octet-stream");
        MIME_Map.put("gif", "image/gif");
        MIME_Map.put("gtar", "application/x-gtar");
        MIME_Map.put("gz", "application/x-gzip");
        MIME_Map.put("h", "text/plain");
        MIME_Map.put("htm", "text/html");
        MIME_Map.put("html", "text/html");
        MIME_Map.put("jar", "application/java-archive");
        MIME_Map.put("java", "text/plain");
        MIME_Map.put("jpeg", "image/jpeg");
        MIME_Map.put("jpg", "image/*");
        MIME_Map.put("js", "application/x-javascript");
        MIME_Map.put("log", "text/plain");
        MIME_Map.put("m3u", "audio/x-mpegurl");
        MIME_Map.put("m4a", "audio/mp4a-latm");
        MIME_Map.put("m4b", "audio/mp4a-latm");
        MIME_Map.put("m4p", "audio/mp4a-latm");
        MIME_Map.put("m4u", "video/vnd.mpegurl");
        MIME_Map.put("m4v", "video/x-m4v");
        MIME_Map.put("mov", "video/quicktime");
        MIME_Map.put("mp2", "audio/x-mpeg");
        MIME_Map.put("mp3", "audio/x-mpeg");
        MIME_Map.put("mp4", "video/mp4");
        MIME_Map.put("mpc", "application/vnd.mpohun.certificate");
        MIME_Map.put("mpe", "video/mpeg");
        MIME_Map.put("mpeg", "video/mpeg");
        MIME_Map.put("mpg", "video/mpeg");
        MIME_Map.put("mpg4", "video/mp4");
        MIME_Map.put("mpga", "audio/mpeg");
        MIME_Map.put("msg", "application/vnd.ms-outlook");
        MIME_Map.put("ogg", "audio/ogg");
        MIME_Map.put("pdf", "application/pdf");
        MIME_Map.put("png", "image/png");
        MIME_Map.put("pps", "application/vnd.ms-powerpoint");
        MIME_Map.put("ppt", "application/vnd.ms-powerpoint");
        MIME_Map.put("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
        MIME_Map.put("prop", "text/plain");
        MIME_Map.put("rc", "text/plain");
        MIME_Map.put("rmvb", "audio/x-pn-realaudio");
        MIME_Map.put("rtf", "application/rtf");
        MIME_Map.put("sh", "text/plain");
        MIME_Map.put("tar", "application/x-tar");
        MIME_Map.put("tgz", "application/x-compressed");
        MIME_Map.put("txt", "text/plain");
        MIME_Map.put("wav", "audio/x-wav");
        MIME_Map.put("wma", "audio/x-ms-wma");
        MIME_Map.put("wmv", "audio/x-ms-wmv");
        MIME_Map.put("wps", "application/vnd.ms-works");
        MIME_Map.put("xml", "text/plain");
        MIME_Map.put("z", "application/x-compress");
        MIME_Map.put("zip", "application/x-zip-compressed");
        MIME_Map.put("", "*/*");
    }

    private boolean shareViaWhatsAppDirectly(CallbackContext callbackContext, String message, String subject, JSONArray files, String url, String number) {
        if (notEmpty(url)) {
            if (notEmpty(message)) {
                message = message + " " + url;
            } else {
                message = url;
            }
        }
        String shareMessage = message;
        this.cordova.getThreadPool().execute(new 3(callbackContext, number, shareMessage, this));
        return true;
    }

    class 3 extends SocialSharingRunnable {
        final /* synthetic */ String val$number;
        final /* synthetic */ SocialSharing val$plugin;
        final /* synthetic */ String val$shareMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        3(CallbackContext cb, String str, String str2, SocialSharing socialSharing) {
            super(cb);
            this.val$number = str;
            this.val$shareMessage = str2;
            this.val$plugin = socialSharing;
        }

        public void run() {
            Intent intent = new Intent("android.intent.action.VIEW");
            try {
                intent.setData(Uri.parse("https://api.whatsapp.com/send?phone=" + this.val$number + "&text=" + URLEncoder.encode(this.val$shareMessage, "UTF-8")));
                intent.addFlags(268435456);
                SocialSharing.this.cordova.getActivity().runOnUiThread(new 1(intent));
            } catch (Exception e) {
                this.callbackContext.error(e.getMessage());
            }
        }

        class 1 implements Runnable {
            final /* synthetic */ Intent val$intent;

            1(Intent intent) {
                this.val$intent = intent;
            }

            public void run() {
                try {
                    SocialSharing.this.cordova.startActivityForResult(3.this.val$plugin, this.val$intent, 4);
                } catch (Exception e) {
                    3.this.callbackContext.error(e.getMessage());
                }
            }
        }
    }

    private boolean invokeSMSIntent(CallbackContext callbackContext, JSONObject options, String p_phonenumbers) {
        String message = options.optString("message");
        String phonenumbers = getPhoneNumbersWithManufacturerSpecificSeparators(p_phonenumbers);
        this.cordova.getThreadPool().execute(new 4(callbackContext, phonenumbers, message, null, null, this));
        return true;
    }

    class 4 extends SocialSharingRunnable {
        final /* synthetic */ String val$image;
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$phonenumbers;
        final /* synthetic */ SocialSharing val$plugin;
        final /* synthetic */ String val$subject;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        4(CallbackContext cb, String str, String str2, String str3, String str4, SocialSharing socialSharing) {
            super(cb);
            this.val$phonenumbers = str;
            this.val$message = str2;
            this.val$subject = str3;
            this.val$image = str4;
            this.val$plugin = socialSharing;
        }

        public void run() {
            Uri fileUri;
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse("smsto:" + (SocialSharing.-$$Nest$smnotEmpty(this.val$phonenumbers) ? this.val$phonenumbers : "")));
            intent.putExtra("sms_body", this.val$message);
            intent.putExtra("sms_subject", this.val$subject);
            try {
                if (this.val$image != null && !"".equals(this.val$image) && (fileUri = SocialSharing.-$$Nest$mgetFileUriAndSetType(SocialSharing.this, intent, SocialSharing.-$$Nest$mgetDownloadDir(SocialSharing.this), this.val$image, this.val$subject, 0)) != null) {
                    intent.putExtra("android.intent.extra.STREAM", fileUri);
                }
                intent.addFlags(268435456);
                SocialSharing.this.cordova.startActivityForResult(this.val$plugin, intent, 0);
            } catch (Exception e) {
                this.callbackContext.error(e.getMessage());
            }
        }
    }

    private static String getPhoneNumbersWithManufacturerSpecificSeparators(String phonenumbers) {
        char separator;
        if (notEmpty(phonenumbers)) {
            if (Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                separator = ',';
            } else {
                separator = ';';
            }
            return phonenumbers.replace(';', separator).replace(',', separator);
        }
        return null;
    }

    private ActivityInfo getActivity(CallbackContext callbackContext, Intent shareIntent, String appPackageName, String appName) {
        PackageManager pm = this.webView.getContext().getPackageManager();
        List<ResolveInfo> activityList = pm.queryIntentActivities(shareIntent, 0);
        for (ResolveInfo app : activityList) {
            if (app.activityInfo.packageName.contains(appPackageName) && (appName == null || app.activityInfo.name.contains(appName))) {
                return app.activityInfo;
            }
        }
        callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.ERROR, getShareActivities(activityList)));
        return null;
    }

    private JSONArray getShareActivities(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ResolveInfo app = (ResolveInfo) it.next();
            arrayList.add(app.activityInfo.packageName);
        }
        return new JSONArray(arrayList);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (this._callbackContext != null) {
            switch (requestCode) {
                case 1:
                    this._callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, resultCode == -1));
                    break;
                case 2:
                    JSONObject json = new JSONObject();
                    if (resultCode != -1) {
                        r0 = false;
                    }
                    try {
                        json.put("completed", r0);
                        json.put("app", ShareChooserPendingIntent.chosenComponent != null ? ShareChooserPendingIntent.chosenComponent : "");
                        this._callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, json));
                        break;
                    } catch (JSONException e) {
                        this._callbackContext.error(e.getMessage());
                        return;
                    }
                default:
                    this._callbackContext.success();
                    break;
            }
        }
    }

    private void createOrCleanDir(String downloadDir) throws IOException {
        File dir = new File(downloadDir);
        if (!dir.exists()) {
            if (!dir.mkdirs()) {
                throw new IOException("CREATE_DIRS_FAILED");
            }
        } else {
            cleanupOldFiles(dir);
        }
    }

    private static String getFileName(String url) {
        if (url.endsWith("/")) {
            url = url.substring(0, url.length() - 1);
        }
        Pattern r = Pattern.compile(".*/([^?#]+)?");
        Matcher m = r.matcher(url);
        if (m.find()) {
            return m.group(1);
        }
        return "file";
    }

    private byte[] getBytes(InputStream is) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[16384];
        while (true) {
            int nRead = is.read(data, 0, data.length);
            if (nRead != -1) {
                buffer.write(data, 0, nRead);
            } else {
                buffer.flush();
                return buffer.toByteArray();
            }
        }
    }

    private void saveFile(byte[] bytes, String dirName, String fileName) throws IOException {
        File dir = new File(dirName);
        FileOutputStream fos = new FileOutputStream(new File(dir, fileName));
        fos.write(bytes);
        fos.flush();
        fos.close();
    }

    private void cleanupOldFiles(File dir) {
        for (File f : dir.listFiles()) {
            f.delete();
        }
    }

    private static boolean notEmpty(String what) {
        return (what == null || "".equals(what) || "null".equalsIgnoreCase(what)) ? false : true;
    }

    private static String[] toStringArray(JSONArray jsonArray) throws JSONException {
        String[] result = new String[jsonArray.length()];
        for (int i = 0; i < jsonArray.length(); i++) {
            result[i] = jsonArray.getString(i);
        }
        return result;
    }

    public static String sanitizeFilename(String name) {
        return name.replaceAll("[:\\\\/*?|<> ]", "_");
    }
}
