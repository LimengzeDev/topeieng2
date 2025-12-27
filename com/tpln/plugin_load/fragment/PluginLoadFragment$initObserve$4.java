package com.tpln.plugin_load.fragment;

import com.qihoo360.replugin.utils.ReflectUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "o", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$initObserve$4 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ PluginLoadFragment this$0;

    public final Object invoke(Object obj) {
        ReflectUtils.g(obj, "o");
        if (!(obj instanceof String) || !Intrinsics.b(obj, this.this$0.packageName)) {
            return;
        }
        this.this$0.showPluginView();
        return;
    }

    PluginLoadFragment$initObserve$4(PluginLoadFragment pluginLoadFragment) {
        this.this$0 = pluginLoadFragment;
        super(1);
    }
}