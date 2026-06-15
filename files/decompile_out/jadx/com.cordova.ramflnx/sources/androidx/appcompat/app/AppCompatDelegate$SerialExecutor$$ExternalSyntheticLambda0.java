package androidx.appcompat.app;

import androidx.appcompat.app.AppCompatDelegate;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final /* synthetic */ class AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ AppCompatDelegate.SerialExecutor f$0;
    public final /* synthetic */ Runnable f$1;

    public /* synthetic */ AppCompatDelegate$SerialExecutor$$ExternalSyntheticLambda0(AppCompatDelegate.SerialExecutor serialExecutor, Runnable runnable) {
        this.f$0 = serialExecutor;
        this.f$1 = runnable;
    }

    public final void run() {
        this.f$0.lambda$execute$0$androidx-appcompat-app-AppCompatDelegate$SerialExecutor(this.f$1);
    }
}
