package androidx.core.splashscreen;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.splashscreen.SplashScreen;
import kotlin.Metadata;

/* compiled from: SplashScreen.kt */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"androidx/core/splashscreen/SplashScreen$Impl$setKeepOnScreenCondition$1", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "onPreDraw", "", "core-splashscreen_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class SplashScreen$Impl$setKeepOnScreenCondition$1 implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ View $contentView;
    final /* synthetic */ SplashScreen.Impl this$0;

    SplashScreen$Impl$setKeepOnScreenCondition$1(SplashScreen.Impl $receiver, View $contentView) {
        this.this$0 = $receiver;
        this.$contentView = $contentView;
    }

    public boolean onPreDraw() {
        if (this.this$0.getSplashScreenWaitPredicate().shouldKeepOnScreen()) {
            return false;
        }
        this.$contentView.getViewTreeObserver().removeOnPreDrawListener(this);
        SplashScreenViewProvider p0 = SplashScreen.Impl.access$getMSplashScreenViewProvider$p(this.this$0);
        if (p0 != null) {
            this.this$0.dispatchOnExitAnimation(p0);
            return true;
        }
        return true;
    }
}
