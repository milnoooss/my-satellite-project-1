package androidx.profileinstaller;

import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;

/* compiled from: D8$$SyntheticClass */
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final /* synthetic */ class ProfileInstallerInitializer$Choreographer16Impl$$ExternalSyntheticLambda0 implements Choreographer.FrameCallback {
    public final /* synthetic */ Runnable f$0;

    public /* synthetic */ ProfileInstallerInitializer$Choreographer16Impl$$ExternalSyntheticLambda0(Runnable runnable) {
        this.f$0 = runnable;
    }

    public final void doFrame(long j) {
        ProfileInstallerInitializer.Choreographer16Impl.lambda$postFrameCallback$0(this.f$0, j);
    }
}
