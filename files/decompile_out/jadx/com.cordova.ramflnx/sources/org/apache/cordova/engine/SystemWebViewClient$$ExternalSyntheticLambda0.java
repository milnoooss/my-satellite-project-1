package org.apache.cordova.engine;

import android.webkit.WebResourceResponse;
import androidx.webkit.WebViewAssetLoader;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public final /* synthetic */ class SystemWebViewClient$$ExternalSyntheticLambda0 implements WebViewAssetLoader.PathHandler {
    public final /* synthetic */ SystemWebViewClient f$0;
    public final /* synthetic */ SystemWebViewEngine f$1;

    public /* synthetic */ SystemWebViewClient$$ExternalSyntheticLambda0(SystemWebViewClient systemWebViewClient, SystemWebViewEngine systemWebViewEngine) {
        this.f$0 = systemWebViewClient;
        this.f$1 = systemWebViewEngine;
    }

    public final WebResourceResponse handle(String str) {
        return this.f$0.lambda$new$0$org-apache-cordova-engine-SystemWebViewClient(this.f$1, str);
    }
}
