package com.synconset;

import android.webkit.MimeTypeMap;
import com.github.kevinsawicki.http.HttpRequest;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;
import org.apache.cordova.CallbackContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class CordovaHttpUpload extends CordovaHttp implements Runnable {
    private String filePath;
    private String name;

    public CordovaHttpUpload(String urlString, Map map, Map map2, CallbackContext callbackContext, String filePath, String name) {
        super(urlString, map, map2, callbackContext);
        this.filePath = filePath;
        this.name = name;
    }

    public void run() {
        try {
            HttpRequest request = HttpRequest.post(getUrlString());
            setupSecurity(request);
            request.acceptCharset("UTF-8");
            request.headers(getHeaders());
            URI uri = new URI(this.filePath);
            int index = this.filePath.lastIndexOf(47);
            String filename = this.filePath.substring(index + 1);
            int index2 = this.filePath.lastIndexOf(46);
            String ext = this.filePath.substring(index2 + 1);
            MimeTypeMap mimeTypeMap = MimeTypeMap.getSingleton();
            String mimeType = mimeTypeMap.getMimeTypeFromExtension(ext);
            request.part(this.name, filename, mimeType, new File(uri));
            Set<?> set = getParams().entrySet();
            Iterator<?> i = set.iterator();
            while (i.hasNext()) {
                Map.Entry<?, ?> e = (Map.Entry) i.next();
                String key = (String) e.getKey();
                Object value = e.getValue();
                if (value instanceof Number) {
                    request.part(key, (Number) value);
                } else if (value instanceof String) {
                    request.part(key, (String) value);
                } else {
                    respondWithError("All parameters must be Numbers or Strings");
                    return;
                }
            }
            int code = request.code();
            String body = request.body("UTF-8");
            JSONObject response = new JSONObject();
            addResponseHeaders(request, response);
            response.put("status", code);
            if (code >= 200 && code < 300) {
                response.put("data", body);
                getCallbackContext().success(response);
            } else {
                response.put("error", body);
                getCallbackContext().error(response);
            }
        } catch (HttpRequest.HttpRequestException e2) {
            if (e2.getCause() instanceof UnknownHostException) {
                respondWithError(0, "The host could not be resolved");
            } else if (e2.getCause() instanceof SSLHandshakeException) {
                respondWithError("SSL handshake failed");
            } else {
                respondWithError("There was an error with the request");
            }
        } catch (URISyntaxException e3) {
            respondWithError("There was an error loading the file");
        } catch (JSONException e4) {
            respondWithError("There was an error generating the response");
        }
    }
}
