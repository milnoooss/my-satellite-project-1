package kotlin.internal;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport1;
import kotlin.UByte$$ExternalSyntheticBackport2;
import kotlin.UByte$$ExternalSyntheticBackport4;
import kotlin.UByte$$ExternalSyntheticBackport5;
import kotlin.UInt;
import kotlin.ULong;

/* compiled from: UProgressionUtil.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a'\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u0000\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u000f\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"differenceModulo", "Lkotlin/UInt;", "a", "b", "c", "differenceModulo-WZ9TVnA", "(III)I", "Lkotlin/ULong;", "differenceModulo-sambcqE", "(JJJ)J", "getProgressionLastElement", "start", "end", "step", "", "getProgressionLastElement-Nkh28Cs", "", "getProgressionLastElement-7ftBX0g", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class UProgressionUtilKt {
    private static final int differenceModulo-WZ9TVnA(int a, int b, int c) {
        int ac = UByte$$ExternalSyntheticBackport1.m(a, c);
        int bc = UByte$$ExternalSyntheticBackport1.m(b, c);
        return UInt.constructor-impl(UByte$$ExternalSyntheticBackport5.m(ac, bc) >= 0 ? ac - bc : UInt.constructor-impl(ac - bc) + c);
    }

    private static final long differenceModulo-sambcqE(long a, long b, long c) {
        long ac = UByte$$ExternalSyntheticBackport2.m(a, c);
        long bc = UByte$$ExternalSyntheticBackport2.m(b, c);
        return ULong.constructor-impl(UByte$$ExternalSyntheticBackport4.m(ac, bc) >= 0 ? ac - bc : ULong.constructor-impl(ac - bc) + c);
    }

    public static final int getProgressionLastElement-Nkh28Cs(int start, int end, int step) {
        if (step > 0) {
            if (UByte$$ExternalSyntheticBackport5.m(start, end) < 0) {
                return UInt.constructor-impl(end - differenceModulo-WZ9TVnA(end, start, UInt.constructor-impl(step)));
            }
        } else {
            if (step >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (UByte$$ExternalSyntheticBackport5.m(start, end) > 0) {
                return UInt.constructor-impl(differenceModulo-WZ9TVnA(start, end, UInt.constructor-impl(-step)) + end);
            }
        }
        return end;
    }

    public static final long getProgressionLastElement-7ftBX0g(long start, long end, long step) {
        if (step > 0) {
            if (UByte$$ExternalSyntheticBackport4.m(start, end) < 0) {
                return ULong.constructor-impl(end - differenceModulo-sambcqE(end, start, ULong.constructor-impl(step)));
            }
        } else {
            if (step >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (UByte$$ExternalSyntheticBackport4.m(start, end) > 0) {
                return ULong.constructor-impl(differenceModulo-sambcqE(start, end, ULong.constructor-impl(-step)) + end);
            }
        }
        return end;
    }
}
