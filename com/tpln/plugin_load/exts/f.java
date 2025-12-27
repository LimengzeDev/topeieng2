package com.tpln.plugin_load.exts;

import android.app.Activity;
import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ ObjectRef a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ f(ObjectRef objectRef, Activity activity) {
        this.a = objectRef;
        this.b = activity;
    }

    public final void run() {
        ActivityKt.m17openPluginForResult$lambda-8(this.a, this.b);
    }
}