package androidx.webkit.internal;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.webkit.WebMessageCompat;
import androidx.webkit.WebMessagePortCompat;
import androidx.webkit.WebViewCompat;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class ApiHelperForM {
    private ApiHelperForM() {
    }

    public static void postMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    public static void close(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    class 1 extends WebMessagePort.WebMessageCallback {
        final /* synthetic */ WebMessagePortCompat.WebMessageCallbackCompat val$callback;

        1(WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat) {
            this.val$callback = webMessageCallbackCompat;
        }

        public void onMessage(WebMessagePort port, WebMessage message) {
            this.val$callback.onMessage(new WebMessagePortImpl(port), WebMessagePortImpl.frameworkMessageToCompat(message));
        }
    }

    public static void setWebMessageCallback(WebMessagePort frameworksImpl, WebMessagePortCompat.WebMessageCallbackCompat callback) {
        frameworksImpl.setWebMessageCallback(new 1(callback));
    }

    class 2 extends WebMessagePort.WebMessageCallback {
        final /* synthetic */ WebMessagePortCompat.WebMessageCallbackCompat val$callback;

        2(WebMessagePortCompat.WebMessageCallbackCompat webMessageCallbackCompat) {
            this.val$callback = webMessageCallbackCompat;
        }

        public void onMessage(WebMessagePort port, WebMessage message) {
            this.val$callback.onMessage(new WebMessagePortImpl(port), WebMessagePortImpl.frameworkMessageToCompat(message));
        }
    }

    public static void setWebMessageCallback(WebMessagePort frameworksImpl, WebMessagePortCompat.WebMessageCallbackCompat callback, Handler handler) {
        frameworksImpl.setWebMessageCallback(new 2(callback), handler);
    }

    public static WebMessage createWebMessage(WebMessageCompat message) {
        return new WebMessage(message.getData(), WebMessagePortImpl.compatToPorts(message.getPorts()));
    }

    public static WebMessageCompat createWebMessageCompat(WebMessage webMessage) {
        return new WebMessageCompat(webMessage.getData(), WebMessagePortImpl.portsToCompat(webMessage.getPorts()));
    }

    public static int getErrorCode(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static CharSequence getDescription(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    public static void setOffscreenPreRaster(WebSettings webSettings, boolean b) {
        webSettings.setOffscreenPreRaster(b);
    }

    public static boolean getOffscreenPreRaster(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    class 3 extends WebView.VisualStateCallback {
        final /* synthetic */ WebViewCompat.VisualStateCallback val$callback;

        3(WebViewCompat.VisualStateCallback visualStateCallback) {
            this.val$callback = visualStateCallback;
        }

        public void onComplete(long l) {
            this.val$callback.onComplete(l);
        }
    }

    public static void postVisualStateCallback(WebView webView, long requestId, WebViewCompat.VisualStateCallback callback) {
        webView.postVisualStateCallback(requestId, new 3(callback));
    }

    public static void postWebMessage(WebView webView, WebMessage message, Uri targetOrigin) {
        webView.postWebMessage(message, targetOrigin);
    }

    public static WebMessagePort[] createWebMessageChannel(WebView webView) {
        return webView.createWebMessageChannel();
    }
}
