package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancelHandlerBase;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.debug.internal.ConcurrentWeakMap$Core$$ExternalSyntheticBackportWithForwarding0;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;

/* compiled from: Semaphore.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00020\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireSlowPath", "Lkotlinx/coroutines/CancellableContinuation;", "cont", "", "addAcquireToQueue", "(Lkotlinx/coroutines/CancellableContinuation;)Z", "release", "()V", "tryAcquire", "()Z", "tryResumeNextFromQueue", "tryResumeAcquire", "getAvailablePermits", "()I", "availablePermits", "Lkotlin/Function1;", "", "onCancellationRelease", "Lkotlin/jvm/functions/Function1;", "I", "kotlinx-coroutines-core", "Lkotlinx/coroutines/sync/Semaphore;"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
final class SemaphoreImpl implements Semaphore {
    volatile /* synthetic */ int _availablePermits;
    private volatile /* synthetic */ long deqIdx = 0;
    private volatile /* synthetic */ long enqIdx = 0;
    private volatile /* synthetic */ Object head;
    private final Function1 onCancellationRelease;
    private final int permits;
    private volatile /* synthetic */ Object tail;
    private static final /* synthetic */ AtomicReferenceFieldUpdater head$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head");
    private static final /* synthetic */ AtomicLongFieldUpdater deqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    private static final /* synthetic */ AtomicReferenceFieldUpdater tail$FU = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
    private static final /* synthetic */ AtomicLongFieldUpdater enqIdx$FU = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
    static final /* synthetic */ AtomicIntegerFieldUpdater _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    public SemaphoreImpl(int permits, int acquiredPermits) {
        this.permits = permits;
        if (!(this.permits > 0)) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + this.permits).toString());
        }
        if (!(acquiredPermits >= 0 && acquiredPermits <= this.permits)) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + this.permits).toString());
        }
        SemaphoreSegment s = new SemaphoreSegment(0L, null, 2);
        this.head = s;
        this.tail = s;
        this._availablePermits = this.permits - acquiredPermits;
        this.onCancellationRelease = new SemaphoreImpl$onCancellationRelease$1(this);
    }

    public static final /* synthetic */ Object access$acquireSlowPath(SemaphoreImpl $this, Continuation $completion) {
        return $this.acquireSlowPath($completion);
    }

    public static final /* synthetic */ boolean access$addAcquireToQueue(SemaphoreImpl $this, CancellableContinuation cont) {
        return $this.addAcquireToQueue(cont);
    }

    public static final /* synthetic */ Function1 access$getOnCancellationRelease$p(SemaphoreImpl $this) {
        return $this.onCancellationRelease;
    }

    public int getAvailablePermits() {
        return Math.max(this._availablePermits, 0);
    }

    public boolean tryAcquire() {
        int p;
        do {
            p = this._availablePermits;
            if (p <= 0) {
                return false;
            }
        } while (!_availablePermits$FU.compareAndSet(this, p, p - 1));
        return true;
    }

    public Object acquire(Continuation $completion) {
        Object acquireSlowPath;
        int p = _availablePermits$FU.getAndDecrement(this);
        return (p <= 0 && (acquireSlowPath = acquireSlowPath($completion)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? acquireSlowPath : Unit.INSTANCE;
    }

    private final Object acquireSlowPath(Continuation $completion) {
        CancellableContinuationImpl cancellable$iv = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted($completion));
        CancellableContinuationImpl cont = cancellable$iv;
        while (true) {
            if (access$addAcquireToQueue(this, cont)) {
                break;
            }
            int p = _availablePermits$FU.getAndDecrement(this);
            if (p > 0) {
                cont.resume(Unit.INSTANCE, access$getOnCancellationRelease$p(this));
                break;
            }
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended($completion);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public void release() {
        int cur$iv;
        int upd$iv;
        do {
            do {
                cur$iv = this._availablePermits;
                if (!(cur$iv < this.permits)) {
                    throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
                }
                upd$iv = cur$iv + 1;
            } while (!_availablePermits$FU.compareAndSet(this, cur$iv, upd$iv));
            if (cur$iv >= 0) {
                return;
            }
        } while (!tryResumeNextFromQueue());
    }

    private final boolean addAcquireToQueue(CancellableContinuation cont) {
        SemaphoreSegment curTail;
        Object obj;
        Object s$iv;
        boolean z;
        SemaphoreSegment s$iv2 = (SemaphoreSegment) this.tail;
        long enqIdx = enqIdx$FU.getAndIncrement(this);
        long id$iv = enqIdx / SemaphoreKt.access$getSEGMENT_SIZE$p();
        while (true) {
            SemaphoreSegment $this$findSegmentInternal$iv$iv = s$iv2;
            Segment cur$iv$iv = $this$findSegmentInternal$iv$iv;
            while (true) {
                if (cur$iv$iv.getId() < id$iv || cur$iv$iv.getRemoved()) {
                    ConcurrentLinkedListNode this_$iv$iv$iv = cur$iv$iv;
                    Object it$iv$iv$iv = ConcurrentLinkedListNode.access$getNextOrClosed(this_$iv$iv$iv);
                    curTail = s$iv2;
                    if (it$iv$iv$iv == ConcurrentLinkedListKt.access$getCLOSED$p()) {
                        obj = SegmentOrClosed.constructor-impl(ConcurrentLinkedListKt.access$getCLOSED$p());
                        break;
                    }
                    Segment next$iv$iv = (Segment) ((ConcurrentLinkedListNode) it$iv$iv$iv);
                    if (next$iv$iv != null) {
                        cur$iv$iv = next$iv$iv;
                        s$iv2 = curTail;
                    } else {
                        long p0 = cur$iv$iv.getId() + 1;
                        SemaphoreSegment p1 = (SemaphoreSegment) cur$iv$iv;
                        Segment newTail$iv$iv = SemaphoreKt.access$createSegment(p0, p1);
                        if (!cur$iv$iv.trySetNext(newTail$iv$iv)) {
                            s$iv2 = curTail;
                        } else {
                            if (cur$iv$iv.getRemoved()) {
                                cur$iv$iv.remove();
                            }
                            cur$iv$iv = newTail$iv$iv;
                            s$iv2 = curTail;
                        }
                    }
                } else {
                    obj = SegmentOrClosed.constructor-impl(cur$iv$iv);
                    curTail = s$iv2;
                    break;
                }
            }
            s$iv = obj;
            if (SegmentOrClosed.isClosed-impl(s$iv)) {
                break;
            }
            Segment to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                Segment cur$iv$iv2 = (Segment) this.tail;
                if (cur$iv$iv2.getId() >= to$iv$iv.getId()) {
                    z = true;
                    break;
                }
                if (!to$iv$iv.tryIncPointers$kotlinx_coroutines_core()) {
                    z = false;
                    break;
                }
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(tail$FU, this, cur$iv$iv2, to$iv$iv)) {
                    if (cur$iv$iv2.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv2.remove();
                    }
                    z = true;
                } else if (to$iv$iv.decPointers$kotlinx_coroutines_core()) {
                    to$iv$iv.remove();
                }
            }
            if (z) {
                break;
            }
            s$iv2 = curTail;
        }
        SemaphoreSegment segment = (SemaphoreSegment) SegmentOrClosed.getSegment-impl(s$iv);
        int i = (int) (enqIdx % SemaphoreKt.access$getSEGMENT_SIZE$p());
        if (ConcurrentWeakMap$Core$$ExternalSyntheticBackportWithForwarding0.m(segment.acquirers, i, null, cont)) {
            CancelHandlerBase $this$asHandler$iv = new CancelSemaphoreAcquisitionHandler(segment, i);
            cont.invokeOnCancellation($this$asHandler$iv);
            return true;
        }
        Object expected$iv = SemaphoreKt.access$getPERMIT$p();
        Object value$iv = SemaphoreKt.access$getTAKEN$p();
        if (ConcurrentWeakMap$Core$$ExternalSyntheticBackportWithForwarding0.m(segment.acquirers, i, expected$iv, value$iv)) {
            cont.resume(Unit.INSTANCE, this.onCancellationRelease);
            return true;
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (segment.acquirers.get(i) == SemaphoreKt.access$getBROKEN$p()) {
                return false;
            }
            throw new AssertionError();
        }
        return false;
    }

    private final boolean tryResumeNextFromQueue() {
        Object obj;
        Object s$iv;
        boolean z;
        Segment curHead = (SemaphoreSegment) this.head;
        long deqIdx = deqIdx$FU.getAndIncrement(this);
        long id = deqIdx / SemaphoreKt.access$getSEGMENT_SIZE$p();
        do {
            Segment $this$findSegmentInternal$iv$iv = curHead;
            Segment cur$iv$iv = $this$findSegmentInternal$iv$iv;
            while (true) {
                if (cur$iv$iv.getId() < id || cur$iv$iv.getRemoved()) {
                    ConcurrentLinkedListNode this_$iv$iv$iv = cur$iv$iv;
                    Object it$iv$iv$iv = ConcurrentLinkedListNode.access$getNextOrClosed(this_$iv$iv$iv);
                    if (it$iv$iv$iv == ConcurrentLinkedListKt.access$getCLOSED$p()) {
                        obj = SegmentOrClosed.constructor-impl(ConcurrentLinkedListKt.access$getCLOSED$p());
                        break;
                    }
                    Segment next$iv$iv = (Segment) ((ConcurrentLinkedListNode) it$iv$iv$iv);
                    if (next$iv$iv != null) {
                        cur$iv$iv = next$iv$iv;
                    } else {
                        long p0 = cur$iv$iv.getId() + 1;
                        SemaphoreSegment p1 = (SemaphoreSegment) cur$iv$iv;
                        Segment newTail$iv$iv = SemaphoreKt.access$createSegment(p0, p1);
                        if (cur$iv$iv.trySetNext(newTail$iv$iv)) {
                            if (cur$iv$iv.getRemoved()) {
                                cur$iv$iv.remove();
                            }
                            cur$iv$iv = newTail$iv$iv;
                        }
                    }
                } else {
                    obj = SegmentOrClosed.constructor-impl(cur$iv$iv);
                    break;
                }
            }
            s$iv = obj;
            if (SegmentOrClosed.isClosed-impl(s$iv)) {
                break;
            }
            Segment to$iv$iv = SegmentOrClosed.getSegment-impl(s$iv);
            while (true) {
                Segment cur$iv$iv2 = (Segment) this.head;
                if (cur$iv$iv2.getId() >= to$iv$iv.getId()) {
                    z = true;
                    break;
                }
                if (!to$iv$iv.tryIncPointers$kotlinx_coroutines_core()) {
                    z = false;
                    break;
                }
                if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(head$FU, this, cur$iv$iv2, to$iv$iv)) {
                    if (cur$iv$iv2.decPointers$kotlinx_coroutines_core()) {
                        cur$iv$iv2.remove();
                    }
                    z = true;
                } else if (to$iv$iv.decPointers$kotlinx_coroutines_core()) {
                    to$iv$iv.remove();
                }
            }
        } while (!z);
        SemaphoreSegment segment = (SemaphoreSegment) SegmentOrClosed.getSegment-impl(s$iv);
        segment.cleanPrev();
        if (segment.getId() > id) {
            return false;
        }
        int i = (int) (deqIdx % SemaphoreKt.access$getSEGMENT_SIZE$p());
        Object value$iv = segment.acquirers.getAndSet(i, SemaphoreKt.access$getPERMIT$p());
        if (value$iv == null) {
            int access$getMAX_SPIN_CYCLES$p = SemaphoreKt.access$getMAX_SPIN_CYCLES$p();
            for (int i2 = 0; i2 < access$getMAX_SPIN_CYCLES$p; i2++) {
                if (segment.acquirers.get(i) == SemaphoreKt.access$getTAKEN$p()) {
                    return true;
                }
            }
            Object expected$iv = SemaphoreKt.access$getPERMIT$p();
            return !ConcurrentWeakMap$Core$$ExternalSyntheticBackportWithForwarding0.m(segment.acquirers, i, expected$iv, SemaphoreKt.access$getBROKEN$p());
        }
        if (value$iv == SemaphoreKt.access$getCANCELLED$p()) {
            return false;
        }
        return tryResumeAcquire((CancellableContinuation) value$iv);
    }

    private final boolean tryResumeAcquire(CancellableContinuation $this$tryResumeAcquire) {
        Object token = $this$tryResumeAcquire.tryResume(Unit.INSTANCE, null, this.onCancellationRelease);
        if (token == null) {
            return false;
        }
        $this$tryResumeAcquire.completeResume(token);
        return true;
    }
}
