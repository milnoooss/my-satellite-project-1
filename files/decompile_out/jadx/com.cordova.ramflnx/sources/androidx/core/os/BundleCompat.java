package androidx.core.os;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class BundleCompat {
    private BundleCompat() {
    }

    public static Object getParcelable(Bundle in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getParcelable(in, key, cls);
        }
        Parcelable parcelable = in.getParcelable(key);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static Parcelable[] getParcelableArray(Bundle in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (Parcelable[]) Api33Impl.getParcelableArray(in, key, cls);
        }
        return in.getParcelableArray(key);
    }

    public static ArrayList getParcelableArrayList(Bundle in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getParcelableArrayList(in, key, cls);
        }
        return in.getParcelableArrayList(key);
    }

    public static SparseArray getSparseParcelableArray(Bundle in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getSparseParcelableArray(in, key, cls);
        }
        return in.getSparseParcelableArray(key);
    }

    @Deprecated
    public static IBinder getBinder(Bundle bundle, String key) {
        return bundle.getBinder(key);
    }

    @Deprecated
    public static void putBinder(Bundle bundle, String key, IBinder binder) {
        bundle.putBinder(key, binder);
    }

    public static Serializable getSerializable(Bundle in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getSerializable(in, key, cls);
        }
        Serializable serializable = in.getSerializable(key);
        if (cls.isInstance(serializable)) {
            return serializable;
        }
        return null;
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static Object getParcelable(Bundle in, String key, Class cls) {
            return in.getParcelable(key, cls);
        }

        static Object[] getParcelableArray(Bundle in, String key, Class cls) {
            return in.getParcelableArray(key, cls);
        }

        static ArrayList getParcelableArrayList(Bundle in, String key, Class cls) {
            return in.getParcelableArrayList(key, cls);
        }

        static SparseArray getSparseParcelableArray(Bundle in, String key, Class cls) {
            return in.getSparseParcelableArray(key, cls);
        }

        static Serializable getSerializable(Bundle in, String key, Class cls) {
            return in.getSerializable(key, cls);
        }
    }
}
