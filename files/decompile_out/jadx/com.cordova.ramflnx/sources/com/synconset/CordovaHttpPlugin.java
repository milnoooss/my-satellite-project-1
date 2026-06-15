package com.synconset;

import android.content.res.AssetManager;
import com.github.kevinsawicki.http.HttpRequest;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaInterface;
import org.apache.cordova.CordovaPlugin;
import org.apache.cordova.CordovaWebView;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class CordovaHttpPlugin extends CordovaPlugin {
    private static final String TAG = "CordovaHTTP";

    public void initialize(CordovaInterface cordova, CordovaWebView webView) {
        super.initialize(cordova, webView);
    }

    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if (action.equals("get")) {
            String urlString = args.getString(0);
            JSONObject params = args.getJSONObject(1);
            JSONObject headers = args.getJSONObject(2);
            HashMap<?, ?> paramsMap = getMapFromJSONObject(params);
            HashMap<String, String> headersMap = getStringMapFromJSONObject(headers);
            CordovaHttpGet get = new CordovaHttpGet(urlString, paramsMap, headersMap, callbackContext);
            this.cordova.getThreadPool().execute(get);
        } else if (action.equals("head")) {
            String urlString2 = args.getString(0);
            JSONObject params2 = args.getJSONObject(1);
            JSONObject headers2 = args.getJSONObject(2);
            HashMap<?, ?> paramsMap2 = getMapFromJSONObject(params2);
            HashMap<String, String> headersMap2 = getStringMapFromJSONObject(headers2);
            CordovaHttpHead head = new CordovaHttpHead(urlString2, paramsMap2, headersMap2, callbackContext);
            this.cordova.getThreadPool().execute(head);
        } else if (action.equals("post")) {
            String urlString3 = args.getString(0);
            JSONObject params3 = args.getJSONObject(1);
            JSONObject headers3 = args.getJSONObject(2);
            HashMap<?, ?> paramsMap3 = getMapFromJSONObject(params3);
            HashMap<String, String> headersMap3 = getStringMapFromJSONObject(headers3);
            CordovaHttpPost post = new CordovaHttpPost(urlString3, paramsMap3, headersMap3, callbackContext);
            this.cordova.getThreadPool().execute(post);
        } else if (action.equals("enableSSLPinning")) {
            try {
                boolean enable = args.getBoolean(0);
                enableSSLPinning(enable);
                callbackContext.success();
            } catch (Exception e) {
                e.printStackTrace();
                callbackContext.error("There was an error setting up ssl pinning");
            }
        } else if (action.equals("acceptAllCerts")) {
            boolean accept = args.getBoolean(0);
            CordovaHttp.acceptAllCerts(accept);
            callbackContext.success();
        } else if (action.equals("validateDomainName")) {
            boolean accept2 = args.getBoolean(0);
            CordovaHttp.validateDomainName(accept2);
            callbackContext.success();
        } else if (action.equals("uploadFile")) {
            String urlString4 = args.getString(0);
            JSONObject params4 = args.getJSONObject(1);
            JSONObject headers4 = args.getJSONObject(2);
            HashMap<?, ?> paramsMap4 = getMapFromJSONObject(params4);
            HashMap<String, String> headersMap4 = getStringMapFromJSONObject(headers4);
            String filePath = args.getString(3);
            String name = args.getString(4);
            CordovaHttpUpload upload = new CordovaHttpUpload(urlString4, paramsMap4, headersMap4, callbackContext, filePath, name);
            this.cordova.getThreadPool().execute(upload);
        } else {
            if (!action.equals("downloadFile")) {
                return false;
            }
            String urlString5 = args.getString(0);
            JSONObject params5 = args.getJSONObject(1);
            JSONObject headers5 = args.getJSONObject(2);
            HashMap<?, ?> paramsMap5 = getMapFromJSONObject(params5);
            HashMap<String, String> headersMap5 = getStringMapFromJSONObject(headers5);
            String filePath2 = args.getString(3);
            CordovaHttpDownload download = new CordovaHttpDownload(urlString5, paramsMap5, headersMap5, callbackContext, filePath2);
            this.cordova.getThreadPool().execute(download);
        }
        return true;
    }

    private void enableSSLPinning(boolean enable) throws GeneralSecurityException, IOException {
        if (enable) {
            AssetManager assetManager = this.cordova.getActivity().getAssets();
            String[] files = assetManager.list("");
            ArrayList<String> cerFiles = new ArrayList<>();
            for (int i = 0; i < files.length; i++) {
                int index = files[i].lastIndexOf(46);
                if (index != -1 && files[i].substring(index).equals(".cer")) {
                    cerFiles.add(files[i]);
                }
            }
            String[] files2 = assetManager.list("www/certificates");
            for (int i2 = 0; i2 < files2.length; i2++) {
                int index2 = files2[i2].lastIndexOf(46);
                if (index2 != -1 && files2[i2].substring(index2).equals(".cer")) {
                    cerFiles.add("www/certificates/" + files2[i2]);
                }
            }
            for (int i3 = 0; i3 < cerFiles.size(); i3++) {
                InputStream in = this.cordova.getActivity().getAssets().open((String) cerFiles.get(i3));
                HttpRequest.addCert(new BufferedInputStream(in));
            }
            CordovaHttp.enableSSLPinning(true);
            return;
        }
        CordovaHttp.enableSSLPinning(false);
    }

    private HashMap getStringMapFromJSONObject(JSONObject object) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        Iterator<?> i = object.keys();
        while (i.hasNext()) {
            String key = (String) i.next();
            map.put(key, object.getString(key));
        }
        return map;
    }

    private HashMap getMapFromJSONObject(JSONObject object) throws JSONException {
        HashMap<String, Object> map = new HashMap<>();
        Iterator<?> i = object.keys();
        while (i.hasNext()) {
            String key = (String) i.next();
            map.put(key, object.get(key));
        }
        return map;
    }
}
