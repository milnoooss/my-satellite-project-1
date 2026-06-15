package com.synconset;

import com.github.kevinsawicki.http.HttpRequest;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;
import org.apache.cordova.CallbackContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class CordovaHttpHead extends CordovaHttp implements Runnable {
    public CordovaHttpHead(String urlString, Map map, Map map2, CallbackContext callbackContext) {
        super(urlString, map, map2, callbackContext);
    }

    public void run() {
        try {
            HttpRequest request = HttpRequest.head(getUrlString(), getParams(), true);
            setupSecurity(request);
            request.acceptCharset("UTF-8");
            request.headers(getHeaders());
            int code = request.code();
            JSONObject response = new JSONObject();
            addResponseHeaders(request, response);
            response.put("status", code);
            if (code >= 200 && code < 300) {
                getCallbackContext().success(response);
            } else {
                String body = request.body("UTF-8");
                response.put("error", body);
                getCallbackContext().error(response);
            }
        } catch (JSONException e) {
            respondWithError("There was an error generating the response");
        } catch (HttpRequest.HttpRequestException e2) {
            if (e2.getCause() instanceof UnknownHostException) {
                respondWithError(0, "The host could not be resolved");
            } else if (e2.getCause() instanceof SSLHandshakeException) {
                respondWithError("SSL handshake failed");
            } else {
                respondWithError("There was an error with the request");
            }
        }
    }
}
