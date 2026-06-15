package androidx.profileinstaller;

import androidx.profileinstaller.ProfileInstaller;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final /* synthetic */ class ProfileInstaller$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ ProfileInstaller.DiagnosticsCallback f$0;
    public final /* synthetic */ int f$1;
    public final /* synthetic */ Object f$2;

    public /* synthetic */ ProfileInstaller$$ExternalSyntheticLambda1(ProfileInstaller.DiagnosticsCallback diagnosticsCallback, int i, Object obj) {
        this.f$0 = diagnosticsCallback;
        this.f$1 = i;
        this.f$2 = obj;
    }

    public final void run() {
        ProfileInstaller.lambda$diagnostic$1(this.f$0, this.f$1, this.f$2);
    }
}
