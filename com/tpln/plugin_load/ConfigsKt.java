package com.tpln.plugin_load;

import com.tpln.core.base.constants.ConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"downloadPluginDir", "", "getDownloadPluginDir", "()Ljava/lang/String;", "plugin-load_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: Configs.kt */
public final class ConfigsKt {
    @NotNull
    private static final String downloadPluginDir;

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ConstantsKt.getEnvPath());
        stringBuilder.append("/download/plugin/");
        downloadPluginDir = stringBuilder.toString();
    }

    @NotNull
    public static final String getDownloadPluginDir() {
        return downloadPluginDir;
    }
}