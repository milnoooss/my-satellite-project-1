package androidx.webkit.internal;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class ApiHelperForTiramisu {
    private ApiHelperForTiramisu() {
    }

    static PackageManager.ComponentInfoFlags of(long value) {
        return PackageManager.ComponentInfoFlags.of(value);
    }

    static ServiceInfo getServiceInfo(PackageManager packageManager, ComponentName component, PackageManager.ComponentInfoFlags flags) throws PackageManager.NameNotFoundException {
        return packageManager.getServiceInfo(component, flags);
    }
}
