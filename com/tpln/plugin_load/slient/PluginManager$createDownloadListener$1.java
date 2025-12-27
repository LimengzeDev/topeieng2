package com.tpln.plugin_load.slient;

import android.os.Bundle;
import android.util.Log;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.download.DownloadInfo;
import com.tpln.core.utils.download.OnDownLoadV0Listener;
import com.tpln.core.utils.download.OnDownLoadV0Listener.DefaultImpls;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.view.dialog.BaseLoadingDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Ref.IntRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\r"}, d2 = {"com/tpln/plugin_load/slient/PluginManager$createDownloadListener$1", "Lcom/tpln/core/utils/download/OnDownLoadV0Listener;", "completed", "", "downloadInfo", "Lcom/tpln/core/utils/download/DownloadInfo;", "error", "e", "", "onPause", "progress", "", "start", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginManager.kt */
public final class PluginManager$createDownloadListener$1 implements OnDownLoadV0Listener {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ BaseLoadingDialog $dialog;
    final /* synthetic */ IntRef $downloadProgress;
    final /* synthetic */ String $filePath;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ boolean $isUserInitiated;
    final /* synthetic */ PluginBean $plugin;

    public void progress(int i) {
        String access$getTAG$p = PluginManager.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("progress,当前package=");
        stringBuilder.append(this.$plugin.getPackageName());
        stringBuilder.append(" progress=");
        stringBuilder.append(i);
        Log.d(access$getTAG$p, stringBuilder.toString());
        this.$downloadProgress.element = i;
        PluginManager pluginManager = PluginManager.INSTANCE;
        pluginManager.onDownloadProgress(this.$plugin.getPackageName(), i, this.$dialog, this.$isShowDialog);
        if (i >= 100) {
            String access$getTAG$p2 = PluginManager.TAG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("progress-completed,当前package=");
            stringBuilder2.append(this.$plugin.getPackageName());
            stringBuilder2.append(' ');
            Log.d(access$getTAG$p2, stringBuilder2.toString());
            pluginManager.handleDownloadCompletion(this.$plugin, this.$filePath, this.$dialog, this.$isShowDialog, this.$isUserInitiated, this.$bundle);
        }
    }

    public void completed(@NotNull DownloadInfo downloadInfo) {
        ReflectUtils.g(downloadInfo, "downloadInfo");
        String access$getTAG$p = PluginManager.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("completed,当前package=");
        stringBuilder.append(this.$plugin.getPackageName());
        stringBuilder.append(" taskId=");
        stringBuilder.append(downloadInfo.getTaskId());
        stringBuilder.append(" downloadProgress=");
        stringBuilder.append(this.$downloadProgress.element);
        Log.d(access$getTAG$p, stringBuilder.toString());
        if (this.$downloadProgress.element > 80) {
            PluginManager.INSTANCE.handleDownloadCompletion(this.$plugin, this.$filePath, this.$dialog, this.$isShowDialog, this.$isUserInitiated, this.$bundle);
        }
    }

    public void error(@Nullable Throwable th) {
        Object obj;
        String access$getTAG$p = PluginManager.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onFailed,error,当前package=");
        stringBuilder.append(this.$plugin.getPackageName());
        stringBuilder.append(" 下载的error=");
        if (th != null) {
            th.printStackTrace();
            obj = Unit.a;
        } else {
            obj = null;
        }
        stringBuilder.append(obj);
        Log.e(access$getTAG$p, stringBuilder.toString());
        PluginManager.INSTANCE.onDownloadFailed(this.$plugin.getPackageName(), R.string.dialog_load_error, this.$dialog, this.$isShowDialog);
    }

    public void start(@NotNull DownloadInfo downloadInfo) {
        ReflectUtils.g(downloadInfo, "downloadInfo");
        PluginManager.INSTANCE.addTask(this.$plugin.getPackageName(), downloadInfo.getTaskId());
        String access$getTAG$p = PluginManager.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("start,当前package=");
        stringBuilder.append(this.$plugin.getPackageName());
        stringBuilder.append(" taskId=");
        stringBuilder.append(downloadInfo.getTaskId());
        Log.d(access$getTAG$p, stringBuilder.toString());
    }

    PluginManager$createDownloadListener$1(PluginBean pluginBean, IntRef intRef, BaseLoadingDialog baseLoadingDialog, boolean z, String str, boolean z2, Bundle bundle) {
        this.$plugin = pluginBean;
        this.$downloadProgress = intRef;
        this.$dialog = baseLoadingDialog;
        this.$isShowDialog = z;
        this.$filePath = str;
        this.$isUserInitiated = z2;
        this.$bundle = bundle;
    }

    public void completed() {
        DefaultImpls.completed(this);
    }

    public void onPause() {
        Log.d(PluginManager.TAG, "下载暂停");
    }
}