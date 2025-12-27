package com.xs.utils;

import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Calendar;
import java.util.TimeZone;

public class LocalLog {
    public static final int ERROR = 3;
    public static final int FAIL = 4;
    public static final int INFO = 2;
    public static final int SUCCESS = 5;
    public static final int WARN = 6;
    private static boolean androidLogOn = true;
    private static String defalutTag = "LocalLog";
    private static String fileName = "LocalLog";
    private static String fileType = "txt";
    private static boolean localLogOn = false;
    private static String logPath = "/sdcard/LocalLog";

    /* JADX WARNING: Removed duplicated region for block: B:30:? A:{SYNTHETIC, RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0068 A:{SYNTHETIC, Splitter: B:19:0x0068} */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0073 A:{SYNTHETIC, Splitter: B:24:0x0073} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void printToFile(int i, String str, byte[] bArr) {
        Exception e;
        Throwable th;
        String str2 = logPath;
        byte[] bytes = getProcessMsg(i, str, true).getBytes();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("%s/");
        stringBuilder.append(fileName);
        stringBuilder.append(".%s");
        Object[] objArr = new Object[]{str2, fileType};
        AbstractApkParser abstractApkParser = null;
        try {
            File uniqueKeyTreeMap = new UniqueKeyTreeMap(String.format(stringBuilder.toString(), objArr));
            if (!uniqueKeyTreeMap.getParentFile().exists()) {
                uniqueKeyTreeMap.getParentFile().mkdirs();
                uniqueKeyTreeMap.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(uniqueKeyTreeMap, true);
            try {
                fileOutputStream.write(bytes);
                fileOutputStream.write(bArr);
                try {
                    fileOutputStream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Exception e3) {
                e2 = e3;
                abstractApkParser = fileOutputStream;
                try {
                    e2.printStackTrace();
                    if (abstractApkParser == null) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (abstractApkParser != null) {
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractApkParser = fileOutputStream;
                if (abstractApkParser != null) {
                    try {
                        abstractApkParser.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e2 = e5;
            e2.printStackTrace();
            if (abstractApkParser == null) {
                abstractApkParser.close();
            }
        }
    }

    private static String getProcessMsg(int i, String str, boolean z) {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT+08:00"));
        Object obj = instance.get(1);
        int i2 = instance.get(2) + 1;
        Object obj2 = instance.get(5);
        Object obj3 = instance.get(11);
        Object obj4 = instance.get(12);
        Object obj5 = instance.get(13);
        Object obj6 = instance.get(14);
        String format = String.format("%d-%02d-%02d %02d:%02d:%02d.%d", new Object[]{Integer.valueOf(obj), Integer.valueOf(i2), Integer.valueOf(obj2), Integer.valueOf(obj3), Integer.valueOf(obj4), Integer.valueOf(obj5), Integer.valueOf(obj6)});
        if (z) {
            return String.format("\r\n%s\t(%d)\ttag:%s\tdata:", new Object[]{format, Integer.valueOf(i), str});
        }
        return String.format("%s  (%d)  tag: %s  data: ", new Object[]{format, Integer.valueOf(i), str});
    }

    public static void d(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            Log.d(str, str2);
        }
        if (localLogOn) {
            printToFile(2, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
    }

    public static void e(String str) {
        byte[] bytes = str.getBytes();
        if (androidLogOn) {
            Log.e(defalutTag, str);
        }
        if (localLogOn) {
            printToFile(3, defalutTag, bytes);
        }
        uploadSDKProcessMsg(6, defalutTag, str);
    }

    public static void e(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            Log.e(str, str2);
        }
        if (localLogOn) {
            printToFile(3, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
    }

    public static void f(String str) {
        byte[] bytes = str.getBytes();
        if (androidLogOn) {
            Log.d(defalutTag, str);
        }
        if (localLogOn) {
            printToFile(4, defalutTag, bytes);
        }
        uploadSDKProcessMsg(6, defalutTag, str);
    }

    public static int f(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            Log.d(str, str2);
        }
        if (localLogOn) {
            printToFile(4, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
        return;
    }

    public static void i(String str) {
        byte[] bytes = str.getBytes();
        if (androidLogOn) {
            i(defalutTag, str);
        }
        if (localLogOn) {
            printToFile(2, defalutTag, bytes);
        }
        uploadSDKProcessMsg(6, defalutTag, str);
    }

    public static void i(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            i(str, str2);
        }
        if (localLogOn) {
            printToFile(2, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
    }

    public static ComponentList s(String str) {
        byte[] bytes = str.getBytes();
        if (androidLogOn) {
            i(defalutTag, str);
        }
        if (localLogOn) {
            printToFile(5, defalutTag, bytes);
        }
        uploadSDKProcessMsg(6, defalutTag, str);
        return;
    }

    public static void s(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            i(str, str2);
        }
        if (localLogOn) {
            printToFile(5, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
    }

    public static void w(String str) {
        byte[] bytes = str.getBytes();
        if (androidLogOn) {
            Log.w(defalutTag, str);
        }
        if (localLogOn) {
            printToFile(6, defalutTag, bytes);
        }
        uploadSDKProcessMsg(6, defalutTag, str);
    }

    public static void w(String str, String str2) {
        byte[] bytes = str2.getBytes();
        if (androidLogOn) {
            Log.w(str, str2);
        }
        if (localLogOn) {
            printToFile(6, str, bytes);
        }
        uploadSDKProcessMsg(6, str, str2);
    }

    private static void uploadSDKProcessMsg(int i, String str, String str2) {
        UploadLoggerLightUtils instance = UploadLoggerLightUtils.getInstance();
        if (instance != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getProcessMsg(i, str, false));
            stringBuilder.append(str2);
            instance.sendSDKProcessMsg(stringBuilder.toString());
        }
    }

    public static void switchLog(boolean z, boolean z2) {
        androidLogOn = z;
        localLogOn = z2;
    }

    public static void setDefalutTag(String str) {
        defalutTag = str;
    }

    public static void setFileName(String str) {
        fileName = str;
    }

    public static void setFileType(String str) {
        fileType = str;
    }

    public static void setLogPath(String str) {
        logPath = str;
    }
}