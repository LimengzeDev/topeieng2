package com.qihoo360.replugin;

import android.app.Application;
import android.content.Context;
import com.qihoo360.mobilesafe.core.BuildConfig;

public class RePluginInternal {
    public static final boolean a = BuildConfig.a;
    static Context b;

    public static ClassLoader a() {
        return b().getClassLoader();
    }

    public static Context b() {
        return b;
    }

    static void c(Application application) {
        b = application;
    }
}