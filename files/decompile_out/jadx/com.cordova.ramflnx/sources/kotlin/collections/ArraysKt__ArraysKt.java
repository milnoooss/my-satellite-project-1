package kotlin.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.collections.unsigned.UArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: Arrays.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002*\f\u0012\u0006\b\u0001\u0012\u0002H\u0002\u0018\u00010\u0003H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\u0002*\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00032\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0015\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u00030\u0003¢\u0006\u0002\u0010\u0016\u001a;\u0010\u0017\u001a\u0002H\u0018\"\u0010\b\u0000\u0010\u0019*\u0006\u0012\u0002\b\u00030\u0003*\u0002H\u0018\"\u0004\b\u0001\u0010\u0018*\u0002H\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001bH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\u00020\u0001*\b\u0012\u0002\b\u0003\u0018\u00010\u0003H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000¢\u0006\u0002\u0010\u001e\u001aG\u0010\u001f\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u00150 \"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0018*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00180 0\u0003¢\u0006\u0002\u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"contentDeepEqualsImpl", "", "T", "", "other", "contentDeepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", "contentDeepToStringImpl", "", "contentDeepToString", "([Ljava/lang/Object;)Ljava/lang/String;", "contentDeepToStringInternal", "", "result", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "processed", "", "contentDeepToStringInternal$ArraysKt__ArraysKt", "([Ljava/lang/Object;Ljava/lang/StringBuilder;Ljava/util/List;)V", "flatten", "", "([[Ljava/lang/Object;)Ljava/util/List;", "ifEmpty", "R", "C", "defaultValue", "Lkotlin/Function0;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "isNullOrEmpty", "([Ljava/lang/Object;)Z", "unzip", "Lkotlin/Pair;", "([Lkotlin/Pair;)Lkotlin/Pair;", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/ArraysKt")
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class ArraysKt__ArraysKt extends ArraysKt__ArraysJVMKt {
    public static final List flatten(Object[][] $this$flatten) {
        Intrinsics.checkNotNullParameter($this$flatten, "<this>");
        int i = 0;
        for (Object[] it : $this$flatten) {
            i += it.length;
        }
        Collection arrayList = new ArrayList(i);
        for (Object[] element : $this$flatten) {
            CollectionsKt.addAll(arrayList, element);
        }
        return (List) arrayList;
    }

    public static final Pair unzip(Pair[] $this$unzip) {
        Intrinsics.checkNotNullParameter($this$unzip, "<this>");
        ArrayList listT = new ArrayList($this$unzip.length);
        ArrayList listR = new ArrayList($this$unzip.length);
        for (Pair pair : $this$unzip) {
            listT.add(pair.getFirst());
            listR.add(pair.getSecond());
        }
        return TuplesKt.to(listT, listR);
    }

    private static final boolean isNullOrEmpty(Object[] $this$isNullOrEmpty) {
        if ($this$isNullOrEmpty != null) {
            return $this$isNullOrEmpty.length == 0;
        }
        return true;
    }

    private static final Object ifEmpty(Object[] $this$ifEmpty, Function0 defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return $this$ifEmpty.length == 0 ? defaultValue.invoke() : $this$ifEmpty;
    }

    public static final boolean contentDeepEquals(Object[] $this$contentDeepEqualsImpl, Object[] other) {
        if ($this$contentDeepEqualsImpl == other) {
            return true;
        }
        if ($this$contentDeepEqualsImpl == null || other == null || $this$contentDeepEqualsImpl.length != other.length) {
            return false;
        }
        int length = $this$contentDeepEqualsImpl.length;
        for (int i = 0; i < length; i++) {
            Object v1 = $this$contentDeepEqualsImpl[i];
            Object v2 = other[i];
            if (v1 != v2) {
                if (v1 == null || v2 == null) {
                    return false;
                }
                if ((v1 instanceof Object[]) && (v2 instanceof Object[])) {
                    if (!ArraysKt.contentDeepEquals((Object[]) v1, (Object[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof byte[]) && (v2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) v1, (byte[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof short[]) && (v2 instanceof short[])) {
                    if (!Arrays.equals((short[]) v1, (short[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof int[]) && (v2 instanceof int[])) {
                    if (!Arrays.equals((int[]) v1, (int[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof long[]) && (v2 instanceof long[])) {
                    if (!Arrays.equals((long[]) v1, (long[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof float[]) && (v2 instanceof float[])) {
                    if (!Arrays.equals((float[]) v1, (float[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof double[]) && (v2 instanceof double[])) {
                    if (!Arrays.equals((double[]) v1, (double[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof char[]) && (v2 instanceof char[])) {
                    if (!Arrays.equals((char[]) v1, (char[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof boolean[]) && (v2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) v1, (boolean[]) v2)) {
                        return false;
                    }
                } else if ((v1 instanceof UByteArray) && (v2 instanceof UByteArray)) {
                    if (!UArraysKt.contentEquals-kV0jMPg(((UByteArray) v1).unbox-impl(), ((UByteArray) v2).unbox-impl())) {
                        return false;
                    }
                } else if ((v1 instanceof UShortArray) && (v2 instanceof UShortArray)) {
                    if (!UArraysKt.contentEquals-FGO6Aew(((UShortArray) v1).getStorage(), ((UShortArray) v2).getStorage())) {
                        return false;
                    }
                } else if ((v1 instanceof UIntArray) && (v2 instanceof UIntArray)) {
                    if (!UArraysKt.contentEquals-KJPZfPQ(((UIntArray) v1).unbox-impl(), ((UIntArray) v2).unbox-impl())) {
                        return false;
                    }
                } else if ((v1 instanceof ULongArray) && (v2 instanceof ULongArray)) {
                    if (!UArraysKt.contentEquals-lec5QzE(((ULongArray) v1).getStorage(), ((ULongArray) v2).getStorage())) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(v1, v2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final String contentDeepToString(Object[] $this$contentDeepToStringImpl) {
        if ($this$contentDeepToStringImpl == null) {
            return "null";
        }
        int length = (RangesKt.coerceAtMost($this$contentDeepToStringImpl.length, 429496729) * 5) + 2;
        StringBuilder $this$contentDeepToStringImpl_u24lambda_u242 = new StringBuilder(length);
        contentDeepToStringInternal$ArraysKt__ArraysKt($this$contentDeepToStringImpl, $this$contentDeepToStringImpl_u24lambda_u242, new ArrayList());
        String sb = $this$contentDeepToStringImpl_u24lambda_u242.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        return sb;
    }

    private static final void contentDeepToStringInternal$ArraysKt__ArraysKt(Object[] objArr, StringBuilder sb, List list) {
        if (list.contains(objArr)) {
            sb.append("[...]");
            return;
        }
        list.add(objArr);
        sb.append('[');
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            Object obj = objArr[i];
            if (obj == null) {
                sb.append("null");
            } else if (obj instanceof Object[]) {
                contentDeepToStringInternal$ArraysKt__ArraysKt((Object[]) obj, sb, list);
            } else if (obj instanceof byte[]) {
                String arrays = Arrays.toString((byte[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
                sb.append(arrays);
            } else if (obj instanceof short[]) {
                String arrays2 = Arrays.toString((short[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays2, "toString(...)");
                sb.append(arrays2);
            } else if (obj instanceof int[]) {
                String arrays3 = Arrays.toString((int[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays3, "toString(...)");
                sb.append(arrays3);
            } else if (obj instanceof long[]) {
                String arrays4 = Arrays.toString((long[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays4, "toString(...)");
                sb.append(arrays4);
            } else if (obj instanceof float[]) {
                String arrays5 = Arrays.toString((float[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays5, "toString(...)");
                sb.append(arrays5);
            } else if (obj instanceof double[]) {
                String arrays6 = Arrays.toString((double[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays6, "toString(...)");
                sb.append(arrays6);
            } else if (obj instanceof char[]) {
                String arrays7 = Arrays.toString((char[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays7, "toString(...)");
                sb.append(arrays7);
            } else if (obj instanceof boolean[]) {
                String arrays8 = Arrays.toString((boolean[]) obj);
                Intrinsics.checkNotNullExpressionValue(arrays8, "toString(...)");
                sb.append(arrays8);
            } else if (obj instanceof UByteArray) {
                UByteArray uByteArray = (UByteArray) obj;
                sb.append(UArraysKt.contentToString-2csIQuQ(uByteArray != null ? uByteArray.unbox-impl() : null));
            } else if (obj instanceof UShortArray) {
                UShortArray uShortArray = (UShortArray) obj;
                sb.append(UArraysKt.contentToString-d-6D3K8(uShortArray != null ? uShortArray.getStorage() : null));
            } else if (obj instanceof UIntArray) {
                UIntArray uIntArray = (UIntArray) obj;
                sb.append(UArraysKt.contentToString-XUkPCBk(uIntArray != null ? uIntArray.unbox-impl() : null));
            } else if (obj instanceof ULongArray) {
                ULongArray uLongArray = (ULongArray) obj;
                sb.append(UArraysKt.contentToString-uLth9ew(uLongArray != null ? uLongArray.getStorage() : null));
            } else {
                sb.append(obj.toString());
            }
        }
        sb.append(']');
        list.remove(CollectionsKt.getLastIndex(list));
    }
}
