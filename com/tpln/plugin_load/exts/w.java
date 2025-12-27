package com.tpln.plugin_load.exts;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.tpln.plugin_load.bean.PluginBean;

/* compiled from: lambda */
public final /* synthetic */ class w implements Runnable {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ Intent b;
    public final /* synthetic */ PluginBean c;

    public /* synthetic */ w(Fragment fragment, Intent intent, PluginBean pluginBean) {
        this.a = fragment;
        this.b = intent;
        this.c = pluginBean;
    }

    public final void run() {
        FragmentKt.m24openPlugin$lambda-4(this.a, this.b, this.c);
    }
}