package com.xs.utils;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.ext.parser.ApkParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Utils {
    private static final String TAG = "MD5Utils";

    public static String getMD5ByInputStream(InputStream inputStream) {
        if (inputStream == null) {
            LocalLog.e(TAG, "zip InputStream is null");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int i;
            MessageDigest instance = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                i = 0;
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            byte[] digest = instance.digest();
            while (i < digest.length) {
                stringBuffer.append(Integer.toString((digest[i] & 255) + 256, 16).substring(1));
                i++;
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
        return stringBuffer.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x006f A:{SYNTHETIC, Splitter: B:36:0x006f} */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007a A:{SYNTHETIC, Splitter: B:42:0x007a} */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006f A:{SYNTHETIC, Splitter: B:36:0x006f} */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x006f A:{SYNTHETIC, Splitter: B:36:0x006f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static String getFileMD5(File file) {
        Exception e;
        Throwable th;
        String str = "";
        AbstractApkParser abstractApkParser = null;
        try {
            MessageDigest instance = MessageDigest.getInstance("MD5");
            if (file == null || !file.exists()) {
                return str;
            }
            RandomAccessFile file2 = new File(file, "r");
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = file2.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    instance.update(bArr, 0, read);
                }
                String num = new BigInteger(1, instance.digest()).toString(16);
                while (num.length() < 32) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("0");
                    stringBuilder.append(num);
                    num = stringBuilder.toString();
                }
                try {
                    file2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return num;
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
                abstractApkParser = file2;
                try {
                    e.printStackTrace();
                    if (abstractApkParser != null) {
                        try {
                            abstractApkParser.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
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
            } catch (IOException e5) {
                e = e5;
                abstractApkParser = file2;
                e.printStackTrace();
                if (abstractApkParser != null) {
                }
                return str;
            } catch (Throwable th3) {
                th = th3;
                abstractApkParser = file2;
                if (abstractApkParser != null) {
                }
                throw th;
            }
        } catch (NoSuchAlgorithmException e6) {
            e = e6;
            e.printStackTrace();
            if (abstractApkParser != null) {
            }
            return str;
        } catch (IOException e7) {
            e = e7;
            e.printStackTrace();
            if (abstractApkParser != null) {
            }
            return str;
        }
    }

    private static String getMd5ByFile(File file) throws FileNotFoundException {
        FileInputStream apkParser = new ApkParser(file);
        try {
            MappedByteBuffer map = apkParser.getChannel().map(MapMode.READ_ONLY, 0, file.length());
            MessageDigest instance = MessageDigest.getInstance("MD5");
            instance.update(map);
            String num = new BigInteger(1, instance.digest()).toString(16);
            try {
                apkParser.close();
                return num;
            } catch (IOException e) {
                e.printStackTrace();
                return num;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                apkParser.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            return null;
        } catch (Throwable th) {
            try {
                apkParser.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            throw th;
        }
    }

    public static String getStrMD5(String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Log.e(TAG, "get task_id's md5");
        try {
            String str3 = str2;
            for (byte b : MessageDigest.getInstance("MD5").digest(str.getBytes())) {
                StringBuilder stringBuilder;
                String toHexString = Integer.toHexString(b & 255);
                if (toHexString.length() == 1) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("0");
                    stringBuilder.append(toHexString);
                    toHexString = stringBuilder.toString();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(toHexString);
                str3 = stringBuilder.toString();
            }
            return str3;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return str2;
        }
    }

    private static String bytes2hex(byte[] bArr) {
        StringBuffer cancelableCountDownLatch = new CancelableCountDownLatch(bArr.length * 2);
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 16) {
                cancelableCountDownLatch.append('0');
            }
            cancelableCountDownLatch.append(Integer.toHexString(i));
        }
        return cancelableCountDownLatch.toString();
    }

    public static String sha1(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-1");
            instance.update(str.getBytes(), 0, str.length());
            return bytes2hex(instance.digest());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}