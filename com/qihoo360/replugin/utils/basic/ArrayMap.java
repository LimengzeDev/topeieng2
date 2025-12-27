package com.qihoo360.replugin.utils.basic;

import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class ArrayMap<K, V> extends SimpleArrayMap<K, V> implements Map<K, V> {
    MapCollections<K, V> h;

    private MapCollections<K, V> l() {
        if (this.h == null) {
            this.h = new MapCollections<K, V>() {
                protected void a() {
                    ArrayMap.this.clear();
                }

                protected boolean b(int i, int i2) {
                    return ArrayMap.this.b[(i << 1) + i2];
                }

                protected Map<K, V> c() {
                    return ArrayMap.this;
                }

                protected int d() {
                    return ArrayMap.this.c;
                }

                protected int e(Object obj) {
                    return ArrayMap.this.e(obj);
                }

                protected int f(Object obj) {
                    return ArrayMap.this.g(obj);
                }

                protected void g(K k, V v) {
                    ArrayMap.this.put(k, v);
                }

                protected void h(int i) {
                    ArrayMap.this.i(i);
                }

                protected V i(int i, V v) {
                    return ArrayMap.this.j(i, v);
                }
            };
        }
        return this.h;
    }

    public void putAll(Map<? extends K, ? extends V> map) {
        b(this.c + map.size());
        for (Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public Set<Entry<K, V>> entrySet() {
        return l().l();
    }

    public Set<K> keySet() {
        return l().m();
    }

    public Collection<V> values() {
        return l().n();
    }
}