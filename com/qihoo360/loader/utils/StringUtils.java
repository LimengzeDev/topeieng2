package com.qihoo360.loader.utils;

import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.List;

public class StringUtils {
    private static final char[] a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static final String a(byte[] bArr) {
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(bArr.length * 2);
        for (byte b : bArr) {
            char[] cArr = a;
            cancelableCountDownLatch.append(cArr[(b & 240) >> 4]);
            cancelableCountDownLatch.append(cArr[b & 15]);
        }
        return cancelableCountDownLatch.toString();
    }

    public static String b(List<?> list) {
        return list.toString().replace(", ", ", \n");
    }
}