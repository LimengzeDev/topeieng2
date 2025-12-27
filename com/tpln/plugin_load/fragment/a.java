package com.tpln.plugin_load.fragment;

import android.widget.LinearLayout;

/* compiled from: lambda */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ PluginLoadFragment b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i) {
        this.a = linearLayout;
        this.b = pluginLoadFragment;
        this.c = i;
    }

    public final void run() {
        PluginLoadFragment.m2showDownloadProgress$lambda-6$lambda-5(this.a, this.b, this.c);
    }
}