package androidx.webkit.internal;

import androidx.webkit.ProxyConfig;
import androidx.webkit.ProxyController;
import androidx.webkit.internal.ApiFeature;
import java.lang.reflect.Array;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.ProxyControllerBoundaryInterface;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class ProxyControllerImpl extends ProxyController {
    private ProxyControllerBoundaryInterface mBoundaryInterface;

    public void setProxyOverride(ProxyConfig proxyConfig, Executor executor, Runnable listener) {
        ApiFeature.NoFramework proxyOverride = WebViewFeatureInternal.PROXY_OVERRIDE;
        ApiFeature.NoFramework reverseBypass = WebViewFeatureInternal.PROXY_OVERRIDE_REVERSE_BYPASS;
        String[][] proxyRuleArray = proxyRulesToStringArray(proxyConfig.getProxyRules());
        String[] bypassRuleArray = (String[]) proxyConfig.getBypassRules().toArray(new String[0]);
        if (proxyOverride.isSupportedByWebView() && !proxyConfig.isReverseBypassEnabled()) {
            getBoundaryInterface().setProxyOverride(proxyRuleArray, bypassRuleArray, listener, executor);
        } else {
            if (proxyOverride.isSupportedByWebView() && reverseBypass.isSupportedByWebView()) {
                getBoundaryInterface().setProxyOverride(proxyRuleArray, bypassRuleArray, listener, executor, proxyConfig.isReverseBypassEnabled());
                return;
            }
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }

    public void clearProxyOverride(Executor executor, Runnable listener) {
        ApiFeature.NoFramework feature = WebViewFeatureInternal.PROXY_OVERRIDE;
        if (feature.isSupportedByWebView()) {
            getBoundaryInterface().clearProxyOverride(listener, executor);
            return;
        }
        throw WebViewFeatureInternal.getUnsupportedOperationException();
    }

    public static String[][] proxyRulesToStringArray(List list) {
        String[][] proxyRuleArray = (String[][]) Array.newInstance(String.class, new int[]{list.size(), 2});
        for (int i = 0; i < list.size(); i++) {
            proxyRuleArray[i][0] = ((ProxyConfig.ProxyRule) list.get(i)).getSchemeFilter();
            proxyRuleArray[i][1] = ((ProxyConfig.ProxyRule) list.get(i)).getUrl();
        }
        return proxyRuleArray;
    }

    private ProxyControllerBoundaryInterface getBoundaryInterface() {
        if (this.mBoundaryInterface == null) {
            this.mBoundaryInterface = WebViewGlueCommunicator.getFactory().getProxyController();
        }
        return this.mBoundaryInterface;
    }
}
