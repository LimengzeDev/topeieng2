package com.qihoo360.loader2;

import android.text.TextUtils;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class PluginTable {
    static final HashMap<String, PluginInfo> a = new HashMap();

    static final void g(PluginInfo pluginInfo) {
        boolean z;
        HashMap hashMap = a;
        synchronized (hashMap) {
            PluginInfo pluginInfo2 = (PluginInfo) hashMap.get(pluginInfo.getName());
            if (pluginInfo2 == null || !pluginInfo2.canReplaceForPn(pluginInfo)) {
                z = false;
            } else {
                d(pluginInfo);
                z = true;
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("replace plugin table: info=");
            stringBuilder.append(pluginInfo);
            stringBuilder.append(" rc=");
            stringBuilder.append(z);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
    }

    /* JADX WARNING: Missing block: B:11:0x0048, code:
            return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static final void h(PluginInfo pluginInfo) {
        StringBuilder stringBuilder;
        boolean z = LogDebug.a;
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("update plugin table: info=");
            stringBuilder.append(pluginInfo);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        synchronized (a) {
            if (!RePlugin.getConfig().b().isPluginBlocked(pluginInfo)) {
                d(pluginInfo);
            } else if (z) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("update plugin table: plugin is blocked, in=");
                stringBuilder.append(pluginInfo);
                PluginServiceManager.a("ws001", stringBuilder.toString());
            }
        }
    }

    static final void e(PluginInfo pluginInfo) {
        boolean z;
        HashMap hashMap = a;
        synchronized (hashMap) {
            if (((PluginInfo) hashMap.get(pluginInfo.getName())) != null) {
                f(pluginInfo);
                z = true;
            } else {
                z = false;
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("removeInfo plugin table: info=");
            stringBuilder.append(pluginInfo);
            stringBuilder.append(" rc=");
            stringBuilder.append(z);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
    }

    static final List<PluginInfo> a() {
        boolean z = LogDebug.a;
        String str = "ws001";
        if (z) {
            PluginServiceManager.a(str, "build plugins");
        }
        List c = MP.c(false);
        if (z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("build ");
            stringBuilder.append(c.size());
            stringBuilder.append(" plugins");
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        return c;
    }

    static final void c(Map<String, Plugin> map) {
        synchronized (a) {
            for (Plugin plugin : map.values()) {
                d(plugin.a);
            }
        }
    }

    static final int b(String str) {
        PluginInfo pluginInfo;
        HashMap hashMap = a;
        synchronized (hashMap) {
            pluginInfo = (PluginInfo) hashMap.get(str);
        }
        return pluginInfo;
    }

    private static void d(PluginInfo pluginInfo) {
        HashMap hashMap = a;
        hashMap.put(pluginInfo.getPackageName(), pluginInfo);
        if (!TextUtils.isEmpty(pluginInfo.getAlias())) {
            hashMap.put(pluginInfo.getAlias(), pluginInfo);
        }
    }

    private static void f(PluginInfo pluginInfo) {
        HashMap hashMap = a;
        hashMap.remove(pluginInfo.getPackageName());
        hashMap.remove(pluginInfo.getAlias());
    }
}