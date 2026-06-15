package androidx.startup;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import androidx.tracing.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class AppInitializer {
    private static final String SECTION_NAME = "Startup";
    private static volatile AppInitializer sInstance;
    private static final Object sLock = new Object();
    final Context mContext;
    final Set mDiscovered = new HashSet();
    final Map mInitialized = new HashMap();

    AppInitializer(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static AppInitializer getInstance(Context context) {
        if (sInstance == null) {
            synchronized (sLock) {
                if (sInstance == null) {
                    sInstance = new AppInitializer(context);
                }
            }
        }
        return sInstance;
    }

    static void setDelegate(AppInitializer delegate) {
        synchronized (sLock) {
            sInstance = delegate;
        }
    }

    public Object initializeComponent(Class cls) {
        return doInitialize(cls);
    }

    public boolean isEagerlyInitialized(Class cls) {
        return this.mDiscovered.contains(cls);
    }

    Object doInitialize(Class cls) {
        Object result;
        synchronized (sLock) {
            result = this.mInitialized.get(cls);
            if (result == null) {
                result = doInitialize(cls, new HashSet());
            }
        }
        return result;
    }

    private Object doInitialize(Class cls, Set set) {
        Object result;
        boolean isTracingEnabled = Trace.isEnabled();
        if (isTracingEnabled) {
            try {
                Trace.beginSection(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (set.contains(cls)) {
            String message = String.format("Cannot initialize %s. Cycle detected.", new Object[]{cls.getName()});
            throw new IllegalStateException(message);
        }
        if (!this.mInitialized.containsKey(cls)) {
            set.add(cls);
            try {
                Object instance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                Initializer<?> initializer = (Initializer) instance;
                List<Class<? extends Initializer<?>>> dependencies = initializer.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class<? extends Initializer<?>> clazz : dependencies) {
                        if (!this.mInitialized.containsKey(clazz)) {
                            doInitialize(clazz, set);
                        }
                    }
                }
                result = initializer.create(this.mContext);
                set.remove(cls);
                this.mInitialized.put(cls, result);
            } catch (Throwable throwable) {
                throw new StartupException(throwable);
            }
        } else {
            result = this.mInitialized.get(cls);
        }
        return result;
    }

    void discoverAndInitialize() {
        try {
            try {
                Trace.beginSection("Startup");
                ComponentName provider = new ComponentName(this.mContext.getPackageName(), InitializationProvider.class.getName());
                ProviderInfo providerInfo = this.mContext.getPackageManager().getProviderInfo(provider, 128);
                Bundle metadata = providerInfo.metaData;
                discoverAndInitialize(metadata);
            } catch (PackageManager.NameNotFoundException exception) {
                throw new StartupException((Throwable) exception);
            }
        } finally {
            Trace.endSection();
        }
    }

    void discoverAndInitialize(Bundle metadata) {
        String startup = this.mContext.getString(R.string.androidx_startup);
        if (metadata != null) {
            try {
                HashSet hashSet = new HashSet();
                Set<String> keys = metadata.keySet();
                for (String key : keys) {
                    String value = metadata.getString(key, (String) null);
                    if (startup.equals(value)) {
                        Class<?> clazz = Class.forName(key);
                        if (Initializer.class.isAssignableFrom(clazz)) {
                            this.mDiscovered.add(clazz);
                        }
                    }
                }
                for (Class<? extends Initializer<?>> component : this.mDiscovered) {
                    doInitialize(component, hashSet);
                }
            } catch (ClassNotFoundException exception) {
                throw new StartupException((Throwable) exception);
            }
        }
    }
}
