package com.qihoo360.loader.utils;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.CloseableUtils;
import java.io.Closeable;

public final class SysUtils {
    /* JADX WARNING: Removed duplicated region for block: B:11:0x001f A:{Catch:{ all -> 0x002a }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static String a() {
        Closeable uniqueKeyTreeMap;
        Throwable th;
        try {
            uniqueKeyTreeMap = new UniqueKeyTreeMap("/proc/self/cmdline");
            try {
                byte[] bArr = new byte[256];
                int i = 0;
                while (true) {
                    int read = uniqueKeyTreeMap.read();
                    if (read > 0 && i < 256) {
                        int i2 = i + 1;
                        bArr[i] = (byte) read;
                        i = i2;
                    } else if (i > 0) {
                        String str = new String(bArr, 0, i, "UTF-8");
                        CloseableUtils.b(uniqueKeyTreeMap);
                        return str;
                    }
                }
                if (i > 0) {
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    LogRelease.c("Plugin.SysUtils", th.getMessage(), th);
                    CloseableUtils.b(uniqueKeyTreeMap);
                    return null;
                } catch (Throwable th3) {
                    CloseableUtils.b(uniqueKeyTreeMap);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            uniqueKeyTreeMap = null;
            LogRelease.c("Plugin.SysUtils", th.getMessage(), th);
            CloseableUtils.b(uniqueKeyTreeMap);
            return null;
        }
        CloseableUtils.b(uniqueKeyTreeMap);
        return null;
    }
}