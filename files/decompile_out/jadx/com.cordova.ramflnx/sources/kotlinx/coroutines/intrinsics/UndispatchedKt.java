package kotlinx.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;

/* compiled from: Undispatched.kt */
@Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0082\b\u001a>\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a>\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001aY\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0082\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"startDirect", "", "T", "completion", "Lkotlin/coroutines/Continuation;", "block", "Lkotlin/Function1;", "", "startCoroutineUndispatched", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "startUndispatchedOrReturn", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lkotlin/Function0;", "kotlinx-coroutines-core"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class UndispatchedKt {
    public static final void startCoroutineUnintercepted(Function1 $this$startCoroutineUnintercepted, Continuation completion) {
        Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            Object value$iv = ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 1)).invoke(actualCompletion$iv);
            if (value$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return;
            }
            Result.Companion companion = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
        } catch (Throwable e$iv) {
            Result.Companion companion2 = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }

    public static final void startCoroutineUnintercepted(Function2 $this$startCoroutineUnintercepted, Object receiver, Continuation completion) {
        Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            Object value$iv = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUnintercepted, 2)).invoke(receiver, actualCompletion$iv);
            if (value$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return;
            }
            Result.Companion companion = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
        } catch (Throwable e$iv) {
            Result.Companion companion2 = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }

    public static final void startCoroutineUndispatched(Function1 $this$startCoroutineUndispatched, Continuation completion) {
        Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            CoroutineContext context$iv = completion.getContext();
            Object oldValue$iv = ThreadContextKt.updateThreadContext(context$iv, null);
            try {
                Object value$iv = ((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUndispatched, 1)).invoke(actualCompletion$iv);
                if (value$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                Result.Companion companion = Result.Companion;
                actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
            } finally {
                ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
            }
        } catch (Throwable e$iv) {
            Result.Companion companion2 = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }

    public static final void startCoroutineUndispatched(Function2 $this$startCoroutineUndispatched, Object receiver, Continuation completion) {
        Continuation actualCompletion$iv = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            CoroutineContext context$iv = completion.getContext();
            Object oldValue$iv = ThreadContextKt.updateThreadContext(context$iv, null);
            try {
                Object value$iv = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity($this$startCoroutineUndispatched, 2)).invoke(receiver, actualCompletion$iv);
                if (value$iv == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return;
                }
                Result.Companion companion = Result.Companion;
                actualCompletion$iv.resumeWith(Result.constructor-impl(value$iv));
            } finally {
                ThreadContextKt.restoreThreadContext(context$iv, oldValue$iv);
            }
        } catch (Throwable e$iv) {
            Result.Companion companion2 = Result.Companion;
            actualCompletion$iv.resumeWith(Result.constructor-impl(ResultKt.createFailure(e$iv)));
        }
    }

    private static final void startDirect(Continuation completion, Function1 block) {
        Continuation actualCompletion = DebugProbesKt.probeCoroutineCreated(completion);
        try {
            Object value = block.invoke(actualCompletion);
            if (value != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                Result.Companion companion = Result.Companion;
                actualCompletion.resumeWith(Result.constructor-impl(value));
            }
        } catch (Throwable e) {
            Result.Companion companion2 = Result.Companion;
            actualCompletion.resumeWith(Result.constructor-impl(ResultKt.createFailure(e)));
        }
    }

    public static final Object startUndispatchedOrReturn(ScopeCoroutine $this$startUndispatchedOrReturn, Object receiver, Function2 block) {
        Object completedExceptionally;
        Object state$iv;
        try {
            completedExceptionally = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2)).invoke(receiver, $this$startUndispatchedOrReturn);
        } catch (Throwable e$iv) {
            completedExceptionally = new CompletedExceptionally(e$iv, false, 2, null);
        }
        Object result$iv = completedExceptionally;
        if (result$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED() && (state$iv = $this$startUndispatchedOrReturn.makeCompletingOnce$kotlinx_coroutines_core(result$iv)) != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            if (state$iv instanceof CompletedExceptionally) {
                Throwable th = ((CompletedExceptionally) state$iv).cause;
                Throwable exception$iv$iv = ((CompletedExceptionally) state$iv).cause;
                Continuation continuation$iv$iv = $this$startUndispatchedOrReturn.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() && (continuation$iv$iv instanceof CoroutineStackFrame)) {
                    throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv$iv, (CoroutineStackFrame) continuation$iv$iv);
                }
                throw exception$iv$iv;
            }
            return JobSupportKt.unboxState(state$iv);
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    public static final Object startUndispatchedOrReturnIgnoreTimeout(ScopeCoroutine $this$startUndispatchedOrReturnIgnoreTimeout, Object receiver, Function2 block) {
        Object completedExceptionally;
        Object state$iv;
        try {
            completedExceptionally = ((Function2) TypeIntrinsics.beforeCheckcastToFunctionOfArity(block, 2)).invoke(receiver, $this$startUndispatchedOrReturnIgnoreTimeout);
        } catch (Throwable e$iv) {
            completedExceptionally = new CompletedExceptionally(e$iv, false, 2, null);
        }
        Object result$iv = completedExceptionally;
        if (result$iv != IntrinsicsKt.getCOROUTINE_SUSPENDED() && (state$iv = $this$startUndispatchedOrReturnIgnoreTimeout.makeCompletingOnce$kotlinx_coroutines_core(result$iv)) != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            if (state$iv instanceof CompletedExceptionally) {
                TimeoutCancellationException timeoutCancellationException = ((CompletedExceptionally) state$iv).cause;
                if (((timeoutCancellationException instanceof TimeoutCancellationException) && timeoutCancellationException.coroutine == $this$startUndispatchedOrReturnIgnoreTimeout) ? false : true) {
                    Throwable exception$iv$iv = ((CompletedExceptionally) state$iv).cause;
                    Continuation continuation$iv$iv = $this$startUndispatchedOrReturnIgnoreTimeout.uCont;
                    if (DebugKt.getRECOVER_STACK_TRACES() && (continuation$iv$iv instanceof CoroutineStackFrame)) {
                        throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv$iv, (CoroutineStackFrame) continuation$iv$iv);
                    }
                    throw exception$iv$iv;
                }
                if (result$iv instanceof CompletedExceptionally) {
                    Throwable exception$iv$iv2 = ((CompletedExceptionally) result$iv).cause;
                    Continuation continuation$iv$iv2 = $this$startUndispatchedOrReturnIgnoreTimeout.uCont;
                    if (DebugKt.getRECOVER_STACK_TRACES() && (continuation$iv$iv2 instanceof CoroutineStackFrame)) {
                        throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv$iv2, (CoroutineStackFrame) continuation$iv$iv2);
                    }
                    throw exception$iv$iv2;
                }
                return result$iv;
            }
            return JobSupportKt.unboxState(state$iv);
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }

    private static final Object undispatchedResult(ScopeCoroutine $this$undispatchedResult, Function1 shouldThrow, Function0 startBlock) {
        Object result;
        Object state;
        try {
            result = startBlock.invoke();
        } catch (Throwable e) {
            result = new CompletedExceptionally(e, false, 2, null);
        }
        if (result != IntrinsicsKt.getCOROUTINE_SUSPENDED() && (state = $this$undispatchedResult.makeCompletingOnce$kotlinx_coroutines_core(result)) != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            if (state instanceof CompletedExceptionally) {
                if (!((Boolean) shouldThrow.invoke(((CompletedExceptionally) state).cause)).booleanValue()) {
                    if (!(result instanceof CompletedExceptionally)) {
                        return result;
                    }
                    Throwable exception$iv = ((CompletedExceptionally) result).cause;
                    Continuation continuation$iv = $this$undispatchedResult.uCont;
                    if (DebugKt.getRECOVER_STACK_TRACES() && (continuation$iv instanceof CoroutineStackFrame)) {
                        throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv, (CoroutineStackFrame) continuation$iv);
                    }
                    throw exception$iv;
                }
                Throwable exception$iv2 = ((CompletedExceptionally) state).cause;
                Continuation continuation$iv2 = $this$undispatchedResult.uCont;
                if (DebugKt.getRECOVER_STACK_TRACES() && (continuation$iv2 instanceof CoroutineStackFrame)) {
                    throw StackTraceRecoveryKt.access$recoverFromStackFrame(exception$iv2, (CoroutineStackFrame) continuation$iv2);
                }
                throw exception$iv2;
            }
            return JobSupportKt.unboxState(state);
        }
        return IntrinsicsKt.getCOROUTINE_SUSPENDED();
    }
}
