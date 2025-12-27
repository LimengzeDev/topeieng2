package com.tpln.plugin_load.exts;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Ref.ObjectRef;

/* compiled from: lambda */
public final /* synthetic */ class t implements Runnable {
    public final /* synthetic */ ObjectRef a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ t(ObjectRef objectRef, Fragment fragment) {
        this.a = objectRef;
        this.b = fragment;
    }

    public final void run() {
        FragmentKt.m26openPluginForResult$lambda-6(this.a, this.b);
    }
}