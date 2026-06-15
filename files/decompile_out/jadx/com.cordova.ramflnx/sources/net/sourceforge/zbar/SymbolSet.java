package net.sourceforge.zbar;

import java.util.AbstractCollection;
import java.util.Iterator;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class SymbolSet extends AbstractCollection {
    private long peer;

    static {
        System.loadLibrary("zbarjni");
        init();
    }

    SymbolSet(long j) {
        this.peer = j;
    }

    private native void destroy(long j);

    private native long firstSymbol(long j);

    private static native void init();

    public synchronized void destroy() {
        if (this.peer != 0) {
            destroy(this.peer);
            this.peer = 0L;
        }
    }

    protected void finalize() {
        destroy();
    }

    public Iterator iterator() {
        long firstSymbol = firstSymbol(this.peer);
        return firstSymbol == 0 ? new SymbolIterator(null) : new SymbolIterator(new Symbol(firstSymbol));
    }

    public native int size();
}
