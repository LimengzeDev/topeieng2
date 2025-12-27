package com.tpln.plugin_load.slient;

import com.qihoo360.loader2.PluginManager;

/* compiled from: lambda */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ String a;

    public /* synthetic */ a(String str) {
        this.a = str;
    }

    public final void run() {
        PluginManager.a(this.a);
    }
}