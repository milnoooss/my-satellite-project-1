package kotlin.collections;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* compiled from: _Sets.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004\u001a,\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0086\u0002¢\u0006\u0002\u0010\u0004\u001a4\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0006H\u0086\u0002¢\u0006\u0002\u0010\u0007\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\bH\u0086\u0002\u001a-\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0086\u0002\u001a,\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002H\u0087\b¢\u0006\u0002\u0010\u0004¨\u0006\r"}, d2 = {"minus", "", "T", "element", "(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;", "elements", "", "(Ljava/util/Set;[Ljava/lang/Object;)Ljava/util/Set;", "", "Lkotlin/sequences/Sequence;", "minusElement", "plus", "plusElement", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/SetsKt")
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class SetsKt___SetsKt extends SetsKt__SetsKt {
    public static final Set minus(Set $this$minus, Object element) {
        boolean z;
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Collection linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity($this$minus.size()));
        boolean removed = false;
        Iterable $this$filterTo$iv = (Iterable) $this$minus;
        for (Object element$iv : $this$filterTo$iv) {
            if (removed || !Intrinsics.areEqual(element$iv, element)) {
                z = true;
            } else {
                removed = true;
                z = false;
            }
            if (z) {
                linkedHashSet.add(element$iv);
            }
        }
        return (Set) linkedHashSet;
    }

    public static final Set minus(Set $this$minus, Object[] elements) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set linkedHashSet = new LinkedHashSet((Collection) $this$minus);
        CollectionsKt.removeAll((Collection) linkedHashSet, elements);
        return linkedHashSet;
    }

    public static final Set minus(Set $this$minus, Iterable elements) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Collection other = CollectionsKt.convertToListIfNotCollection(elements);
        if (other.isEmpty()) {
            return CollectionsKt.toSet((Iterable) $this$minus);
        }
        if (other instanceof Set) {
            Iterable $this$filterNotTo$iv = (Iterable) $this$minus;
            Set set = (Collection) new LinkedHashSet();
            for (Object element$iv : $this$filterNotTo$iv) {
                if (!other.contains(element$iv)) {
                    set.add(element$iv);
                }
            }
            return set;
        }
        Set linkedHashSet = new LinkedHashSet((Collection) $this$minus);
        linkedHashSet.removeAll(other);
        return linkedHashSet;
    }

    public static final Set minus(Set $this$minus, Sequence elements) {
        Intrinsics.checkNotNullParameter($this$minus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set linkedHashSet = new LinkedHashSet((Collection) $this$minus);
        CollectionsKt.removeAll((Collection) linkedHashSet, elements);
        return linkedHashSet;
    }

    private static final Set minusElement(Set $this$minusElement, Object element) {
        Intrinsics.checkNotNullParameter($this$minusElement, "<this>");
        return SetsKt.minus($this$minusElement, element);
    }

    public static final Set plus(Set $this$plus, Object element) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Set linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity($this$plus.size() + 1));
        linkedHashSet.addAll((Collection) $this$plus);
        linkedHashSet.add(element);
        return linkedHashSet;
    }

    public static final Set plus(Set $this$plus, Object[] elements) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity($this$plus.size() + elements.length));
        linkedHashSet.addAll((Collection) $this$plus);
        CollectionsKt.addAll((Collection) linkedHashSet, elements);
        return linkedHashSet;
    }

    public static final Set plus(Set $this$plus, Iterable elements) {
        int size;
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Number collectionSizeOrNull = CollectionsKt.collectionSizeOrNull(elements);
        if (collectionSizeOrNull != null) {
            int it = collectionSizeOrNull.intValue();
            size = $this$plus.size() + it;
        } else {
            size = $this$plus.size() * 2;
        }
        Set linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity(size));
        linkedHashSet.addAll((Collection) $this$plus);
        CollectionsKt.addAll((Collection) linkedHashSet, elements);
        return linkedHashSet;
    }

    public static final Set plus(Set $this$plus, Sequence elements) {
        Intrinsics.checkNotNullParameter($this$plus, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        Set linkedHashSet = new LinkedHashSet(MapsKt.mapCapacity($this$plus.size() * 2));
        linkedHashSet.addAll((Collection) $this$plus);
        CollectionsKt.addAll((Collection) linkedHashSet, elements);
        return linkedHashSet;
    }

    private static final Set plusElement(Set $this$plusElement, Object element) {
        Intrinsics.checkNotNullParameter($this$plusElement, "<this>");
        return SetsKt.plus($this$plusElement, element);
    }
}
