package com.qihoo360.replugin.helper;

import android.util.Log;
import com.xs.utils.LocalLog;

public class LogRelease {
    public static String a(String str, String str2) {
        return Log.d(str, str2);
    }

    public static int b(String str, String str2) {
        return Log.e(str, str2);
    }

    public static int c(String str, String str2, Throwable th) {
        return Log.e(str, str2, th);
    }

    public static int d(String str, String str2) {
        return LocalLog.i(str, str2);
    }

    public static int e(String str, String str2) {
        return Log.w(str, str2);
    }

    public static int f(String str, String str2, Throwable th) {
        return Log.w(str, str2, th);
    }
}