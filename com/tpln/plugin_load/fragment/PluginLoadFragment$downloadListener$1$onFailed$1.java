package com.tpln.plugin_load.fragment;

import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.slient.PluginManager;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$downloadListener$1$onFailed$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ PluginLoadFragment this$0;

    /* JADX WARNING: Removed duplicated region for block: B:9:? A:{SYNTHETIC, RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final Object invoke() {
        Unit unit;
        WeakReference access$getPluginBean$p = this.this$0.pluginBean;
        if (access$getPluginBean$p != null) {
            PluginBean pluginBean = (PluginBean) access$getPluginBean$p.get();
            if (pluginBean != null) {
                PluginManager.onPluginClick$default(PluginManager.INSTANCE, pluginBean, null, false, 6, null);
                unit = Unit.a;
                if (unit == null) {
                    return;
                }
                this.this$0.initData();
                return;
            }
        }
        unit = null;
        if (unit == null) {
        }
    }

    PluginLoadFragment$downloadListener$1$onFailed$1(PluginLoadFragment pluginLoadFragment) {
        this.this$0 = pluginLoadFragment;
        super(0);
    }
}