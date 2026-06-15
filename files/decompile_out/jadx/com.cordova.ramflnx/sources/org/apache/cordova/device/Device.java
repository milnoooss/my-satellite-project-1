package org.apache.cordova.device;

import android.os.Build;
import android.provider.Settings;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes7.dex */
public class Device extends CordovaPlugin {
    private static final String ANDROID_PLATFORM = "Android";
    public static String uuid;

    public void initialize(CordovaInterface cordova, CordovaWebView webView) {
        super.initialize(cordova, webView);
        uuid = getUuid();
    }

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if ("getDeviceInfo".equals(action)) {
            JSONObject r = new JSONObject();
            r.put("uuid", uuid);
            r.put("version", getOSVersion());
            r.put("platform", getPlatform());
            r.put("model", getModel());
            r.put("manufacturer", getManufacturer());
            r.put("isVirtual", isVirtual());
            r.put("serial", getSerialNumber());
            r.put("sdkVersion", getSDKVersion());
            callbackContext.success(r);
            return true;
        }
        return false;
    }

    public String getPlatform() {
        return "Android";
    }

    public String getUuid() {
        return Settings.Secure.getString(this.cordova.getContext().getContentResolver(), "android_id");
    }

    public String getModel() {
        return Build.MODEL;
    }

    public String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public String getSerialNumber() {
        return Build.SERIAL;
    }

    public String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public String getSDKVersion() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    public boolean isVirtual() {
        return Build.FINGERPRINT.contains("generic") || Build.PRODUCT.contains("sdk");
    }
}
