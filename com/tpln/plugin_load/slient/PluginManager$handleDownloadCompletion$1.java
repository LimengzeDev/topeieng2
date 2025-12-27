package com.tpln.plugin_load.slient;

import android.os.Bundle;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.model.PluginInfo;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.view.dialog.BaseLoadingDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$handleDownloadCompletion$1", f = "PluginManager.kt", i = {}, l = {218, 225}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$handleDownloadCompletion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ BaseLoadingDialog $dialog;
    final /* synthetic */ String $filePath;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ boolean $isUserInitiated;
    final /* synthetic */ PluginBean $plugin;
    private /* synthetic */ Object L$0;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String access$getTAG$p;
        StringBuilder stringBuilder;
        Object d = IntrinsicsKt.d();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            PluginManager pluginManager;
            ResultKt.b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (new UniqueKeyTreeMap(this.$filePath).exists()) {
                pluginManager = PluginManager.INSTANCE;
                if (pluginManager.isFileValid(this.$filePath, this.$plugin.getCheckCode())) {
                    this.$plugin.setDownloaded(true);
                    pluginManager.onDownloadPreload(this.$plugin.getPackageName(), this.$dialog, this.$isShowDialog);
                    Deferred b = BuildersKt.b(coroutineScope, null, null, new PluginManager$handleDownloadCompletion$1$install$1(this.$filePath, null), 3, null);
                    this.label = 1;
                    obj = b.await(this);
                    if (obj == d) {
                        return d;
                    }
                }
            }
            access$getTAG$p = PluginManager.TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append("onFailed,fileerror,当前package=");
            stringBuilder.append(this.$plugin.getPackageName());
            Log.e(access$getTAG$p, stringBuilder.toString());
            pluginManager = PluginManager.INSTANCE;
            pluginManager.resumePausedTasks();
            pluginManager.onDownloadFailed(this.$plugin.getPackageName(), R.string.dialog_dowmload_error, this.$dialog, this.$isShowDialog);
            return Unit.a;
        } else if (i == 1) {
            ResultKt.b(obj);
        } else if (i == 2) {
            ResultKt.b(obj);
            access$getTAG$p = PluginManager.TAG;
            stringBuilder = new StringBuilder();
            stringBuilder.append("handleDownloadCompletion,startPluginActivity,当前package=");
            stringBuilder.append(this.$plugin.getPackageName());
            Log.d(access$getTAG$p, stringBuilder.toString());
            PluginManager.INSTANCE.onDownloadCompleted(this.$plugin.getPackageName(), this.$dialog, this.$isShowDialog);
            return Unit.a;
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        PluginInfo pluginInfo = (PluginInfo) obj;
        PluginManager pluginManager2 = PluginManager.INSTANCE;
        pluginManager2.removePlugin(this.$plugin.getPackageName());
        pluginManager2.removeTask(this.$plugin.getPackageName());
        pluginManager2.resumePausedTasks();
        String access$getTAG$p2 = PluginManager.TAG;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("handleDownloadCompletion,当前package=");
        stringBuilder2.append(this.$plugin.getPackageName());
        Log.d(access$getTAG$p2, stringBuilder2.toString());
        if (pluginInfo != null) {
            if (this.$isUserInitiated) {
                if (this.$plugin.getClassPath().length() <= 0) {
                    z = false;
                }
                if (z) {
                    PluginBean pluginBean = this.$plugin;
                    Bundle bundle = this.$bundle;
                    this.label = 2;
                    if (pluginManager2.startPluginActivity(pluginBean, bundle, this) == d) {
                        return d;
                    }
                    access$getTAG$p = PluginManager.TAG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("handleDownloadCompletion,startPluginActivity,当前package=");
                    stringBuilder.append(this.$plugin.getPackageName());
                    Log.d(access$getTAG$p, stringBuilder.toString());
                }
            }
            PluginManager.INSTANCE.onDownloadCompleted(this.$plugin.getPackageName(), this.$dialog, this.$isShowDialog);
            return Unit.a;
        }
        access$getTAG$p = PluginManager.TAG;
        stringBuilder = new StringBuilder();
        stringBuilder.append("onFailed,pluginInfo == null,当前package=");
        stringBuilder.append(this.$plugin.getPackageName());
        Log.e(access$getTAG$p, stringBuilder.toString());
        return Unit.a;
    }

    PluginManager$handleDownloadCompletion$1(String str, PluginBean pluginBean, BaseLoadingDialog baseLoadingDialog, boolean z, boolean z2, Bundle bundle, Continuation<? super PluginManager$handleDownloadCompletion$1> continuation) {
        this.$filePath = str;
        this.$plugin = pluginBean;
        this.$dialog = baseLoadingDialog;
        this.$isShowDialog = z;
        this.$isUserInitiated = z2;
        this.$bundle = bundle;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PluginManager$handleDownloadCompletion$1 pluginManager$handleDownloadCompletion$1 = new PluginManager$handleDownloadCompletion$1(this.$filePath, this.$plugin, this.$dialog, this.$isShowDialog, this.$isUserInitiated, this.$bundle, continuation);
        pluginManager$handleDownloadCompletion$1.L$0 = obj;
        return pluginManager$handleDownloadCompletion$1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginManager$handleDownloadCompletion$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}