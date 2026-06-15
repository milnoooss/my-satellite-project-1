package androidx.core.os;

import android.os.BadParcelableException;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class ParcelCompat {
    public static boolean readBoolean(Parcel in) {
        return in.readInt() != 0;
    }

    public static void writeBoolean(Parcel parcel, boolean z) {
        parcel.writeInt(z ? 1 : 0);
    }

    public static void readList(Parcel in, List list, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api33Impl.readList(in, list, loader, cls);
        } else {
            in.readList(list, loader);
        }
    }

    public static ArrayList readArrayList(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readArrayList(in, loader, cls);
        }
        return in.readArrayList(loader);
    }

    public static Object[] readArray(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readArray(in, loader, cls);
        }
        return in.readArray(loader);
    }

    public static SparseArray readSparseArray(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readSparseArray(in, loader, cls);
        }
        return in.readSparseArray(loader);
    }

    public static void readMap(Parcel in, Map map, ClassLoader loader, Class cls, Class cls2) {
        if (Build.VERSION.SDK_INT >= 34) {
            Api33Impl.readMap(in, map, loader, cls, cls2);
        } else {
            in.readMap(map, loader);
        }
    }

    public static HashMap readHashMap(Parcel in, ClassLoader loader, Class cls, Class cls2) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readHashMap(in, loader, cls, cls2);
        }
        return in.readHashMap(loader);
    }

    public static Parcelable readParcelable(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readParcelable(in, loader, cls);
        }
        Parcelable readParcelable = in.readParcelable(loader);
        if (readParcelable != null && !cls.isInstance(readParcelable)) {
            throw new BadParcelableException("Parcelable " + readParcelable.getClass() + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
        }
        return readParcelable;
    }

    public static Parcelable.Creator readParcelableCreator(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readParcelableCreator(in, loader, cls);
        }
        return Api30Impl.readParcelableCreator(in, loader);
    }

    @Deprecated
    public static Object[] readParcelableArray(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readParcelableArray(in, loader, cls);
        }
        Parcelable[] parcelables = in.readParcelableArray(loader);
        if (cls.isAssignableFrom(Parcelable.class)) {
            return parcelables;
        }
        Object[] objArr = (Object[]) Array.newInstance(cls, parcelables.length);
        for (int i = 0; i < parcelables.length; i++) {
            try {
                objArr[i] = cls.cast(parcelables[i]);
            } catch (ClassCastException e) {
                throw new BadParcelableException("Parcelable at index " + i + " is not a subclass of required class " + cls.getName() + " provided in the parameter");
            }
        }
        return objArr;
    }

    public static Parcelable[] readParcelableArrayTyped(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (Parcelable[]) Api33Impl.readParcelableArray(in, loader, cls);
        }
        return in.readParcelableArray(loader);
    }

    public static List readParcelableList(Parcel in, List list, ClassLoader cl, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.readParcelableList(in, list, cl, cls);
        }
        return Api29Impl.readParcelableList(in, list, cl);
    }

    public static Serializable readSerializable(Parcel in, ClassLoader loader, Class cls) {
        if (Build.VERSION.SDK_INT >= 33) {
            return Api33Impl.readSerializable(in, loader, cls);
        }
        return in.readSerializable();
    }

    private ParcelCompat() {
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static List readParcelableList(Parcel in, List list, ClassLoader cl) {
            return in.readParcelableList(list, cl);
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static Parcelable.Creator readParcelableCreator(Parcel in, ClassLoader loader) {
            return in.readParcelableCreator(loader);
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static Serializable readSerializable(Parcel in, ClassLoader loader, Class cls) {
            return (Serializable) in.readSerializable(loader, cls);
        }

        static Parcelable readParcelable(Parcel in, ClassLoader loader, Class cls) {
            return (Parcelable) in.readParcelable(loader, cls);
        }

        static Parcelable.Creator readParcelableCreator(Parcel in, ClassLoader loader, Class cls) {
            return in.readParcelableCreator(loader, cls);
        }

        static Object[] readParcelableArray(Parcel in, ClassLoader loader, Class cls) {
            return in.readParcelableArray(loader, cls);
        }

        static List readParcelableList(Parcel in, List list, ClassLoader cl, Class cls) {
            return in.readParcelableList(list, cl, cls);
        }

        static void readList(Parcel in, List list, ClassLoader loader, Class cls) {
            in.readList(list, loader, cls);
        }

        static ArrayList readArrayList(Parcel in, ClassLoader loader, Class cls) {
            return in.readArrayList(loader, cls);
        }

        static Object[] readArray(Parcel in, ClassLoader loader, Class cls) {
            return in.readArray(loader, cls);
        }

        static SparseArray readSparseArray(Parcel in, ClassLoader loader, Class cls) {
            return in.readSparseArray(loader, cls);
        }

        static void readMap(Parcel in, Map map, ClassLoader loader, Class cls, Class cls2) {
            in.readMap(map, loader, cls, cls2);
        }

        static HashMap readHashMap(Parcel in, ClassLoader loader, Class cls, Class cls2) {
            return in.readHashMap(loader, cls, cls2);
        }
    }
}
