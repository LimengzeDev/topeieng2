package com.qihoo360.replugin.utils.basic;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.FileUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SecurityUtil {
    public static byte[] a(File file) {
        Throwable th;
        byte[] bArr = null;
        Closeable q;
        try {
            q = FileUtils.q(file);
            try {
                bArr = b(q);
                CloseableUtils.b(q);
                return bArr;
            } catch (Exception unused) {
                CloseableUtils.b(q);
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                CloseableUtils.b(q);
                throw th;
            }
        } catch (Exception unused2) {
            q = null;
            CloseableUtils.b(q);
            return bArr;
        } catch (Throwable th3) {
            th = th3;
            q = null;
            CloseableUtils.b(q);
            throw th;
        }
    }

    public static final byte[] b(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        MessageDigest instance = MessageDigest.getInstance("MD5");
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return instance.digest();
            }
            if (read > 0) {
                instance.update(bArr, 0, read);
            }
        }
    }

    public static String d(String str) {
        byte[] c = c(str);
        return c == null ? null : ByteConvertor.a(c);
    }

    public static byte[] c(String str) {
        return a(new UniqueKeyTreeMap(str));
    }
}