package com.qihoo360.replugin.utils;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;

public class Validate {
    public static void a(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new UniqueKeyTreeMap(String.format(str, objArr));
        }
    }
}