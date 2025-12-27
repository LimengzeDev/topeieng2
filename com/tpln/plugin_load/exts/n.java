package com.tpln.plugin_load.exts;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class n implements Runnable {
    public final /* synthetic */ ObjectRef a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ n(ObjectRef objectRef, Fragment fragment) {
        this.a = objectRef;
        this.b = fragment;
    }

    public final void run() {
        FragmentKt.m21openPlugin$lambda-0(this.a, this.b);
    }
}