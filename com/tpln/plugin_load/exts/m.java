package com.tpln.plugin_load.exts;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* compiled from: lambda */
public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ Intent b;

    public /* synthetic */ m(Fragment fragment, Intent intent) {
        this.a = fragment;
        this.b = intent;
    }

    public final void run() {
        FragmentKt.m25openPluginForResult$lambda-10(this.a, this.b);
    }
}