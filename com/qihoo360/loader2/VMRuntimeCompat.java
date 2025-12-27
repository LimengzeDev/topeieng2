package com.qihoo360.loader2;

import android.os.Build.VERSION;
import com.qihoo360.mobilesafe.core.BuildConfig;
import java.lang.reflect.Method;

public class VMRuntimeCompat {
    private static final byte[] a = new byte[0];
    private static volatile Boolean b;

    private static boolean c() {
        try {
            if (VERSION.SDK_INT < 21) {
                return false;
            }
            Class cls = Class.forName("dalvik.system.VMRuntime");
            if (cls == null) {
                return false;
            }
            Method declaredMethod = cls.getDeclaredMethod("getRuntime", new Class[0]);
            if (declaredMethod == null) {
                return false;
            }
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            if (invoke == null) {
                return false;
            }
            Method declaredMethod2 = cls.getDeclaredMethod("is64Bit", new Class[0]);
            if (declaredMethod2 == null) {
                return false;
            }
            Object invoke2 = declaredMethod2.invoke(invoke, new Object[0]);
            if (invoke2 instanceof Boolean) {
                return ((Boolean) invoke2).booleanValue();
            }
            return false;
        } catch (Throwable th) {
            if (BuildConfig.a) {
                th.printStackTrace();
            }
        }
    }

    public static boolean b() {
        if (b != null) {
            return b.booleanValue();
        }
        synchronized (a) {
            boolean booleanValue;
            if (b != null) {
                booleanValue = b.booleanValue();
                return booleanValue;
            }
            b = Boolean.valueOf(c());
            booleanValue = b.booleanValue();
            return booleanValue;
        }
    }

    public static String a() {
        return b() ? "arm64" : "arm";
    }
}