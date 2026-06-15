package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.startup.Initializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class ProfileInstallerInitializer implements Initializer {
    private static final int DELAY_MS = 5000;

    public static class Result {
    }

    public Result create(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new Result();
        }
        delayAfterFirstFrame(context.getApplicationContext());
        return new Result();
    }

    void delayAfterFirstFrame(Context appContext) {
        Choreographer16Impl.postFrameCallback(new ProfileInstallerInitializer$$ExternalSyntheticLambda1(this, appContext));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: installAfterDelay, reason: merged with bridge method [inline-methods] */
    public void lambda$delayAfterFirstFrame$0$androidx-profileinstaller-ProfileInstallerInitializer(Context appContext) {
        Handler handler;
        if (Build.VERSION.SDK_INT >= 28) {
            handler = Handler28Impl.createAsync(Looper.getMainLooper());
        } else {
            handler = new Handler(Looper.getMainLooper());
        }
        Random random = new Random();
        int extra = random.nextInt(Math.max(1000, 1));
        handler.postDelayed(new ProfileInstallerInitializer$$ExternalSyntheticLambda0(appContext), extra + 5000);
    }

    static /* synthetic */ void lambda$installAfterDelay$1(Context appContext) {
        writeInBackground(appContext);
    }

    public List dependencies() {
        return Collections.emptyList();
    }

    private static void writeInBackground(Context context) {
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ProfileInstallerInitializer$$ExternalSyntheticLambda2(context));
    }

    static /* synthetic */ void lambda$writeInBackground$2(Context context) {
        ProfileInstaller.writeProfile(context);
    }

    private static class Choreographer16Impl {
        private Choreographer16Impl() {
        }

        static /* synthetic */ void lambda$postFrameCallback$0(Runnable r, long frameTimeNanos) {
            r.run();
        }

        public static void postFrameCallback(Runnable r) {
            Choreographer.getInstance().postFrameCallback(new ProfileInstallerInitializer$Choreographer16Impl$$ExternalSyntheticLambda0(r));
        }
    }

    private static class Handler28Impl {
        private Handler28Impl() {
        }

        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }
}
