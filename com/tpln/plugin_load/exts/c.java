package com.tpln.plugin_load.exts;

import android.app.Activity;
import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ ObjectRef a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ c(ObjectRef objectRef, Activity activity) {
        this.a = objectRef;
        this.b = activity;
    }

    public final void run() {
        ActivityKt.m15openPluginForResult$lambda-6(this.a, this.b);
    }
}