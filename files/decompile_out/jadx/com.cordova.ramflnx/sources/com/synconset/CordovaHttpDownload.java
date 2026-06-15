package com.synconset;

import com.github.kevinsawicki.http.HttpRequest;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.Map;
import javax.net.ssl.SSLHandshakeException;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.file.FileUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes9.dex */
public class CordovaHttpDownload extends CordovaHttp implements Runnable {
    private String filePath;

    public CordovaHttpDownload(String urlString, Map map, Map map2, CallbackContext callbackContext, String filePath) {
        super(urlString, map, map2, callbackContext);
        this.filePath = filePath;
    }

    public void run() {
        try {
            HttpRequest request = HttpRequest.get(getUrlString(), getParams(), true);
            setupSecurity(request);
            request.acceptCharset("UTF-8");
            request.headers(getHeaders());
            int code = request.code();
            JSONObject response = new JSONObject();
            addResponseHeaders(request, response);
            response.put("status", code);
            if (code >= 200 && code < 300) {
                URI uri = new URI(this.filePath);
                File file = new File(uri);
                request.receive(file);
                JSONObject fileEntry = FileUtils.getFilePlugin().getEntryForFile(file);
                response.put("file", fileEntry);
                getCallbackContext().success(response);
            } else {
                response.put("error", "There was an error downloading the file");
                getCallbackContext().error(response);
            }
        } catch (HttpRequest.HttpRequestException e) {
            if (e.getCause() instanceof UnknownHostException) {
                respondWithError(0, "The host could not be resolved");
            } else if (e.getCause() instanceof SSLHandshakeException) {
                respondWithError("SSL handshake failed");
            } else {
                respondWithError("There was an error with the request");
            }
        } catch (JSONException e2) {
            respondWithError("There was an error generating the response");
        } catch (URISyntaxException e3) {
            respondWithError("There was an error with the given filePath");
        }
    }
}
