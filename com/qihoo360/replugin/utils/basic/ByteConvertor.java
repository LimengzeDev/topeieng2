package com.qihoo360.replugin.utils.basic;

import com.alibaba.android.arouter.thread.CancelableCountDownLatch;

public class ByteConvertor {
    public static String a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        String str = "0123456789abcdef";
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(bArr.length * 2);
        for (byte b : bArr) {
            cancelableCountDownLatch.append(str.charAt((b >> 4) & 15));
            cancelableCountDownLatch.append(str.charAt(b & 15));
        }
        return cancelableCountDownLatch.toString();
    }
}