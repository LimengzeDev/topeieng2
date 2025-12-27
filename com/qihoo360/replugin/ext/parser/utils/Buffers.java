package com.qihoo360.replugin.ext.parser.utils;

import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.nio.ByteBuffer;

public class Buffers {
    public static String b(ByteBuffer byteBuffer, int i) {
        StringBuilder cancelableCountDownLatch = new CancelableCountDownLatch(i);
        for (int i2 = 0; i2 < i; i2++) {
            cancelableCountDownLatch.append(byteBuffer.getChar());
        }
        return cancelableCountDownLatch.toString();
    }

    public static byte[] a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static short c(ByteBuffer byteBuffer) {
        return (short) (byteBuffer.get() & 255);
    }

    public static long d(ByteBuffer byteBuffer) {
        return ((long) byteBuffer.getInt()) & 4294967295L;
    }

    public static int e(ByteBuffer byteBuffer) {
        return byteBuffer.getShort() & 65535;
    }

    public static void f(ByteBuffer byteBuffer, int i) {
        byteBuffer.position(byteBuffer.position() + i);
    }
}