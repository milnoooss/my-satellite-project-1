package kotlin.collections;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: ReversedViews.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¢\u0006\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\b\u001a\u001d\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\n\u001a\u001d\u0010\u000b\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"asReversed", "", "T", "", "asReversedMutable", "reverseElementIndex", "", "index", "reverseElementIndex$CollectionsKt__ReversedViewsKt", "reverseIteratorIndex", "reverseIteratorIndex$CollectionsKt__ReversedViewsKt", "reversePositionIndex", "reversePositionIndex$CollectionsKt__ReversedViewsKt", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class CollectionsKt__ReversedViewsKt extends CollectionsKt__MutableCollectionsKt {
    public static final /* synthetic */ int access$reverseElementIndex(List $receiver, int index) {
        return reverseElementIndex$CollectionsKt__ReversedViewsKt($receiver, index);
    }

    public static final /* synthetic */ int access$reverseIteratorIndex(List $receiver, int index) {
        return reverseIteratorIndex$CollectionsKt__ReversedViewsKt($receiver, index);
    }

    public static final /* synthetic */ int access$reversePositionIndex(List $receiver, int index) {
        return reversePositionIndex$CollectionsKt__ReversedViewsKt($receiver, index);
    }

    private static final int reverseElementIndex$CollectionsKt__ReversedViewsKt(List $this$reverseElementIndex, int index) {
        if (new IntRange(0, CollectionsKt.getLastIndex($this$reverseElementIndex)).contains(index)) {
            return CollectionsKt.getLastIndex($this$reverseElementIndex) - index;
        }
        throw new IndexOutOfBoundsException("Element index " + index + " must be in range [" + new IntRange(0, CollectionsKt.getLastIndex($this$reverseElementIndex)) + "].");
    }

    private static final int reversePositionIndex$CollectionsKt__ReversedViewsKt(List $this$reversePositionIndex, int index) {
        if (new IntRange(0, $this$reversePositionIndex.size()).contains(index)) {
            return $this$reversePositionIndex.size() - index;
        }
        throw new IndexOutOfBoundsException("Position index " + index + " must be in range [" + new IntRange(0, $this$reversePositionIndex.size()) + "].");
    }

    private static final int reverseIteratorIndex$CollectionsKt__ReversedViewsKt(List $this$reverseIteratorIndex, int index) {
        return CollectionsKt.getLastIndex($this$reverseIteratorIndex) - index;
    }

    public static final List asReversed(List $this$asReversed) {
        Intrinsics.checkNotNullParameter($this$asReversed, "<this>");
        return new ReversedListReadOnly($this$asReversed);
    }

    public static final List asReversedMutable(List $this$asReversed) {
        Intrinsics.checkNotNullParameter($this$asReversed, "<this>");
        return new ReversedList($this$asReversed);
    }
}
