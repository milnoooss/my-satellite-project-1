package androidx.core.util;

import java.util.Objects;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public interface Predicate {
    Predicate and(Predicate predicate);

    Predicate negate();

    Predicate or(Predicate predicate);

    boolean test(Object obj);

    public final /* synthetic */ class -CC {
        public static Predicate $default$and(Predicate _this, Predicate predicate) {
            Objects.requireNonNull(predicate);
            return new Predicate$$ExternalSyntheticLambda4(_this, predicate);
        }

        public static /* synthetic */ boolean $private$lambda$and$0(Predicate _this, Predicate other, Object t) {
            return _this.test(t) && other.test(t);
        }

        public static Predicate $default$negate(Predicate _this) {
            return new Predicate$$ExternalSyntheticLambda5(_this);
        }

        public static /* synthetic */ boolean $private$lambda$negate$1(Predicate _this, Object t) {
            return !_this.test(t);
        }

        public static Predicate $default$or(Predicate _this, Predicate predicate) {
            Objects.requireNonNull(predicate);
            return new Predicate$$ExternalSyntheticLambda1(_this, predicate);
        }

        public static /* synthetic */ boolean $private$lambda$or$2(Predicate _this, Predicate other, Object t) {
            return _this.test(t) || other.test(t);
        }

        public static Predicate isEqual(Object targetRef) {
            if (targetRef == null) {
                return new Predicate$$ExternalSyntheticLambda2();
            }
            return new Predicate$$ExternalSyntheticLambda3(targetRef);
        }

        public static /* synthetic */ boolean lambda$isEqual$3(Object object) {
            return Predicate$$ExternalSyntheticBackport0.m(object);
        }

        public static /* synthetic */ boolean lambda$isEqual$4(Object targetRef, Object object) {
            return targetRef.equals(object);
        }

        public static Predicate not(Predicate predicate) {
            Objects.requireNonNull(predicate);
            return predicate.negate();
        }
    }
}
