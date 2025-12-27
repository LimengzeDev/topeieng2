package com.qihoo360.replugin.ext.parser.utils;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.replugin.ext.parser.parser.StringPoolEntry;
import com.qihoo360.replugin.ext.parser.struct.ResourceValue;
import com.qihoo360.replugin.ext.parser.struct.StringPool;
import com.qihoo360.replugin.ext.parser.struct.StringPoolHeader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public class ParseUtils {
    public static Charset a = Class.forName("UTF-8");

    public static StringPool f(ByteBuffer byteBuffer, StringPoolHeader stringPoolHeader) {
        long position = (long) byteBuffer.position();
        int e = (int) stringPoolHeader.e();
        long[] jArr = new long[e];
        if (stringPoolHeader.e() > 0) {
            for (int i = 0; ((long) i) < stringPoolHeader.e(); i++) {
                jArr[i] = Buffers.d(byteBuffer);
            }
        }
        int i2 = ((stringPoolHeader.d() & 1) > 0 ? 1 : ((stringPoolHeader.d() & 1) == 0 ? 0 : -1));
        boolean z = (stringPoolHeader.d() & 256) != 0;
        long f = (stringPoolHeader.f() + position) - ((long) stringPoolHeader.c());
        byteBuffer.position((int) f);
        StringPoolEntry[] stringPoolEntryArr = new StringPoolEntry[e];
        for (i2 = 0; i2 < e; i2++) {
            stringPoolEntryArr[i2] = new StringPoolEntry(i2, jArr[i2] + f);
        }
        String str = null;
        f = -1;
        StringPool cancelableCountDownLatch = new CancelableCountDownLatch((int) stringPoolHeader.e());
        for (int i3 = 0; i3 < e; i3++) {
            StringPoolEntry stringPoolEntry = stringPoolEntryArr[i3];
            if (stringPoolEntry.b() == f) {
                cancelableCountDownLatch.b(stringPoolEntry.a(), str);
            } else {
                byteBuffer.position((int) stringPoolEntry.b());
                f = stringPoolEntry.b();
                str = e(byteBuffer, z);
                cancelableCountDownLatch.b(stringPoolEntry.a(), str);
            }
        }
        stringPoolHeader.g();
        byteBuffer.position((int) (position + ((long) stringPoolHeader.a())));
        return cancelableCountDownLatch;
    }

    public static String e(ByteBuffer byteBuffer, boolean z) {
        if (z) {
            b(byteBuffer);
            String str = new String(Buffers.a(byteBuffer, b(byteBuffer)), a);
            Buffers.c(byteBuffer);
            return str;
        }
        String b = Buffers.b(byteBuffer, Buffers.c(byteBuffer));
        Buffers.e(byteBuffer);
        return b;
    }

    public static ResourceValue d(ByteBuffer byteBuffer, StringPool stringPool) {
        Buffers.e(byteBuffer);
        Buffers.c(byteBuffer);
        return ResourceValue.a(byteBuffer.getInt(), Buffers.c(byteBuffer));
    }

    public static void a(int i, int i2) {
        if (i != i2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Expect chunk type:");
            stringBuilder.append(Integer.toHexString(i));
            stringBuilder.append(", but got:");
            stringBuilder.append(Integer.toHexString(i2));
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    private static int b(ByteBuffer byteBuffer) {
        int c = Buffers.c(byteBuffer);
        return (c & 128) != 0 ? (((c & 127) << 7) | 0) + Buffers.c(byteBuffer) : c;
    }

    private static short c(ByteBuffer byteBuffer) {
        short e = Buffers.e(byteBuffer);
        return (32768 & e) != 0 ? (((e & 32767) << 15) | 0) + Buffers.e(byteBuffer) : e;
    }
}