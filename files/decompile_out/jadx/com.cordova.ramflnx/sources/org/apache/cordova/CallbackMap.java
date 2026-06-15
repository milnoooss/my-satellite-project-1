package org.apache.cordova;

import android.util.Pair;
import android.util.SparseArray;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes2.dex */
public class CallbackMap {
    private int currentCallbackId = 0;
    private SparseArray callbacks = new SparseArray();

    public synchronized int registerCallback(CordovaPlugin receiver, int requestCode) {
        int mappedId;
        mappedId = this.currentCallbackId;
        this.currentCallbackId = mappedId + 1;
        this.callbacks.put(mappedId, new Pair(receiver, Integer.valueOf(requestCode)));
        return mappedId;
    }

    public synchronized Pair getAndRemoveCallback(int mappedId) {
        Pair<CordovaPlugin, Integer> callback;
        callback = (Pair) this.callbacks.get(mappedId);
        this.callbacks.remove(mappedId);
        return callback;
    }
}
