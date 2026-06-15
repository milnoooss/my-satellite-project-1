package androidx.core.content;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import androidx.core.util.Preconditions;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class IntentCompat {
    public static final String ACTION_CREATE_REMINDER = "android.intent.action.CREATE_REMINDER";
    public static final String CATEGORY_LEANBACK_LAUNCHER = "android.intent.category.LEANBACK_LAUNCHER";
    public static final String EXTRA_HTML_TEXT = "android.intent.extra.HTML_TEXT";
    public static final String EXTRA_START_PLAYBACK = "android.intent.extra.START_PLAYBACK";
    public static final String EXTRA_TIME = "android.intent.extra.TIME";

    private IntentCompat() {
    }

    public static Intent makeMainSelectorActivity(String selectorAction, String selectorCategory) {
        return Intent.makeMainSelectorActivity(selectorAction, selectorCategory);
    }

    public static Intent createManageUnusedAppRestrictionsIntent(Context context, String packageName) {
        if (!PackageManagerCompat.areUnusedAppRestrictionsAvailable(context.getPackageManager())) {
            throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts("package", packageName, (String) null));
        }
        Intent permissionRevocationSettingsIntent = new Intent("android.intent.action.AUTO_REVOKE_PERMISSIONS").setData(Uri.fromParts("package", packageName, (String) null));
        if (Build.VERSION.SDK_INT >= 30) {
            return permissionRevocationSettingsIntent;
        }
        String verifierPackageName = PackageManagerCompat.getPermissionRevocationVerifierApp(context.getPackageManager());
        return permissionRevocationSettingsIntent.setPackage((String) Preconditions.checkNotNull(verifierPackageName));
    }

    public static Object getParcelableExtra(Intent in, String name, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getParcelableExtra(in, name, cls);
        }
        Parcelable parcelableExtra = in.getParcelableExtra(name);
        if (cls.isInstance(parcelableExtra)) {
            return parcelableExtra;
        }
        return null;
    }

    public static Parcelable[] getParcelableArrayExtra(Intent in, String name, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (Parcelable[]) Api33Impl.getParcelableArrayExtra(in, name, cls);
        }
        return in.getParcelableArrayExtra(name);
    }

    public static ArrayList getParcelableArrayListExtra(Intent in, String name, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getParcelableArrayListExtra(in, name, cls);
        }
        return in.getParcelableArrayListExtra(name);
    }

    public static Serializable getSerializableExtra(Intent in, String key, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api33Impl.getSerializableExtra(in, key, cls);
        }
        Serializable serializable = in.getSerializableExtra(key);
        if (cls.isInstance(serializable)) {
            return serializable;
        }
        return null;
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static Object getParcelableExtra(Intent in, String name, Class cls) {
            return in.getParcelableExtra(name, cls);
        }

        static Object[] getParcelableArrayExtra(Intent in, String name, Class cls) {
            return in.getParcelableArrayExtra(name, cls);
        }

        static ArrayList getParcelableArrayListExtra(Intent in, String name, Class cls) {
            return in.getParcelableArrayListExtra(name, cls);
        }

        static Serializable getSerializableExtra(Intent in, String name, Class cls) {
            return in.getSerializableExtra(name, cls);
        }
    }
}
