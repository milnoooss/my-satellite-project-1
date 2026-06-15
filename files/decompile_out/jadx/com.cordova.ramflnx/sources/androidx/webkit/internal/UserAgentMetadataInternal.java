package androidx.webkit.internal;

import androidx.webkit.UserAgentMetadata;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class UserAgentMetadataInternal {
    private static final String ARCHITECTURE = "ARCHITECTURE";
    private static final String BITNESS = "BITNESS";
    private static final int BRAND_VERSION_LENGTH = 3;
    private static final String BRAND_VERSION_LIST = "BRAND_VERSION_LIST";
    private static final String FULL_VERSION = "FULL_VERSION";
    private static final String MOBILE = "MOBILE";
    private static final String MODEL = "MODEL";
    private static final String PLATFORM = "PLATFORM";
    private static final String PLATFORM_VERSION = "PLATFORM_VERSION";
    private static final String WOW64 = "WOW64";

    static Map convertUserAgentMetadataToMap(UserAgentMetadata uaMetadata) {
        HashMap hashMap = new HashMap();
        hashMap.put("BRAND_VERSION_LIST", getBrandVersionArray(uaMetadata.getBrandVersionList()));
        hashMap.put("FULL_VERSION", uaMetadata.getFullVersion());
        hashMap.put("PLATFORM", uaMetadata.getPlatform());
        hashMap.put("PLATFORM_VERSION", uaMetadata.getPlatformVersion());
        hashMap.put("ARCHITECTURE", uaMetadata.getArchitecture());
        hashMap.put("MODEL", uaMetadata.getModel());
        hashMap.put("MOBILE", Boolean.valueOf(uaMetadata.isMobile()));
        hashMap.put("BITNESS", Integer.valueOf(uaMetadata.getBitness()));
        hashMap.put("WOW64", Boolean.valueOf(uaMetadata.isWow64()));
        return hashMap;
    }

    private static String[][] getBrandVersionArray(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String[][] brandVersionArray = (String[][]) Array.newInstance(String.class, new int[]{list.size(), 3});
        for (int i = 0; i < list.size(); i++) {
            brandVersionArray[i][0] = ((UserAgentMetadata.BrandVersion) list.get(i)).getBrand();
            brandVersionArray[i][1] = ((UserAgentMetadata.BrandVersion) list.get(i)).getMajorVersion();
            brandVersionArray[i][2] = ((UserAgentMetadata.BrandVersion) list.get(i)).getFullVersion();
        }
        return brandVersionArray;
    }

    static UserAgentMetadata getUserAgentMetadataFromMap(Map map) {
        UserAgentMetadata.Builder builder = new UserAgentMetadata.Builder();
        Object brandVersionValue = map.get("BRAND_VERSION_LIST");
        if (brandVersionValue != null) {
            String[][] overrideBrandVersionList = (String[][]) brandVersionValue;
            ArrayList arrayList = new ArrayList();
            for (String[] brandVersionInfo : overrideBrandVersionList) {
                arrayList.add(new UserAgentMetadata.BrandVersion.Builder().setBrand(brandVersionInfo[0]).setMajorVersion(brandVersionInfo[1]).setFullVersion(brandVersionInfo[2]).build());
            }
            builder.setBrandVersionList(arrayList);
        }
        String fullVersion = (String) map.get("FULL_VERSION");
        if (fullVersion != null) {
            builder.setFullVersion(fullVersion);
        }
        String platform = (String) map.get("PLATFORM");
        if (platform != null) {
            builder.setPlatform(platform);
        }
        String platformVersion = (String) map.get("PLATFORM_VERSION");
        if (platformVersion != null) {
            builder.setPlatformVersion(platformVersion);
        }
        String architecture = (String) map.get("ARCHITECTURE");
        if (architecture != null) {
            builder.setArchitecture(architecture);
        }
        String model = (String) map.get("MODEL");
        if (model != null) {
            builder.setModel(model);
        }
        Boolean isMobile = (Boolean) map.get("MOBILE");
        if (isMobile != null) {
            builder.setMobile(isMobile.booleanValue());
        }
        Integer bitness = (Integer) map.get("BITNESS");
        if (bitness != null) {
            builder.setBitness(bitness.intValue());
        }
        Boolean isWow64 = (Boolean) map.get("WOW64");
        if (isWow64 != null) {
            builder.setWow64(isWow64.booleanValue());
        }
        return builder.build();
    }
}
