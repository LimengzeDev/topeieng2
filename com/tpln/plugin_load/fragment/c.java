package com.tpln.plugin_load.fragment;

import android.widget.LinearLayout;
import kotlin.jvm.functions.Function0;

/* compiled from: lambda */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ LinearLayout a;
    public final /* synthetic */ PluginLoadFragment b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ c(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i, Function0 function0) {
        this.a = linearLayout;
        this.b = pluginLoadFragment;
        this.c = i;
        this.d = function0;
    }

    public final void run() {
        PluginLoadFragment.m3showError$lambda-13$lambda-12(this.a, this.b, this.c, this.d);
    }
}