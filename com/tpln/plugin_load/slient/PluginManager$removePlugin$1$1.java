package com.tpln.plugin_load.slient;

import com.tpln.plugin_load.bean.PluginBean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "plugin", "Lcom/tpln/plugin_load/bean/PluginBean;", "kotlin.jvm.PlatformType", "invoke", "(Lcom/tpln/plugin_load/bean/PluginBean;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginManager.kt */
final class PluginManager$removePlugin$1$1 extends Lambda implements Function1<PluginBean, Boolean> {
    final /* synthetic */ String $packageName;

    @NotNull
    public final Boolean invoke(PluginBean pluginBean) {
        return Boolean.valueOf(Intrinsics.b(pluginBean.getPackageName(), this.$packageName));
    }

    PluginManager$removePlugin$1$1(String str) {
        this.$packageName = str;
        super(1);
    }
}