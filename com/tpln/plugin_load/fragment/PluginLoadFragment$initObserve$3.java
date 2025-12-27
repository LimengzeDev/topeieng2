package com.tpln.plugin_load.fragment;

import com.tpln.plugin_load.bean.PluginEventBean;
import com.tpln.plugin_load.utils.PluginConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$initObserve$3 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ PluginLoadFragment this$0;

    public final Object invoke(Object obj) {
        if (obj instanceof PluginEventBean) {
            PluginEventBean pluginEventBean = (PluginEventBean) obj;
            if (pluginEventBean.getPlugin() != null && Intrinsics.b(this.this$0.packageName, pluginEventBean.getPlugin()) && Intrinsics.b(pluginEventBean.getEventName(), PluginConstants.INSTALL_PLUGIN_SUCCEED)) {
                this.this$0.showPluginView();
            }
        }
        return;
    }

    PluginLoadFragment$initObserve$3(PluginLoadFragment pluginLoadFragment) {
        this.this$0 = pluginLoadFragment;
        super(1);
    }
}