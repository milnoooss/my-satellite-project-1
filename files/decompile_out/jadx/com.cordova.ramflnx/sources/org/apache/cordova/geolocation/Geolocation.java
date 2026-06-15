package org.apache.cordova.geolocation;

import android.os.Build;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.LOG;
import org.apache.cordova.PermissionHelper;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes4.dex */
public class Geolocation extends CordovaPlugin {
    CallbackContext context;
    String[] permissionsToCheck;
    String[] permissionsToRequest;
    String TAG = "GeolocationPlugin";
    String[] highAccuracyPermissions = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    String[] lowAccuracyPermissions = {"android.permission.ACCESS_COARSE_LOCATION"};

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        LOG.d(this.TAG, "We are entering execute");
        this.context = callbackContext;
        if (!action.equals("getPermission")) {
            return false;
        }
        boolean highAccuracy = args.getBoolean(0);
        this.permissionsToCheck = highAccuracy ? this.highAccuracyPermissions : this.lowAccuracyPermissions;
        this.permissionsToRequest = Build.VERSION.SDK_INT <= 31 ? this.highAccuracyPermissions : this.permissionsToCheck;
        if (hasPermisssion(this.permissionsToCheck)) {
            PluginResult r = new PluginResult(PluginResult.Status.OK, Build.VERSION.SDK_INT);
            this.context.sendPluginResult(r);
            return true;
        }
        PermissionHelper.requestPermissions(this, 0, this.permissionsToRequest);
        return true;
    }

    public void onRequestPermissionResult(int requestCode, String[] permissions, int[] grantResults) throws JSONException {
        if (this.context != null) {
            for (int i = 0; i < grantResults.length; i++) {
                int r = grantResults[i];
                String p = permissions[i];
                if (r == -1 && arrayContains(this.permissionsToCheck, p)) {
                    LOG.d(this.TAG, "Permission Denied!");
                    PluginResult result = new PluginResult(PluginResult.Status.ILLEGAL_ACCESS_EXCEPTION);
                    this.context.sendPluginResult(result);
                    return;
                }
            }
            PluginResult result2 = new PluginResult(PluginResult.Status.OK);
            this.context.sendPluginResult(result2);
        }
    }

    public boolean hasPermisssion(String[] permissions) {
        for (String p : permissions) {
            if (!PermissionHelper.hasPermission(this, p)) {
                return false;
            }
        }
        return true;
    }

    public void requestPermissions(int requestCode) {
        PermissionHelper.requestPermissions(this, requestCode, this.permissionsToRequest);
    }

    private boolean arrayContains(Object[] objArr, Object obj) {
        if (obj == null) {
            for (Object obj2 : objArr) {
                if (obj2 == null) {
                    return true;
                }
            }
        } else {
            for (Object obj3 : objArr) {
                if (obj3 == obj || obj.equals(obj3)) {
                    return true;
                }
            }
        }
        return false;
    }
}
