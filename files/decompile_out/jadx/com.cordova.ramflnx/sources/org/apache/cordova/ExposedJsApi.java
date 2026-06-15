package org.apache.cordova;

import org.json.JSONException;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public interface ExposedJsApi {
    String exec(int i, String str, String str2, String str3, String str4) throws JSONException, IllegalAccessException;

    String retrieveJsMessages(int i, boolean z) throws IllegalAccessException;

    void setNativeToJsBridgeMode(int i, int i2) throws IllegalAccessException;
}
