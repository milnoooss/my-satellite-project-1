package cordova.plugins.screenorientation;

import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaPlugin;
import org.json.JSONArray;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes10.dex */
public class CDVOrientation extends CordovaPlugin {
    private static final String ANY = "any";
    private static final String LANDSCAPE = "landscape";
    private static final String LANDSCAPE_PRIMARY = "landscape-primary";
    private static final String LANDSCAPE_SECONDARY = "landscape-secondary";
    private static final String PORTRAIT = "portrait";
    private static final String PORTRAIT_PRIMARY = "portrait-primary";
    private static final String PORTRAIT_SECONDARY = "portrait-secondary";
    private static final String TAG = "YoikScreenOrientation";

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) {
        Log.d("YoikScreenOrientation", "execute action: " + action);
        if (action.equals("screenOrientation")) {
            return routeScreenOrientation(args, callbackContext);
        }
        callbackContext.error("action not recognised");
        return false;
    }

    private boolean routeScreenOrientation(JSONArray args, CallbackContext callbackContext) {
        args.optString(0);
        String orientation = args.optString(1);
        Log.d("YoikScreenOrientation", "Requested ScreenOrientation: " + orientation);
        AppCompatActivity activity = this.cordova.getActivity();
        if (orientation.equals("any")) {
            activity.setRequestedOrientation(-1);
        } else if (orientation.equals("landscape-primary")) {
            activity.setRequestedOrientation(0);
        } else if (orientation.equals("portrait-primary")) {
            activity.setRequestedOrientation(1);
        } else if (orientation.equals("landscape")) {
            activity.setRequestedOrientation(6);
        } else if (orientation.equals("portrait")) {
            activity.setRequestedOrientation(7);
        } else if (orientation.equals("landscape-secondary")) {
            activity.setRequestedOrientation(8);
        } else if (orientation.equals("portrait-secondary")) {
            activity.setRequestedOrientation(9);
        }
        callbackContext.success();
        return true;
    }
}
