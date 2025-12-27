package com.tpln.plugin_load.fragment;

import android.widget.LinearLayout;

/* compiled from: lambda */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ PluginLoadFragment b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i) {
        this.a = linearLayout;
        this.b = pluginLoadFragment;
        this.c = i;
    }

    public final void run() {
        PluginLoadFragment.m4showLoading$lambda-9$lambda-7(this.a, this.b, this.c);
    }
}