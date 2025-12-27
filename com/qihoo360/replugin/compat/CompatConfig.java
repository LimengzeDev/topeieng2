package com.qihoo360.replugin.compat;

import com.qihoo360.loader2.PluginManager;

public final class CompatConfig {
    public static final boolean a;
    public static final boolean b;

    static {
        String str = "androidx.localbroadcastmanager.content.LocalBroadcastManager";
        a = PluginManager.a(str);
        b = PluginManager.a(str);
    }

    private static int a(String str) {
        try {
            Class.forName(str);
            return 1;
        } catch (ClassNotFoundException unused) {
            return 0;
        }
    }
}