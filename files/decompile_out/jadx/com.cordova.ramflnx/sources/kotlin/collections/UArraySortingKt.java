package kotlin.collections;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport4;
import kotlin.UByte$$ExternalSyntheticBackport5;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UArraySorting.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001e\u0010\u0014\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001f\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b \u0010\u0018\u001a'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0001¢\u0006\u0004\b!\u0010\u001a¨\u0006\""}, d2 = {"partition", "", "array", "Lkotlin/UByteArray;", "left", "right", "partition-4UcCI2c", "([BII)I", "Lkotlin/UIntArray;", "partition-oBK06Vg", "([III)I", "Lkotlin/ULongArray;", "partition--nroSd4", "([JII)I", "Lkotlin/UShortArray;", "partition-Aa5vz7o", "([SII)I", "quickSort", "", "quickSort-4UcCI2c", "([BII)V", "quickSort-oBK06Vg", "([III)V", "quickSort--nroSd4", "([JII)V", "quickSort-Aa5vz7o", "([SII)V", "sortArray", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray-oBK06Vg", "sortArray--nroSd4", "sortArray-Aa5vz7o", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class UArraySortingKt {
    private static final int partition-4UcCI2c(byte[] array, int left, int right) {
        int i = left;
        int j = right;
        byte pivot = UByteArray.get-w2LRezQ(array, (left + right) / 2);
        while (i <= j) {
            while (Intrinsics.compare(UByteArray.get-w2LRezQ(array, i) & 255, pivot & 255) < 0) {
                i++;
            }
            while (Intrinsics.compare(UByteArray.get-w2LRezQ(array, j) & 255, pivot & 255) > 0) {
                j--;
            }
            if (i <= j) {
                byte tmp = UByteArray.get-w2LRezQ(array, i);
                UByteArray.set-VurrAj0(array, i, UByteArray.get-w2LRezQ(array, j));
                UByteArray.set-VurrAj0(array, j, tmp);
                i++;
                j--;
            }
        }
        return i;
    }

    private static final void quickSort-4UcCI2c(byte[] array, int left, int right) {
        int index = partition-4UcCI2c(array, left, right);
        if (left < index - 1) {
            quickSort-4UcCI2c(array, left, index - 1);
        }
        if (index < right) {
            quickSort-4UcCI2c(array, index, right);
        }
    }

    private static final int partition-Aa5vz7o(short[] array, int left, int right) {
        int i = left;
        int j = right;
        short pivot = UShortArray.get-Mh2AYeg(array, (left + right) / 2);
        while (i <= j) {
            while (Intrinsics.compare(UShortArray.get-Mh2AYeg(array, i) & 65535, pivot & 65535) < 0) {
                i++;
            }
            while (Intrinsics.compare(UShortArray.get-Mh2AYeg(array, j) & 65535, pivot & 65535) > 0) {
                j--;
            }
            if (i <= j) {
                short tmp = UShortArray.get-Mh2AYeg(array, i);
                UShortArray.set-01HTLdE(array, i, UShortArray.get-Mh2AYeg(array, j));
                UShortArray.set-01HTLdE(array, j, tmp);
                i++;
                j--;
            }
        }
        return i;
    }

    private static final void quickSort-Aa5vz7o(short[] array, int left, int right) {
        int index = partition-Aa5vz7o(array, left, right);
        if (left < index - 1) {
            quickSort-Aa5vz7o(array, left, index - 1);
        }
        if (index < right) {
            quickSort-Aa5vz7o(array, index, right);
        }
    }

    private static final int partition-oBK06Vg(int[] array, int left, int right) {
        int i = left;
        int j = right;
        int pivot = UIntArray.get-pVg5ArA(array, (left + right) / 2);
        while (i <= j) {
            while (UByte$$ExternalSyntheticBackport5.m(UIntArray.get-pVg5ArA(array, i), pivot) < 0) {
                i++;
            }
            while (UByte$$ExternalSyntheticBackport5.m(UIntArray.get-pVg5ArA(array, j), pivot) > 0) {
                j--;
            }
            if (i <= j) {
                int tmp = UIntArray.get-pVg5ArA(array, i);
                UIntArray.set-VXSXFK8(array, i, UIntArray.get-pVg5ArA(array, j));
                UIntArray.set-VXSXFK8(array, j, tmp);
                i++;
                j--;
            }
        }
        return i;
    }

    private static final void quickSort-oBK06Vg(int[] array, int left, int right) {
        int index = partition-oBK06Vg(array, left, right);
        if (left < index - 1) {
            quickSort-oBK06Vg(array, left, index - 1);
        }
        if (index < right) {
            quickSort-oBK06Vg(array, index, right);
        }
    }

    private static final int partition--nroSd4(long[] array, int left, int right) {
        int i = left;
        int j = right;
        long pivot = ULongArray.get-s-VKNKU(array, (left + right) / 2);
        while (i <= j) {
            while (UByte$$ExternalSyntheticBackport4.m(ULongArray.get-s-VKNKU(array, i), pivot) < 0) {
                i++;
            }
            while (UByte$$ExternalSyntheticBackport4.m(ULongArray.get-s-VKNKU(array, j), pivot) > 0) {
                j--;
            }
            if (i <= j) {
                long tmp = ULongArray.get-s-VKNKU(array, i);
                ULongArray.set-k8EXiF4(array, i, ULongArray.get-s-VKNKU(array, j));
                ULongArray.set-k8EXiF4(array, j, tmp);
                i++;
                j--;
            }
        }
        return i;
    }

    private static final void quickSort--nroSd4(long[] array, int left, int right) {
        int index = partition--nroSd4(array, left, right);
        if (left < index - 1) {
            quickSort--nroSd4(array, left, index - 1);
        }
        if (index < right) {
            quickSort--nroSd4(array, index, right);
        }
    }

    public static final void sortArray-4UcCI2c(byte[] array, int fromIndex, int toIndex) {
        Intrinsics.checkNotNullParameter(array, "array");
        quickSort-4UcCI2c(array, fromIndex, toIndex - 1);
    }

    public static final void sortArray-Aa5vz7o(short[] array, int fromIndex, int toIndex) {
        Intrinsics.checkNotNullParameter(array, "array");
        quickSort-Aa5vz7o(array, fromIndex, toIndex - 1);
    }

    public static final void sortArray-oBK06Vg(int[] array, int fromIndex, int toIndex) {
        Intrinsics.checkNotNullParameter(array, "array");
        quickSort-oBK06Vg(array, fromIndex, toIndex - 1);
    }

    public static final void sortArray--nroSd4(long[] array, int fromIndex, int toIndex) {
        Intrinsics.checkNotNullParameter(array, "array");
        quickSort--nroSd4(array, fromIndex, toIndex - 1);
    }
}
