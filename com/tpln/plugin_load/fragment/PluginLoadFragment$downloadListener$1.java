package com.tpln.plugin_load.fragment;

import com.tpln.plugin_load.R;
import com.tpln.plugin_load.utils.PluginDownloadListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u001a\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/tpln/plugin_load/fragment/PluginLoadFragment$downloadListener$1", "Lcom/tpln/plugin_load/utils/PluginDownloadListener;", "onCompleted", "", "pluginPackage", "", "onFailed", "onPreload", "onProgress", "progress", "", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
public final class PluginLoadFragment$downloadListener$1 implements PluginDownloadListener {
    final /* synthetic */ PluginLoadFragment this$0;

    public void onCompleted(@Nullable String str) {
        if (Intrinsics.b(str, this.this$0.packageName)) {
            this.this$0.showPluginView();
        }
    }

    public void onFailed(@Nullable String str) {
        if (Intrinsics.b(str, this.this$0.packageName)) {
            PluginLoadFragment pluginLoadFragment = this.this$0;
            pluginLoadFragment.showError(R.string.load_error, new PluginLoadFragment$downloadListener$1$onFailed$1(pluginLoadFragment));
        }
    }

    public void onPreload(@Nullable String str) {
        if (Intrinsics.b(str, this.this$0.packageName)) {
            PluginLoadFragment.showLoading$default(this.this$0, R.string.dialog_decompressing_resources, 0, 2, null);
        }
    }

    public void onProgress(@Nullable String str, int i) {
        if (Intrinsics.b(str, this.this$0.packageName)) {
            this.this$0.showDownloadProgress(i);
        }
    }

    PluginLoadFragment$downloadListener$1(PluginLoadFragment pluginLoadFragment) {
        this.this$0 = pluginLoadFragment;
    }
}