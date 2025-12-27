package com.qihoo360.replugin;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import com.qihoo360.replugin.RePlugin.App;

public class RePluginApplication extends Application {
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        RePluginConfig b = b();
        if (b == null) {
            b = new RePluginConfig();
        }
        RePluginCallbacks a = a();
        if (a != null) {
            b.k(a);
        }
        App.a(this, b);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        App.b(configuration);
    }

    public boolean onCreate() {
        super.onCreate();
        App.c();
        return;
    }

    public void onLowMemory() {
        super.onLowMemory();
        App.d();
    }

    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        App.e(i);
    }

    protected RePluginConfig b() {
        return new RePluginConfig();
    }

    protected RePluginCallbacks a() {
        return null;
    }
}