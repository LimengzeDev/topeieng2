package com.tpln.plugin_load;

import com.tpln.core.utils.CustomBizException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tpln/plugin_load/PluginLoadException;", "Lcom/tpln/core/utils/CustomBizException;", "message", "", "(Ljava/lang/String;)V", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadException.kt */
public final class PluginLoadException extends CustomBizException {
    public PluginLoadException(@Nullable String str) {
        super(str);
    }

    public /* synthetic */ PluginLoadException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = null;
        }
        super(str);
    }

    public PluginLoadException() {
        this(null, 1, null);
    }
}