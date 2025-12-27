package com.tpln.plugin_load.exts;

import android.app.Activity;
import android.content.Intent;
import com.tpln.plugin_load.bean.PluginBean;

/* compiled from: lambda */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ PluginBean c;

    public /* synthetic */ b(Intent intent, Activity activity, PluginBean pluginBean) {
        this.a = intent;
        this.b = activity;
        this.c = pluginBean;
    }

    public final void run() {
        ActivityKt.m11openPlugin$lambda-4(this.a, this.b, this.c);
    }
}