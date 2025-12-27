package com.qihoo360.replugin.component.utils;

import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Arrays;
import java.util.zip.GZIPInputStream;

public class ApkCommentReader {
    private static final byte[] a = new byte[]{(byte) 40, (byte) 77, (byte) 83, (byte) 45, (byte) 80, (byte) 76, (byte) 71, (byte) 41};

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0042 A:{SYNTHETIC, Splitter: B:26:0x0042} */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x004d A:{SYNTHETIC, Splitter: B:32:0x004d} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static String a(byte[] bArr) {
        IOException e;
        Throwable th;
        String str = "";
        if (bArr == null) {
            return str;
        }
        AbstractApkParser abstractApkParser = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                byte[] bArr2 = new byte[256];
                while (true) {
                    int read = gZIPInputStream.read(bArr2);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
                String byteArrayOutputStream2 = byteArrayOutputStream.toString("utf-8");
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return byteArrayOutputStream2;
            } catch (IOException e3) {
                e = e3;
                abstractApkParser = byteArrayOutputStream;
                try {
                    e.printStackTrace();
                    if (abstractApkParser != null) {
                    }
                    return str;
                } catch (Throwable th2) {
                    th = th2;
                    if (abstractApkParser != null) {
                        try {
                            abstractApkParser.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractApkParser = byteArrayOutputStream;
                if (abstractApkParser != null) {
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            e.printStackTrace();
            if (abstractApkParser != null) {
                try {
                    abstractApkParser.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return str;
        }
    }

    private static byte[] b(RandomAccessFile randomAccessFile) {
        if (randomAccessFile == null) {
            return null;
        }
        try {
            long length = randomAccessFile.length();
            byte[] bArr = a;
            length -= (long) bArr.length;
            randomAccessFile.seek(length);
            byte[] bArr2 = new byte[bArr.length];
            randomAccessFile.readFully(bArr2);
            if (!Arrays.equals(bArr2, bArr)) {
                return null;
            }
            length -= 2;
            randomAccessFile.seek(length);
            bArr = new byte[2];
            randomAccessFile.readFully(bArr);
            int i = (bArr[0] & 255) | ((bArr[1] << 8) & 65280);
            if (i > 0) {
                randomAccessFile.seek(length - ((long) i));
                byte[] bArr3 = new byte[i];
                randomAccessFile.readFully(bArr3);
                return bArr3;
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0027 A:{SYNTHETIC, Splitter: B:19:0x0027} */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0034 A:{SYNTHETIC, Splitter: B:26:0x0034} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static String c(String str) {
        IOException e;
        Throwable th;
        AbstractApkParser abstractApkParser = null;
        try {
            RandomAccessFile postcard = new Postcard(str, "r");
            try {
                str = a(b(postcard));
                try {
                    postcard.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return str;
            } catch (IOException e3) {
                e = e3;
                abstractApkParser = postcard;
                try {
                    e.printStackTrace();
                    if (abstractApkParser != null) {
                    }
                    return "";
                } catch (Throwable th2) {
                    th = th2;
                    if (abstractApkParser != null) {
                        try {
                            abstractApkParser.close();
                        } catch (IOException e22) {
                            e22.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractApkParser = postcard;
                if (abstractApkParser != null) {
                }
                throw th;
            }
        } catch (IOException e4) {
            e = e4;
            e.printStackTrace();
            if (abstractApkParser != null) {
                try {
                    abstractApkParser.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            return "";
        }
    }
}