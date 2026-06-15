package androidx.webkit;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public final class ProxyConfig {
    private static final String BYPASS_RULE_REMOVE_IMPLICIT = "<-loopback>";
    private static final String BYPASS_RULE_SIMPLE_NAMES = "<local>";
    private static final String DIRECT = "direct://";
    public static final String MATCH_ALL_SCHEMES = "*";
    public static final String MATCH_HTTP = "http";
    public static final String MATCH_HTTPS = "https";
    private final List mBypassRules;
    private final List mProxyRules;
    private final boolean mReverseBypass;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProxyScheme {
    }

    public ProxyConfig(List list, List list2, boolean reverseBypass) {
        this.mProxyRules = list;
        this.mBypassRules = list2;
        this.mReverseBypass = reverseBypass;
    }

    public List getProxyRules() {
        return Collections.unmodifiableList(this.mProxyRules);
    }

    public List getBypassRules() {
        return Collections.unmodifiableList(this.mBypassRules);
    }

    public boolean isReverseBypassEnabled() {
        return this.mReverseBypass;
    }

    public static final class ProxyRule {
        private final String mSchemeFilter;
        private final String mUrl;

        public ProxyRule(String schemeFilter, String url) {
            this.mSchemeFilter = schemeFilter;
            this.mUrl = url;
        }

        public ProxyRule(String url) {
            this("*", url);
        }

        public String getSchemeFilter() {
            return this.mSchemeFilter;
        }

        public String getUrl() {
            return this.mUrl;
        }
    }

    public static final class Builder {
        private final List mBypassRules;
        private final List mProxyRules;
        private boolean mReverseBypass;

        public Builder() {
            this.mReverseBypass = false;
            this.mProxyRules = new ArrayList();
            this.mBypassRules = new ArrayList();
        }

        public Builder(ProxyConfig proxyConfig) {
            this.mReverseBypass = false;
            this.mProxyRules = proxyConfig.getProxyRules();
            this.mBypassRules = proxyConfig.getBypassRules();
            this.mReverseBypass = proxyConfig.isReverseBypassEnabled();
        }

        public ProxyConfig build() {
            return new ProxyConfig(proxyRules(), bypassRules(), reverseBypass());
        }

        public Builder addProxyRule(String proxyUrl) {
            this.mProxyRules.add(new ProxyRule(proxyUrl));
            return this;
        }

        public Builder addProxyRule(String proxyUrl, String schemeFilter) {
            this.mProxyRules.add(new ProxyRule(schemeFilter, proxyUrl));
            return this;
        }

        public Builder addBypassRule(String bypassRule) {
            this.mBypassRules.add(bypassRule);
            return this;
        }

        public Builder addDirect(String schemeFilter) {
            this.mProxyRules.add(new ProxyRule(schemeFilter, "direct://"));
            return this;
        }

        public Builder addDirect() {
            return addDirect("*");
        }

        public Builder bypassSimpleHostnames() {
            return addBypassRule("<local>");
        }

        public Builder removeImplicitRules() {
            return addBypassRule("<-loopback>");
        }

        public Builder setReverseBypassEnabled(boolean reverseBypass) {
            this.mReverseBypass = reverseBypass;
            return this;
        }

        private List proxyRules() {
            return this.mProxyRules;
        }

        private List bypassRules() {
            return this.mBypassRules;
        }

        private boolean reverseBypass() {
            return this.mReverseBypass;
        }
    }
}
