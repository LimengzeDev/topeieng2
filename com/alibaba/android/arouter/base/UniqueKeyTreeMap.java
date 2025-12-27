package com.alibaba.android.arouter.base;

import java.util.TreeMap;

public class UniqueKeyTreeMap<K, V> extends TreeMap<K, V> {
    private String tipText;

    public V put(K k, V v) {
        if (!containsKey(k)) {
            return super.put(k, v);
        }
        throw new UniqueKeyTreeMap(String.format(this.tipText, new Object[]{k}));
    }

    public UniqueKeyTreeMap(String str) {
        this.tipText = str;
    }
}