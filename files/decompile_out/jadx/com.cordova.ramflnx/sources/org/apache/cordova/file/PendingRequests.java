package org.apache.cordova.file;

import android.util.SparseArray;
import org.apache.cordova.CallbackContext;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes6.dex */
class PendingRequests {
    private int currentReqId = 0;
    private SparseArray requests = new SparseArray();

    static /* bridge */ /* synthetic */ int -$$Nest$fgetcurrentReqId(PendingRequests pendingRequests) {
        return pendingRequests.currentReqId;
    }

    static /* bridge */ /* synthetic */ void -$$Nest$fputcurrentReqId(PendingRequests pendingRequests, int i) {
        pendingRequests.currentReqId = i;
    }

    PendingRequests() {
    }

    public synchronized int createRequest(String rawArgs, int action, CallbackContext callbackContext) {
        Request req;
        req = new Request(this, rawArgs, action, callbackContext, null);
        this.requests.put(Request.-$$Nest$fgetrequestCode(req), req);
        return Request.-$$Nest$fgetrequestCode(req);
    }

    public synchronized Request getAndRemove(int requestCode) {
        Request result;
        result = (Request) this.requests.get(requestCode);
        this.requests.remove(requestCode);
        return result;
    }

    public class Request {
        private int action;
        private CallbackContext callbackContext;
        private String rawArgs;
        private int requestCode;

        static /* bridge */ /* synthetic */ int -$$Nest$fgetrequestCode(Request request) {
            return request.requestCode;
        }

        /* synthetic */ Request(PendingRequests pendingRequests, String str, int i, CallbackContext callbackContext, PendingRequests-IA r5) {
            this(str, i, callbackContext);
        }

        private Request(String rawArgs, int action, CallbackContext callbackContext) {
            this.rawArgs = rawArgs;
            this.action = action;
            this.callbackContext = callbackContext;
            int i = PendingRequests.-$$Nest$fgetcurrentReqId(PendingRequests.this);
            PendingRequests.-$$Nest$fputcurrentReqId(PendingRequests.this, i + 1);
            this.requestCode = i;
        }

        public int getAction() {
            return this.action;
        }

        public String getRawArgs() {
            return this.rawArgs;
        }

        public CallbackContext getCallbackContext() {
            return this.callbackContext;
        }
    }
}
