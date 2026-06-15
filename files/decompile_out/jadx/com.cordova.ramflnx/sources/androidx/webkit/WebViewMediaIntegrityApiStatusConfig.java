package androidx.webkit;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class WebViewMediaIntegrityApiStatusConfig {
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_DISABLED = 0;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED = 2;
    public static final int WEBVIEW_MEDIA_INTEGRITY_API_ENABLED_WITHOUT_APP_IDENTITY = 1;
    private final int mDefaultStatus;
    private final Map mOverrideRules;

    public WebViewMediaIntegrityApiStatusConfig(Builder builder) {
        this.mDefaultStatus = Builder.access$000(builder);
        this.mOverrideRules = Builder.access$100(builder);
    }

    public static final class Builder {
        private final int mDefaultStatus;
        private Map mOverrideRules = new HashMap();

        static /* synthetic */ int access$000(Builder x0) {
            return x0.mDefaultStatus;
        }

        static /* synthetic */ Map access$100(Builder x0) {
            return x0.mOverrideRules;
        }

        public Builder(int defaultStatus) {
            this.mDefaultStatus = defaultStatus;
        }

        public Builder addOverrideRule(String originPattern, int permission) {
            this.mOverrideRules.put(originPattern, Integer.valueOf(permission));
            return this;
        }

        public Builder setOverrideRules(Map map) {
            this.mOverrideRules = map;
            return this;
        }

        public WebViewMediaIntegrityApiStatusConfig build() {
            return new WebViewMediaIntegrityApiStatusConfig(this);
        }
    }

    public int getDefaultStatus() {
        return this.mDefaultStatus;
    }

    public Map getOverrideRules() {
        return this.mOverrideRules;
    }
}
