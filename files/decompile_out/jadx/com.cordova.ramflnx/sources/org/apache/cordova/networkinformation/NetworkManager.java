package org.apache.cordova.networkinformation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.Locale;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes8.dex */
public class NetworkManager extends CordovaPlugin {
    public static final String CDMA = "cdma";
    public static final String CELLULAR = "cellular";
    public static final String EDGE = "edge";
    public static final String EHRPD = "ehrpd";
    public static final String FOUR_G = "4g";
    public static final String GPRS = "gprs";
    public static final String GSM = "gsm";
    public static final String HSDPA = "hsdpa";
    public static final String HSPA = "hspa";
    public static final String HSPA_PLUS = "hspa+";
    public static final String HSUPA = "hsupa";
    private static final String LOG_TAG = "NetworkManager";
    public static final String LTE = "lte";
    public static final String MOBILE = "mobile";
    public static final String ONEXRTT = "1xrtt";
    public static final String THREE_G = "3g";
    public static final String TWO_G = "2g";
    public static final String TYPE_2G = "2g";
    public static final String TYPE_3G = "3g";
    public static final String TYPE_4G = "4g";
    public static final String TYPE_ETHERNET = "ethernet";
    public static final String TYPE_ETHERNET_SHORT = "eth";
    public static final String TYPE_NONE = "none";
    public static final String TYPE_UNKNOWN = "unknown";
    public static final String TYPE_WIFI = "wifi";
    public static final String UMB = "umb";
    public static final String UMTS = "umts";
    public static final String WIFI = "wifi";
    public static final String WIMAX = "wimax";
    private CallbackContext connectionCallbackContext;
    private String lastTypeOfNetwork;
    BroadcastReceiver receiver;
    ConnectivityManager sockMan;
    public static int NOT_REACHABLE = 0;
    public static int REACHABLE_VIA_CARRIER_DATA_NETWORK = 1;
    public static int REACHABLE_VIA_WIFI_NETWORK = 2;

    static /* bridge */ /* synthetic */ String -$$Nest$fgetlastTypeOfNetwork(NetworkManager networkManager) {
        return networkManager.lastTypeOfNetwork;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$msendUpdate(NetworkManager networkManager, String str) {
        networkManager.sendUpdate(str);
    }

    static /* bridge */ /* synthetic */ void -$$Nest$mupdateConnectionInfo(NetworkManager networkManager, NetworkInfo networkInfo) {
        networkManager.updateConnectionInfo(networkInfo);
    }

    public void initialize(CordovaInterface cordova, CordovaWebView webView) {
        super.initialize(cordova, webView);
        this.sockMan = (ConnectivityManager) cordova.getActivity().getSystemService("connectivity");
        this.connectionCallbackContext = null;
        registerConnectivityActionReceiver();
    }

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) {
        if (action.equals("getConnectionInfo")) {
            this.connectionCallbackContext = callbackContext;
            NetworkInfo info = this.sockMan.getActiveNetworkInfo();
            String connectionType = getTypeOfNetworkFallbackToTypeNoneIfNotConnected(info);
            PluginResult pluginResult = new PluginResult(PluginResult.Status.OK, connectionType);
            pluginResult.setKeepCallback(true);
            callbackContext.sendPluginResult(pluginResult);
            return true;
        }
        return false;
    }

    public void onDestroy() {
        unregisterReceiver();
    }

    public void onPause(boolean multitasking) {
        unregisterReceiver();
    }

    public void onResume(boolean multitasking) {
        super.onResume(multitasking);
        unregisterReceiver();
        registerConnectivityActionReceiver();
    }

    private void registerConnectivityActionReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (this.receiver == null) {
            this.receiver = new 1();
        }
        this.webView.getContext().registerReceiver(this.receiver, intentFilter);
    }

    class 1 extends BroadcastReceiver {
        1() {
        }

        public void onReceive(Context context, Intent intent) {
            String connectionType;
            if (NetworkManager.this.webView != null) {
                NetworkManager.-$$Nest$mupdateConnectionInfo(NetworkManager.this, NetworkManager.this.sockMan.getActiveNetworkInfo());
            }
            if (NetworkManager.-$$Nest$fgetlastTypeOfNetwork(NetworkManager.this) == null) {
                connectionType = "none";
            } else {
                connectionType = NetworkManager.-$$Nest$fgetlastTypeOfNetwork(NetworkManager.this);
            }
            if (Build.VERSION.SDK_INT >= 23 && "none".equals(connectionType)) {
                boolean noConnectivity = intent.getBooleanExtra("noConnectivity", false);
                LOG.d("NetworkManager", "Intent no connectivity: " + noConnectivity);
                if (noConnectivity) {
                    LOG.d("NetworkManager", "Really no connectivity");
                } else {
                    LOG.d("NetworkManager", "!!! Switching to unknown, Intent states there is a connectivity.");
                    NetworkManager.-$$Nest$msendUpdate(NetworkManager.this, "unknown");
                }
            }
        }
    }

    private void unregisterReceiver() {
        if (this.receiver != null) {
            try {
                try {
                    this.webView.getContext().unregisterReceiver(this.receiver);
                } catch (Exception e) {
                    LOG.e("NetworkManager", "Error unregistering network receiver: " + e.getMessage(), e);
                }
            } finally {
                this.receiver = null;
            }
        }
    }

    private void updateConnectionInfo(NetworkInfo info) {
        String currentNetworkType = getTypeOfNetworkFallbackToTypeNoneIfNotConnected(info);
        if (currentNetworkType.equals(this.lastTypeOfNetwork)) {
            LOG.d("NetworkManager", "Networkinfo state didn't change, there is no event propagated to the JavaScript side.");
        } else {
            sendUpdate(currentNetworkType);
            this.lastTypeOfNetwork = currentNetworkType;
        }
    }

    private String getTypeOfNetworkFallbackToTypeNoneIfNotConnected(NetworkInfo info) {
        String type;
        if (info != null) {
            if (!info.isConnected()) {
                type = "none";
            } else {
                type = getType(info);
            }
        } else {
            type = "none";
        }
        LOG.d("NetworkManager", "Connection Type: " + type);
        return type;
    }

    private void sendUpdate(String type) {
        if (this.connectionCallbackContext != null) {
            PluginResult result = new PluginResult(PluginResult.Status.OK, type);
            result.setKeepCallback(true);
            this.connectionCallbackContext.sendPluginResult(result);
        }
        this.webView.postMessage("networkconnection", type);
    }

    private String getType(NetworkInfo info) {
        String type = info.getTypeName().toLowerCase(Locale.US);
        LOG.d("NetworkManager", "toLower : " + type);
        if (type.equals("wifi")) {
            return "wifi";
        }
        if (type.toLowerCase().equals("ethernet") || type.toLowerCase().startsWith("eth")) {
            return "ethernet";
        }
        if (type.equals("mobile") || type.equals("cellular")) {
            String type2 = info.getSubtypeName().toLowerCase(Locale.US);
            return (type2.equals("gsm") || type2.equals("gprs") || type2.equals("edge") || type2.equals("2g")) ? "2g" : (type2.startsWith("cdma") || type2.equals("umts") || type2.equals("1xrtt") || type2.equals("ehrpd") || type2.equals("hsupa") || type2.equals("hsdpa") || type2.equals("hspa") || type2.equals("3g")) ? "3g" : (type2.equals("lte") || type2.equals("umb") || type2.equals("hspa+") || type2.equals("4g")) ? "4g" : "unknown";
        }
        return "unknown";
    }
}
