package com.qihoo360.replugin.base;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.qihoo360.loader.utils.SysUtils;
import com.qihoo360.loader2.PluginProcessMain;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.LogDebug;

public class IPC {
    private static String a;
    private static int b;
    private static String c;
    private static String d;
    private static boolean e;
    private static boolean f;

    public static void init(Context context) {
        a = SysUtils.a();
        b = Process.myPid();
        c = context.getApplicationInfo().packageName;
        if (HostConfigHelper.b) {
            String str = HostConfigHelper.c;
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith(":")) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(c);
                    stringBuilder.append(str);
                    d = stringBuilder.toString();
                } else {
                    d = str;
                }
            }
        } else {
            d = c;
        }
        f = a.equals(c);
        e = a.equals(d);
    }

    public static int getPidByProcessName(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (TextUtils.equals(str, getCurrentProcessName())) {
            return getCurrentProcessId();
        }
        try {
            return PluginProcessMain.t().getPidByProcessName(str);
        } catch (RemoteException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public static boolean sendLocalBroadcast2Plugin(Context context, String str, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2Plugin: target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PluginProcessMain.t().sendIntent2Plugin(str, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean sendLocalBroadcast2PluginSync(Context context, String str, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2PluginSync: target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PluginProcessMain.t().sendIntent2PluginSync(str, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean sendLocalBroadcast2Process(Context context, String str, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2Process: target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PluginProcessMain.t().sendIntent2Process(str, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean sendLocalBroadcast2ProcessSync(Context context, String str, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2ProcessSync: target=");
            stringBuilder.append(str);
            stringBuilder.append(" intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            PluginProcessMain.t().sendIntent2ProcessSync(str, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String getProcessNameByPid(int i) {
        if (i < 0) {
            return null;
        }
        if (i == getCurrentProcessId()) {
            return getCurrentProcessName();
        }
        try {
            return PluginProcessMain.t().getProcessNameByPid(i);
        } catch (RemoteException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean sendLocalBroadcast2All(Context context, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2All: intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        try {
            PluginProcessMain.t().sendIntent2Process(null, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean sendLocalBroadcast2AllSync(Context context, Intent intent) {
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("sendLocalBroadcast2AllSync: intent=");
            stringBuilder.append(intent);
            PluginServiceManager.a("IPC", stringBuilder.toString());
        }
        try {
            PluginProcessMain.t().sendIntent2ProcessSync(null, intent);
            return true;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static int getCurrentProcessId() {
        return b;
    }

    public static String getCurrentProcessName() {
        return a;
    }

    public static String getPackageName() {
        return c;
    }

    public static String getPersistentProcessName() {
        return d;
    }

    public static String getPluginHostProcessName() {
        return d;
    }

    public static boolean isPersistentEnable() {
        return HostConfigHelper.b;
    }

    public static boolean isPersistentProcess() {
        return e;
    }

    public static boolean isPluginHostProcess() {
        return TextUtils.equals(getCurrentProcessName(), getPluginHostProcessName());
    }

    public static boolean isUIProcess() {
        return f;
    }
}