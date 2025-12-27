package com.tpln.plugin_load.exts;

import android.app.Activity;
import android.content.Intent;

/* compiled from: lambda */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ g(Intent intent, Activity activity) {
        this.a = intent;
        this.b = activity;
    }

    public final void run() {
        ActivityKt.m13openPluginForResult$lambda-10(this.a, this.b);
    }
}