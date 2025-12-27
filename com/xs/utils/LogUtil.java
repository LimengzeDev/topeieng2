package com.xs.utils;

import android.util.Log;
import com.qihoo360.replugin.component.ComponentList;

public class LogUtil {
    private static String TAG = "LogUtil";
    private static boolean isOutputLog = true;

    public static void d(String str) {
        if (isOutputLog) {
            Log.d(TAG, str);
        }
    }

    public static void d(String str, String str2) {
        if (isOutputLog) {
            Log.d(str, str2);
        }
    }

    public static void e(String str) {
        if (isOutputLog) {
            Log.e(TAG, str);
        }
    }

    public static void e(String str, String str2) {
        if (isOutputLog) {
            Log.e(str, str2);
        }
    }

    public static void f(String str) {
        if (isOutputLog) {
            Log.d(TAG, str);
        }
    }

    public static int f(String str, String str2) {
        if (!isOutputLog) {
            return;
        }
        Log.d(str, str2);
        return;
    }

    public static void i(String str) {
        if (isOutputLog) {
            LocalLog.i(TAG, str);
        }
    }

    public static void i(String str, String str2) {
        if (isOutputLog) {
            LocalLog.i(str, str2);
        }
    }

    public static ComponentList s(String str) {
        if (!isOutputLog) {
            return;
        }
        LocalLog.i(TAG, str);
        return;
    }

    public static void s(String str, String str2) {
        if (isOutputLog) {
            LocalLog.i(str, str2);
        }
    }

    public static void w(String str) {
        if (isOutputLog) {
            Log.w(TAG, str);
        }
    }

    public static void w(String str, String str2) {
        if (isOutputLog) {
            Log.w(str, str2);
        }
    }

    public static void setOutputLog(boolean z) {
        isOutputLog = z;
    }
}