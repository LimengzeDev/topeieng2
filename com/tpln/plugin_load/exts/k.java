package com.tpln.plugin_load.exts;

import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ ObjectRef a;

    public /* synthetic */ k(ObjectRef objectRef) {
        this.a = objectRef;
    }

    public final void run() {
        ActivityKt.m14openPluginForResult$lambda-11(this.a);
    }
}