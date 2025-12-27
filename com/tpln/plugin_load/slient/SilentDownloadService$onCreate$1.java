package com.tpln.plugin_load.slient;

import com.tpln.core.utils.net.NetChangeListener;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/tpln/plugin_load/slient/SilentDownloadService$onCreate$1", "Lcom/tpln/core/utils/net/NetChangeListener;", "connected", "", "disconnected", "mobileToWifi", "wifiToMobile", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SilentDownloadService.kt */
public final class SilentDownloadService$onCreate$1 implements NetChangeListener {
    final /* synthetic */ SilentDownloadService this$0;

    public void mobileToWifi() {
        if (this.this$0.isNetChange) {
            this.this$0.isNetChange = false;
            this.this$0.loadPluginList();
        }
    }

    public void wifiToMobile() {
        if (this.this$0.isNetChange) {
            this.this$0.isNetChange = false;
            this.this$0.loadPluginList();
        }
    }

    public void disconnected() {
        this.this$0.isNetChange = true;
        PluginManager.INSTANCE.clearDownloadedPlugin();
    }

    SilentDownloadService$onCreate$1(SilentDownloadService silentDownloadService) {
        this.this$0 = silentDownloadService;
    }

    public void connected() {
    }
}