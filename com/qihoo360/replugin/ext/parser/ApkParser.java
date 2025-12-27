package com.qihoo360.replugin.ext.parser;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class ApkParser extends AbstractApkParser implements Closeable {
    private final ZipFile b;

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0029 A:{SYNTHETIC, Splitter: B:18:0x0029} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static byte[] e(InputStream inputStream) throws IOException {
        Throwable th;
        try {
            byte[] bArr = new byte[8192];
            AbstractApkParser abstractApkParser = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                while (true) {
                    try {
                        int read = inputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        abstractApkParser = byteArrayOutputStream;
                        if (abstractApkParser != null) {
                            abstractApkParser.close();
                        }
                        throw th;
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return bArr;
            } catch (Throwable th3) {
                th = th3;
                if (abstractApkParser != null) {
                }
                throw th;
            }
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    public int a(String str) throws IOException {
        ZipEntry entry = this.b.getEntry(str);
        return entry == null ? 0 : e(this.b.getInputStream(entry));
    }

    public ApkParser(File file) throws IOException {
        this.b = new ApkParser(file);
    }

    public void close() throws IOException {
        super.close();
        this.b.close();
    }

    public ApkParser(String str) throws IOException {
        this(new UniqueKeyTreeMap(str));
    }
}