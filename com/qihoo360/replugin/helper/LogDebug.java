package com.qihoo360.replugin.helper;

import android.os.Build.VERSION;
import android.os.Debug;
import android.os.Debug.MemoryInfo;
import android.util.Log;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.model.PluginInfo;
import com.xs.utils.LocalLog;

public class LogDebug {
    public static final boolean a = RePluginInternal.a;

    public static int f(String str, String str2) {
        if (!RePluginInternal.a) {
            return -1;
        }
        MemoryInfo memoryInfo = new MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("desc=, memory_v_0_0_1, process=, ");
        stringBuilder.append(IPC.getCurrentProcessName());
        stringBuilder.append(", totalPss=, ");
        stringBuilder.append(memoryInfo.getTotalPss());
        stringBuilder.append(", dalvikPss=, ");
        stringBuilder.append(memoryInfo.dalvikPss);
        stringBuilder.append(", nativeSize=, ");
        stringBuilder.append(memoryInfo.nativePss);
        stringBuilder.append(", otherPss=, ");
        stringBuilder.append(memoryInfo.otherPss);
        stringBuilder.append(", ");
        String stringBuilder2 = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("-MEMORY");
        str = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(stringBuilder2);
        stringBuilder.append(str2);
        return LocalLog.i(str, stringBuilder.toString());
    }

    public static int g(PluginInfo pluginInfo, int i) {
        long length = pluginInfo.getApkFile().length();
        long length2 = pluginInfo.getDexFile().length();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("act=, loadLocked, flag=, Start, pn=, ");
        stringBuilder.append(pluginInfo.getName());
        stringBuilder.append(", type=, ");
        stringBuilder.append(i);
        stringBuilder.append(", apk=, ");
        stringBuilder.append(length);
        stringBuilder.append(", odex=, ");
        stringBuilder.append(length2);
        stringBuilder.append(", sys_api=, ");
        stringBuilder.append(VERSION.SDK_INT);
        return f("RePlugin", stringBuilder.toString());
    }

    public static String a(String str, String str2) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return Log.d(stringBuilder.toString(), str2);
    }

    public static int b(String str, String str2, Throwable th) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return Log.d(stringBuilder.toString(), str2, th);
    }

    public static String c(String str, String str2) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return Log.e(stringBuilder.toString(), str2);
    }

    public static int d(String str, String str2, Throwable th) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return Log.e(stringBuilder.toString(), str2, th);
    }

    public static int e(String str, String str2) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return LocalLog.i(stringBuilder.toString(), str2);
    }

    public static int h(String str, String str2) {
        if (!RePluginInternal.a) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RePlugin.");
        stringBuilder.append(str);
        return Log.w(stringBuilder.toString(), str2);
    }
}