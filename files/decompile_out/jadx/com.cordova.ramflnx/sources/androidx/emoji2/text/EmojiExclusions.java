package androidx.emoji2.text;

import android.os.Build;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Set;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class EmojiExclusions {
    private EmojiExclusions() {
    }

    static Set getEmojiExclusions() {
        if (Build.VERSION.SDK_INT >= 34) {
            return EmojiExclusions_Api34.getExclusions();
        }
        return EmojiExclusions_Reflections.getExclusions();
    }

    private static class EmojiExclusions_Api34 {
        private EmojiExclusions_Api34() {
        }

        static Set getExclusions() {
            return EmojiExclusions_Reflections.getExclusions();
        }
    }

    private static class EmojiExclusions_Reflections {
        private EmojiExclusions_Reflections() {
        }

        static Set getExclusions() {
            try {
                Class<?> clazz = Class.forName("android.text.EmojiConsistency");
                Method method = clazz.getMethod("getEmojiConsistencySet", new Class[0]);
                Object result = method.invoke((Object) null, new Object[0]);
                if (result == null) {
                    return Collections.emptySet();
                }
                Set<?> resultList = (Set) result;
                for (Object item : resultList) {
                    if (!(item instanceof int[])) {
                        return Collections.emptySet();
                    }
                }
                return resultList;
            } catch (Throwable th) {
                return Collections.emptySet();
            }
        }
    }
}
