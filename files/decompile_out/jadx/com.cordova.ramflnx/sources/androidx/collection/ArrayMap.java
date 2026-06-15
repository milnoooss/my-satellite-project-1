package androidx.collection;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
public class ArrayMap extends SimpleArrayMap implements Map {
    MapCollections mCollections;

    public ArrayMap() {
    }

    public ArrayMap(int capacity) {
        super(capacity);
    }

    public ArrayMap(SimpleArrayMap map) {
        super(map);
    }

    class 1 extends MapCollections {
        1() {
        }

        protected int colGetSize() {
            return ArrayMap.this.mSize;
        }

        protected Object colGetEntry(int index, int offset) {
            return ArrayMap.this.mArray[(index << 1) + offset];
        }

        protected int colIndexOfKey(Object key) {
            return ArrayMap.this.indexOfKey(key);
        }

        protected int colIndexOfValue(Object value) {
            return ArrayMap.this.indexOfValue(value);
        }

        protected Map colGetMap() {
            return ArrayMap.this;
        }

        protected void colPut(Object obj, Object obj2) {
            ArrayMap.this.put(obj, obj2);
        }

        protected Object colSetValue(int index, Object obj) {
            return ArrayMap.this.setValueAt(index, obj);
        }

        protected void colRemoveAt(int index) {
            ArrayMap.this.removeAt(index);
        }

        protected void colClear() {
            ArrayMap.this.clear();
        }
    }

    private MapCollections getCollection() {
        if (this.mCollections == null) {
            this.mCollections = new 1();
        }
        return this.mCollections;
    }

    public boolean containsAll(Collection collection) {
        return MapCollections.containsAllHelper(this, collection);
    }

    public void putAll(Map map) {
        ensureCapacity(this.mSize + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean removeAll(Collection collection) {
        return MapCollections.removeAllHelper(this, collection);
    }

    public boolean retainAll(Collection collection) {
        return MapCollections.retainAllHelper(this, collection);
    }

    public Set entrySet() {
        return getCollection().getEntrySet();
    }

    public Set keySet() {
        return getCollection().getKeySet();
    }

    public Collection values() {
        return getCollection().getValues();
    }
}
