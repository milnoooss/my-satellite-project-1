package androidx.fragment.app;

import android.view.View;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import java.util.ArrayList;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class FragmentTransition {
    static final FragmentTransitionImpl PLATFORM_IMPL = new FragmentTransitionCompat21();
    static final FragmentTransitionImpl SUPPORT_IMPL = resolveSupportImpl();

    private static FragmentTransitionImpl resolveSupportImpl() {
        try {
            Class<FragmentTransitionImpl> impl = Class.forName("androidx.transition.FragmentTransitionSupport");
            return (FragmentTransitionImpl) impl.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            return null;
        }
    }

    static String findKeyForValue(ArrayMap arrayMap, String value) {
        int numElements = arrayMap.size();
        for (int i = 0; i < numElements; i++) {
            if (value.equals(arrayMap.valueAt(i))) {
                return (String) arrayMap.keyAt(i);
            }
        }
        return null;
    }

    static void retainValues(ArrayMap arrayMap, ArrayMap arrayMap2) {
        for (int i = arrayMap.size() - 1; i >= 0; i--) {
            String targetName = (String) arrayMap.valueAt(i);
            if (!arrayMap2.containsKey(targetName)) {
                arrayMap.removeAt(i);
            }
        }
    }

    static void callSharedElementStartEnd(Fragment inFragment, Fragment outFragment, boolean isPop, ArrayMap arrayMap, boolean isStart) {
        SharedElementCallback sharedElementCallback;
        if (isPop) {
            sharedElementCallback = outFragment.getEnterTransitionCallback();
        } else {
            sharedElementCallback = inFragment.getEnterTransitionCallback();
        }
        if (sharedElementCallback != null) {
            ArrayList<View> views = new ArrayList<>();
            ArrayList<String> names = new ArrayList<>();
            int count = arrayMap == null ? 0 : arrayMap.size();
            for (int i = 0; i < count; i++) {
                names.add((String) arrayMap.keyAt(i));
                views.add((View) arrayMap.valueAt(i));
            }
            if (isStart) {
                sharedElementCallback.onSharedElementStart(names, views, null);
            } else {
                sharedElementCallback.onSharedElementEnd(names, views, null);
            }
        }
    }

    static void setViewVisibility(ArrayList arrayList, int visibility) {
        if (arrayList == null) {
            return;
        }
        for (int i = arrayList.size() - 1; i >= 0; i--) {
            View view = (View) arrayList.get(i);
            view.setVisibility(visibility);
        }
    }

    static boolean supportsTransition() {
        return (PLATFORM_IMPL == null && SUPPORT_IMPL == null) ? false : true;
    }

    private FragmentTransition() {
    }
}
