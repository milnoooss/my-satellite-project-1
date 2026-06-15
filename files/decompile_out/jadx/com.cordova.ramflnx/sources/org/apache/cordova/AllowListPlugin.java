package org.apache.cordova;

import android.content.Context;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public class AllowListPlugin extends CordovaPlugin {
    protected static final String LOG_TAG = "CordovaAllowListPlugin";
    public static final String PLUGIN_NAME = "CordovaAllowListPlugin";
    private AllowList allowedIntents;
    private AllowList allowedNavigations;
    private AllowList allowedRequests;

    static /* bridge */ /* synthetic */ AllowList -$$Nest$fgetallowedIntents(AllowListPlugin allowListPlugin) {
        return allowListPlugin.allowedIntents;
    }

    static /* bridge */ /* synthetic */ AllowList -$$Nest$fgetallowedNavigations(AllowListPlugin allowListPlugin) {
        return allowListPlugin.allowedNavigations;
    }

    static /* bridge */ /* synthetic */ AllowList -$$Nest$fgetallowedRequests(AllowListPlugin allowListPlugin) {
        return allowListPlugin.allowedRequests;
    }

    public AllowListPlugin() {
    }

    public AllowListPlugin(Context context) {
        this(new AllowList(), new AllowList(), null);
        new CustomConfigXmlParser(this, null).parse(context);
    }

    public AllowListPlugin(XmlPullParser xmlParser) {
        this(new AllowList(), new AllowList(), null);
        new CustomConfigXmlParser(this, null).parse(xmlParser);
    }

    public AllowListPlugin(AllowList allowedNavigations, AllowList allowedIntents, AllowList allowedRequests) {
        if (allowedRequests == null) {
            allowedRequests = new AllowList();
            allowedRequests.addAllowListEntry("file:///*", false);
            allowedRequests.addAllowListEntry("data:*", false);
        }
        this.allowedNavigations = allowedNavigations;
        this.allowedIntents = allowedIntents;
        this.allowedRequests = allowedRequests;
    }

    public void pluginInitialize() {
        if (this.allowedNavigations == null) {
            this.allowedNavigations = new AllowList();
            this.allowedIntents = new AllowList();
            this.allowedRequests = new AllowList();
            new CustomConfigXmlParser(this, null).parse(this.webView.getContext());
        }
    }

    private class CustomConfigXmlParser extends ConfigXmlParser {
        private CordovaPreferences prefs;

        /* synthetic */ CustomConfigXmlParser(AllowListPlugin allowListPlugin, AllowListPlugin-IA r2) {
            this();
        }

        private CustomConfigXmlParser() {
            this.prefs = new CordovaPreferences();
        }

        public void handleStartTag(XmlPullParser xml) {
            String origin;
            String strNode = xml.getName();
            boolean z = false;
            if (strNode.equals("content")) {
                String startPage = xml.getAttributeValue((String) null, "src");
                AllowListPlugin.-$$Nest$fgetallowedNavigations(AllowListPlugin.this).addAllowListEntry(startPage, false);
                return;
            }
            if (strNode.equals("allow-navigation")) {
                String origin2 = xml.getAttributeValue((String) null, "href");
                if ("*".equals(origin2)) {
                    AllowListPlugin.-$$Nest$fgetallowedNavigations(AllowListPlugin.this).addAllowListEntry("http://*/*", false);
                    AllowListPlugin.-$$Nest$fgetallowedNavigations(AllowListPlugin.this).addAllowListEntry("https://*/*", false);
                    AllowListPlugin.-$$Nest$fgetallowedNavigations(AllowListPlugin.this).addAllowListEntry("data:*", false);
                    return;
                }
                AllowListPlugin.-$$Nest$fgetallowedNavigations(AllowListPlugin.this).addAllowListEntry(origin2, false);
                return;
            }
            if (strNode.equals("allow-intent")) {
                AllowListPlugin.-$$Nest$fgetallowedIntents(AllowListPlugin.this).addAllowListEntry(xml.getAttributeValue((String) null, "href"), false);
                return;
            }
            if (strNode.equals("access") && (origin = xml.getAttributeValue((String) null, "origin")) != null) {
                if ("*".equals(origin)) {
                    AllowListPlugin.-$$Nest$fgetallowedRequests(AllowListPlugin.this).addAllowListEntry("http://*/*", false);
                    AllowListPlugin.-$$Nest$fgetallowedRequests(AllowListPlugin.this).addAllowListEntry("https://*/*", false);
                    return;
                }
                String subdomains = xml.getAttributeValue((String) null, "subdomains");
                AllowList allowList = AllowListPlugin.-$$Nest$fgetallowedRequests(AllowListPlugin.this);
                if (subdomains != null && subdomains.compareToIgnoreCase("true") == 0) {
                    z = true;
                }
                allowList.addAllowListEntry(origin, z);
            }
        }

        public void handleEndTag(XmlPullParser xml) {
        }
    }

    public Boolean shouldAllowNavigation(String url) {
        if (this.allowedNavigations.isUrlAllowListed(url)) {
            return true;
        }
        return null;
    }

    public Boolean shouldAllowRequest(String url) {
        if (Boolean.TRUE.equals(shouldAllowNavigation(url)) || this.allowedRequests.isUrlAllowListed(url)) {
            return true;
        }
        return null;
    }

    public Boolean shouldOpenExternalUrl(String url) {
        if (this.allowedIntents.isUrlAllowListed(url)) {
            return true;
        }
        return null;
    }

    public AllowList getAllowedNavigations() {
        return this.allowedNavigations;
    }

    public void setAllowedNavigations(AllowList allowedNavigations) {
        this.allowedNavigations = allowedNavigations;
    }

    public AllowList getAllowedIntents() {
        return this.allowedIntents;
    }

    public void setAllowedIntents(AllowList allowedIntents) {
        this.allowedIntents = allowedIntents;
    }

    public AllowList getAllowedRequests() {
        return this.allowedRequests;
    }

    public void setAllowedRequests(AllowList allowedRequests) {
        this.allowedRequests = allowedRequests;
    }
}
