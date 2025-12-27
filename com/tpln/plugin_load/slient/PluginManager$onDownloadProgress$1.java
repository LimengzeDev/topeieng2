package com.tpln.plugin_load.slient;

import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.tpln.core.utils.LDBus;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginProviderJumpEvent;
import com.tpln.plugin_load.bean.PluginProviderJumpEventKt;
import com.tpln.plugin_load.utils.PluginConstants;
import com.tpln.plugin_load.utils.PluginDownloadListener;
import com.tpln.view.dialog.BaseLoadingDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$onDownloadProgress$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$onDownloadProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseLoadingDialog $dialog;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ String $packageName;
    final /* synthetic */ int $progress;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            if (!this.$isShowDialog) {
                LDBus.INSTANCE.sendSpecial(PluginConstants.ACTION_JUMP_PLUGIN_DOWNLOAD_INFO, new PluginProviderJumpEvent(Boxing.b(this.$progress), PluginProviderJumpEventKt.EVENT_PROCESS, this.$packageName));
            }
            String access$getTAG$p = PluginManager.TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("onDownloadProgress,当前package=");
            stringBuilder.append(this.$packageName);
            stringBuilder.append(" progress=");
            stringBuilder.append(this.$progress);
            Log.d(access$getTAG$p, stringBuilder.toString());
            PluginManager pluginManager = PluginManager.INSTANCE;
            BaseLoadingDialog baseLoadingDialog = this.$dialog;
            int i = R.string.dialog_load_resources;
            String[] strArr = new String[1];
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.$progress);
            stringBuilder2.append('%');
            strArr[0] = stringBuilder2.toString();
            pluginManager.updateDialogText(baseLoadingDialog, i, strArr);
            PluginDownloadListener access$getDownloadListener = pluginManager.getDownloadListener();
            if (access$getDownloadListener != null) {
                access$getDownloadListener.onProgress(this.$packageName, this.$progress);
            }
            return Unit.a;
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginManager$onDownloadProgress$1(boolean z, int i, String str, BaseLoadingDialog baseLoadingDialog, Continuation<? super PluginManager$onDownloadProgress$1> continuation) {
        this.$isShowDialog = z;
        this.$progress = i;
        this.$packageName = str;
        this.$dialog = baseLoadingDialog;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginManager$onDownloadProgress$1(this.$isShowDialog, this.$progress, this.$packageName, this.$dialog, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginManager$onDownloadProgress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}