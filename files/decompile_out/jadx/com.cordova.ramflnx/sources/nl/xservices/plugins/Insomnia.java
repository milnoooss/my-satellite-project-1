package nl.xservices.plugins;

import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class Insomnia extends CordovaPlugin {
    private static final String ACTION_ALLOW_SLEEP_AGAIN = "allowSleepAgain";
    private static final String ACTION_KEEP_AWAKE = "keepAwake";

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        try {
            if ("keepAwake".equals(action)) {
                this.cordova.getActivity().runOnUiThread(new 1(callbackContext));
                return true;
            }
            if (!"allowSleepAgain".equals(action)) {
                callbackContext.error("insomnia." + action + " is not a supported function. Did you mean 'keepAwake'?");
                return false;
            }
            this.cordova.getActivity().runOnUiThread(new 2(callbackContext));
            return true;
        } catch (Exception e) {
            callbackContext.error(e.getMessage());
            return false;
        }
    }

    class 1 implements Runnable {
        final /* synthetic */ CallbackContext val$callbackContext;

        1(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run() {
            Insomnia.this.cordova.getActivity().getWindow().addFlags(128);
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
        }
    }

    class 2 implements Runnable {
        final /* synthetic */ CallbackContext val$callbackContext;

        2(CallbackContext callbackContext) {
            this.val$callbackContext = callbackContext;
        }

        public void run() {
            Insomnia.this.cordova.getActivity().getWindow().clearFlags(128);
            this.val$callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK));
        }
    }
}
