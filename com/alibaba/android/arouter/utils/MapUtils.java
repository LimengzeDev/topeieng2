package com.alibaba.android.arouter.utils;

import java.util.Map;

public class MapUtils {
    public static boolean isEmpty(Map<?, ?> map) {
        if (map != null) {
            if (!map.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNotEmpty(Map<?, ?> map) {
        return isEmpty(map) ^ 1;
    }
}