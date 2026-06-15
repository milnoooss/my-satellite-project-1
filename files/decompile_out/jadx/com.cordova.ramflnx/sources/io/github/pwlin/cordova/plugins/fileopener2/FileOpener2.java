package io.github.pwlin.cordova.plugins.fileopener2;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes12.dex */
public class FileOpener2 extends CordovaPlugin {
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if (action.equals("open")) {
            String fileUrl = args.getString(0);
            String contentType = args.getString(1);
            boolean openWithDefault = true;
            if (args.length() > 2) {
                openWithDefault = Boolean.valueOf(args.getBoolean(2));
            }
            _open(fileUrl, contentType, openWithDefault, callbackContext);
        } else if (action.equals("uninstall")) {
            _uninstall(args.getString(0), callbackContext);
        } else if (action.equals("appIsInstalled")) {
            JSONObject successObj = new JSONObject();
            if (_appIsInstalled(args.getString(0))) {
                successObj.put("status", PluginResult.Status.OK.ordinal());
                successObj.put("message", "Installed");
            } else {
                successObj.put("status", PluginResult.Status.NO_RESULT.ordinal());
                successObj.put("message", "Not installed");
            }
            callbackContext.success(successObj);
        } else {
            JSONObject errorObj = new JSONObject();
            errorObj.put("status", PluginResult.Status.INVALID_ACTION.ordinal());
            errorObj.put("message", "Invalid action");
            callbackContext.error(errorObj);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035 A[Catch: ActivityNotFoundException -> 0x00e4, TryCatch #0 {ActivityNotFoundException -> 0x00e4, blocks: (B:30:0x0029, B:9:0x003a, B:12:0x0044, B:14:0x0051, B:15:0x007f, B:16:0x00c1, B:18:0x00c7, B:19:0x00e0, B:26:0x00d1, B:27:0x0056, B:28:0x008a, B:8:0x0035), top: B:29:0x0029 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void _open(java.lang.String r10, java.lang.String r11, java.lang.Boolean r12, org.apache.cordova.CallbackContext r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.pwlin.cordova.plugins.fileopener2.FileOpener2._open(java.lang.String, java.lang.String, java.lang.Boolean, org.apache.cordova.CallbackContext):void");
    }

    private String _getMimeType(String url) {
        String extMimeType;
        int extensionIndex = url.lastIndexOf(46);
        if (extensionIndex <= 0 || (extMimeType = MimeTypeMap.getSingleton().getMimeTypeFromExtension(url.substring(extensionIndex + 1))) == null) {
            return "*/*";
        }
        return extMimeType;
    }

    private void _uninstall(String packageId, CallbackContext callbackContext) throws JSONException {
        if (_appIsInstalled(packageId)) {
            Intent intent = new Intent("android.intent.action.UNINSTALL_PACKAGE");
            intent.setData(Uri.parse("package:" + packageId));
            this.cordova.getActivity().startActivity(intent);
            callbackContext.success();
            return;
        }
        JSONObject errorObj = new JSONObject();
        errorObj.put("status", PluginResult.Status.ERROR.ordinal());
        errorObj.put("message", "This package is not installed");
        callbackContext.error(errorObj);
    }

    private boolean _appIsInstalled(String packageId) {
        PackageManager pm = this.cordova.getActivity().getPackageManager();
        try {
            pm.getPackageInfo(packageId, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
