package org.cloudsky.cordovaPlugins;

import android.content.Context;
import android.content.Intent;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes11.dex */
public class ZBar extends CordovaPlugin {
    private static int SCAN_CODE = 1;
    private boolean isInProgress = false;
    private CallbackContext scanCallbackContext;

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if (!action.equals("scan")) {
            return false;
        }
        if (this.isInProgress) {
            callbackContext.error("A scan is already in progress!");
        } else {
            this.isInProgress = true;
            this.scanCallbackContext = callbackContext;
            JSONObject params = args.optJSONObject(0);
            Context appCtx = this.cordova.getActivity().getApplicationContext();
            Intent scanIntent = new Intent(appCtx, ZBarScannerActivity.class);
            scanIntent.putExtra("params", params.toString());
            this.cordova.startActivityForResult(this, scanIntent, SCAN_CODE);
        }
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent result) {
        if (requestCode == SCAN_CODE) {
            switch (resultCode) {
                case -1:
                    String barcodeValue = result.getStringExtra("qrValue");
                    this.scanCallbackContext.success(barcodeValue);
                    break;
                case 0:
                    this.scanCallbackContext.error("cancelled");
                    break;
                case 1:
                default:
                    this.scanCallbackContext.error("Unknown error");
                    break;
                case 2:
                    this.scanCallbackContext.error("Scan failed due to an error");
                    break;
            }
            this.isInProgress = false;
            this.scanCallbackContext = null;
        }
    }
}
