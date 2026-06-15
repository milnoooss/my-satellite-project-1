package androidx.core.transition;

import android.transition.Transition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Transition.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u001aÆ\u0001\u0010\u0000\u001a\u00020\u0001*\u00020\u00022#\b\u0006\u0010\u0003\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00042#\b\u0006\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\r\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u000f\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0010\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0011\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b\u001a2\u0010\u0012\u001a\u00020\u0001*\u00020\u00022#\b\u0004\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0004H\u0086\b¨\u0006\u0013"}, d2 = {"addListener", "Landroid/transition/Transition$TransitionListener;", "Landroid/transition/Transition;", "onEnd", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "transition", "", "onStart", "onCancel", "onResume", "onPause", "doOnCancel", "action", "doOnEnd", "doOnPause", "doOnResume", "doOnStart", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class TransitionKt {
    public static final Transition.TransitionListener doOnEnd(Transition $this$doOnEnd, Function1 action) {
        TransitionKt$doOnEnd$$inlined$addListener$default$1 listener$iv = new TransitionKt$doOnEnd$$inlined$addListener$default$1(action);
        $this$doOnEnd.addListener(listener$iv);
        return listener$iv;
    }

    public static final Transition.TransitionListener doOnStart(Transition $this$doOnStart, Function1 action) {
        TransitionKt$doOnStart$$inlined$addListener$default$1 listener$iv = new TransitionKt$doOnStart$$inlined$addListener$default$1(action);
        $this$doOnStart.addListener(listener$iv);
        return listener$iv;
    }

    public static final Transition.TransitionListener doOnCancel(Transition $this$doOnCancel, Function1 action) {
        TransitionKt$doOnCancel$$inlined$addListener$default$1 listener$iv = new TransitionKt$doOnCancel$$inlined$addListener$default$1(action);
        $this$doOnCancel.addListener(listener$iv);
        return listener$iv;
    }

    public static final Transition.TransitionListener doOnResume(Transition $this$doOnResume, Function1 action) {
        TransitionKt$doOnResume$$inlined$addListener$default$1 listener$iv = new TransitionKt$doOnResume$$inlined$addListener$default$1(action);
        $this$doOnResume.addListener(listener$iv);
        return listener$iv;
    }

    public static final Transition.TransitionListener doOnPause(Transition $this$doOnPause, Function1 action) {
        TransitionKt$doOnPause$$inlined$addListener$default$1 listener$iv = new TransitionKt$doOnPause$$inlined$addListener$default$1(action);
        $this$doOnPause.addListener(listener$iv);
        return listener$iv;
    }

    /* compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/transition/Transition;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class 1 extends Lambda implements Function1 {
        public static final 1 INSTANCE = new 1();

        public 1() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((Transition) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Transition it) {
        }
    }

    public static /* synthetic */ Transition.TransitionListener addListener$default(Transition $this$addListener_u24default, Function1 onEnd, Function1 onStart, Function1 onCancel, Function1 onResume, Function1 onPause, int i, Object obj) {
        Function1 onStart2;
        Function1 onCancel2;
        Function1 onResume2;
        Function1 onPause2;
        if ((i & 1) != 0) {
            Function1 onEnd2 = 1.INSTANCE;
            onEnd = onEnd2;
        }
        if ((i & 2) != 0) {
            Function1 onStart3 = 2.INSTANCE;
            onStart2 = onStart3;
        } else {
            onStart2 = onStart;
        }
        if ((i & 4) != 0) {
            Function1 onCancel3 = 3.INSTANCE;
            onCancel2 = onCancel3;
        } else {
            onCancel2 = onCancel;
        }
        if ((i & 8) != 0) {
            Function1 onResume3 = 4.INSTANCE;
            onResume2 = onResume3;
        } else {
            onResume2 = onResume;
        }
        if ((i & 16) != 0) {
            Function1 onPause3 = 5.INSTANCE;
            onPause2 = onPause3;
        } else {
            onPause2 = onPause;
        }
        TransitionKt$addListener$listener$1 listener = new TransitionKt$addListener$listener$1(onEnd, onResume2, onPause2, onCancel2, onStart2);
        $this$addListener_u24default.addListener(listener);
        return listener;
    }

    /* compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/transition/Transition;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class 2 extends Lambda implements Function1 {
        public static final 2 INSTANCE = new 2();

        public 2() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((Transition) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Transition it) {
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/transition/Transition;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class 3 extends Lambda implements Function1 {
        public static final 3 INSTANCE = new 3();

        public 3() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((Transition) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Transition it) {
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/transition/Transition;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class 4 extends Lambda implements Function1 {
        public static final 4 INSTANCE = new 4();

        public 4() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((Transition) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Transition it) {
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/transition/Transition;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class 5 extends Lambda implements Function1 {
        public static final 5 INSTANCE = new 5();

        public 5() {
            super(1);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1) {
            invoke((Transition) p1);
            return Unit.INSTANCE;
        }

        public final void invoke(Transition it) {
        }
    }

    public static final Transition.TransitionListener addListener(Transition $this$addListener, Function1 onEnd, Function1 onStart, Function1 onCancel, Function1 onResume, Function1 onPause) {
        TransitionKt$addListener$listener$1 listener = new TransitionKt$addListener$listener$1(onEnd, onResume, onPause, onCancel, onStart);
        $this$addListener.addListener(listener);
        return listener;
    }
}
