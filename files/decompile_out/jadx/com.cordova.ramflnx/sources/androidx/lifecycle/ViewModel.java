package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public abstract class ViewModel {
    private final Map mBagOfTags = new HashMap();
    private final Set mCloseables = new LinkedHashSet();
    private volatile boolean mCleared = false;

    public ViewModel() {
    }

    public ViewModel(Closeable... closeables) {
        this.mCloseables.addAll(Arrays.asList(closeables));
    }

    public void addCloseable(Closeable closeable) {
        if (this.mCloseables != null) {
            synchronized (this.mCloseables) {
                this.mCloseables.add(closeable);
            }
        }
    }

    protected void onCleared() {
    }

    final void clear() {
        this.mCleared = true;
        if (this.mBagOfTags != null) {
            synchronized (this.mBagOfTags) {
                for (Object value : this.mBagOfTags.values()) {
                    closeWithRuntimeException(value);
                }
            }
        }
        if (this.mCloseables != null) {
            synchronized (this.mCloseables) {
                for (Closeable closeable : this.mCloseables) {
                    closeWithRuntimeException(closeable);
                }
            }
        }
        onCleared();
    }

    Object setTagIfAbsent(String key, Object obj) {
        Object obj2;
        synchronized (this.mBagOfTags) {
            obj2 = this.mBagOfTags.get(key);
            if (obj2 == null) {
                this.mBagOfTags.put(key, obj);
            }
        }
        Object obj3 = obj2 == null ? obj : obj2;
        if (this.mCleared) {
            closeWithRuntimeException(obj3);
        }
        return obj3;
    }

    Object getTag(String key) {
        Object obj;
        if (this.mBagOfTags == null) {
            return null;
        }
        synchronized (this.mBagOfTags) {
            obj = this.mBagOfTags.get(key);
        }
        return obj;
    }

    private static void closeWithRuntimeException(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
