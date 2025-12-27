package com.tpln.plugin_load.exts;

import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class u implements Runnable {
    public final /* synthetic */ ObjectRef a;

    public /* synthetic */ u(ObjectRef objectRef) {
        this.a = objectRef;
    }

    public final void run() {
        ActivityKt$openPlugin$5.m6invokeSuspend$lambda-0(this.a);
    }
}