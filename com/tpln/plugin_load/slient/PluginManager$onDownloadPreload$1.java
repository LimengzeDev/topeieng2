package com.tpln.plugin_load.slient;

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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$onDownloadPreload$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$onDownloadPreload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseLoadingDialog $dialog;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ String $packageName;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            if (!this.$isShowDialog) {
                LDBus.INSTANCE.sendSpecial(PluginConstants.ACTION_JUMP_PLUGIN_DOWNLOAD_INFO, new PluginProviderJumpEvent(null, PluginProviderJumpEventKt.EVENT_PRELOAD, this.$packageName));
            }
            PluginManager pluginManager = PluginManager.INSTANCE;
            pluginManager.updateDialogText(this.$dialog, R.string.dialog_decompressing_resources, new String[0]);
            PluginDownloadListener access$getDownloadListener = pluginManager.getDownloadListener();
            if (access$getDownloadListener != null) {
                access$getDownloadListener.onPreload(this.$packageName);
            }
            return Unit.a;
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginManager$onDownloadPreload$1(boolean z, String str, BaseLoadingDialog baseLoadingDialog, Continuation<? super PluginManager$onDownloadPreload$1> continuation) {
        this.$isShowDialog = z;
        this.$packageName = str;
        this.$dialog = baseLoadingDialog;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginManager$onDownloadPreload$1(this.$isShowDialog, this.$packageName, this.$dialog, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginManager$onDownloadPreload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}