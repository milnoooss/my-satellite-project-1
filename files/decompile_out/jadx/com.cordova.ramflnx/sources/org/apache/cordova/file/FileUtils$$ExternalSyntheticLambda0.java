package org.apache.cordova.file;

import android.webkit.WebResourceResponse;
import androidx.webkit.WebViewAssetLoader;
import org.apache.cordova.CordovaResourceApi;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
public final /* synthetic */ class FileUtils$$ExternalSyntheticLambda0 implements WebViewAssetLoader.PathHandler {
    public final /* synthetic */ FileUtils f$0;
    public final /* synthetic */ CordovaResourceApi f$1;

    public /* synthetic */ FileUtils$$ExternalSyntheticLambda0(FileUtils fileUtils, CordovaResourceApi cordovaResourceApi) {
        this.f$0 = fileUtils;
        this.f$1 = cordovaResourceApi;
    }

    public final WebResourceResponse handle(String str) {
        return this.f$0.lambda$getPathHandler$0$org-apache-cordova-file-FileUtils(this.f$1, str);
    }
}
