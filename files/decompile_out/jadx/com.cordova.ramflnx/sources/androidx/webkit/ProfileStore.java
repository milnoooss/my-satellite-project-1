package androidx.webkit;

import androidx.webkit.internal.ApiFeature;
import androidx.webkit.internal.ProfileStoreImpl;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.util.List;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public interface ProfileStore {
    boolean deleteProfile(String str);

    List getAllProfileNames();

    Profile getOrCreateProfile(String str);

    Profile getProfile(String str);

    public final /* synthetic */ class -CC {
        public static ProfileStore getInstance() {
            ApiFeature.NoFramework feature = WebViewFeatureInternal.MULTI_PROFILE;
            if (feature.isSupportedByWebView()) {
                return ProfileStoreImpl.getInstance();
            }
            throw WebViewFeatureInternal.getUnsupportedOperationException();
        }
    }
}
