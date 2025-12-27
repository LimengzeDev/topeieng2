package com.qihoo360.replugin.base;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import com.qihoo360.i.IPluginManager;
import java.util.List;

public class AMSUtils {
    public static List<RunningAppProcessInfo> a(Context context) {
        try {
            return ((ActivityManager) context.getSystemService(IPluginManager.KEY_ACTIVITY)).getRunningAppProcesses();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}