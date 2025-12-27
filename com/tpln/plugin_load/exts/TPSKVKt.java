package com.tpln.plugin_load.exts;

import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.plugin_load.fragment.PluginLoadFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u0012\u0010\u0004\u001a\u00020\u0005*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001\u001a\u001a\u0010\u0006\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001\u001a\u001a\u0010\t\u001a\u00020\u0007*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u000b"}, d2 = {"getPluginBean", "", "Lcom/tpln/core/storage/TPSKV;", "pluginPackage", "getPluginVersion", "", "setPluginBean", "", "pluginBean", "setPluginVersion", "version", "plugin-load_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: TPSKV.kt */
public final class TPSKVKt {
    @NotNull
    public static final String getPluginBean(@NotNull TPSKV tpskv, @NotNull String str) {
        ReflectUtils.g(tpskv, "<this>");
        ReflectUtils.g(str, PluginLoadFragment.PLUGINPACKAGE);
        TPS tps = TPS.INSTANCE;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bean_");
        stringBuilder.append(str);
        return (String) tps.get(stringBuilder.toString(), "");
    }

    public static final int getPluginVersion(@NotNull TPSKV tpskv, @NotNull String str) {
        ReflectUtils.g(tpskv, "<this>");
        ReflectUtils.g(str, PluginLoadFragment.PLUGINPACKAGE);
        return ((Number) TPS.INSTANCE.get(str, Integer.valueOf(-1))).intValue();
    }

    public static final void setPluginBean(@NotNull TPSKV tpskv, @NotNull String str, @NotNull String str2) {
        ReflectUtils.g(tpskv, "<this>");
        ReflectUtils.g(str, PluginLoadFragment.PLUGINPACKAGE);
        ReflectUtils.g(str2, "pluginBean");
        TPS tps = TPS.INSTANCE;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bean_");
        stringBuilder.append(str);
        tps.set(stringBuilder.toString(), str2);
    }

    public static final void setPluginVersion(@NotNull TPSKV tpskv, @NotNull String str, int i) {
        ReflectUtils.g(tpskv, "<this>");
        ReflectUtils.g(str, PluginLoadFragment.PLUGINPACKAGE);
        TPS.INSTANCE.set(str, Integer.valueOf(i));
    }
}