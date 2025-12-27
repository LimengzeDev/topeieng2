package com.qihoo360.mobilesafe.svcmanager;

import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.MP.PluginBinder;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.helper.LogRelease;
import java.util.HashMap;
import java.util.Map;

class PluginServiceManager {
    private static final boolean a;
    private static final String b;
    private static Map<String, PluginServiceRecord> c = new HashMap();

    private static void e(PluginServiceRecord pluginServiceRecord) {
        if (a) {
            String str = b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[removePluginServiceRecord]: ");
            stringBuilder.append(pluginServiceRecord.a);
            stringBuilder.append(", ");
            stringBuilder.append(pluginServiceRecord.b);
            Log.d(str, stringBuilder.toString());
        }
        synchronized (c) {
            String a = a(pluginServiceRecord.a, pluginServiceRecord.b);
            PluginBinder pluginBinder = pluginServiceRecord.c;
            if (pluginBinder == null) {
                LogRelease.b("ws001", "psm.rpsr: mpb nil");
                return;
            }
            MP.h(pluginBinder);
            c.remove(a);
        }
    }

    static IBinder b(String str, String str2, int i, IBinder iBinder) throws RemoteException {
        PluginServiceRecord pluginServiceRecord;
        synchronized (c) {
            String a = a(str, str2);
            pluginServiceRecord = (PluginServiceRecord) c.get(a);
            if (!(pluginServiceRecord == null || pluginServiceRecord.i())) {
                pluginServiceRecord = null;
            }
            if (pluginServiceRecord == null) {
                pluginServiceRecord = new Postcard(str, str2);
                c.put(a, pluginServiceRecord);
            }
        }
        return pluginServiceRecord.g(i, iBinder);
    }

    static void c(String str, String str2, int i) {
        synchronized (c) {
            PluginServiceRecord pluginServiceRecord = (PluginServiceRecord) c.get(a(str, str2));
            if (pluginServiceRecord != null) {
                int j = pluginServiceRecord.j(i);
                if (a) {
                    String str3 = b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("[onRefProcessDied] remaining ref count: ");
                    stringBuilder.append(j);
                    Log.d(str3, stringBuilder.toString());
                }
                if (j <= 0) {
                    e(pluginServiceRecord);
                }
            }
        }
    }

    static void d(String str, String str2, int i) {
        synchronized (c) {
            PluginServiceRecord pluginServiceRecord = (PluginServiceRecord) c.get(a(str, str2));
            if (pluginServiceRecord != null) {
                int e = pluginServiceRecord.e(i);
                if (a) {
                    String str3 = b;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("[onRefReleased] remaining ref count: ");
                    stringBuilder.append(e);
                    Log.d(str3, stringBuilder.toString());
                }
                if (e <= 0) {
                    e(pluginServiceRecord);
                }
            }
        }
    }

    static {
        boolean z = BuildConfig.a;
        a = z;
        b = z ? "PluginServiceManager" : PluginServiceManager.class.getSimpleName();
    }

    PluginServiceManager() {
    }

    private static String a(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("-");
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}