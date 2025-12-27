package com.tpln.plugin_load.fragment;

import androidx.lifecycle.Observer;
import com.tpln.network.entity.Result;

/* compiled from: lambda */
public final /* synthetic */ class f implements Observer {
    public final /* synthetic */ PluginLoadFragment a;

    public /* synthetic */ f(PluginLoadFragment pluginLoadFragment) {
        this.a = pluginLoadFragment;
    }

    public final void onChanged(Object obj) {
        PluginLoadFragment.m1initObserve$lambda-3(this.a, (Result) obj);
    }
}