package com.tpln.plugin_load.exts;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.utils.BugReportUtilsKt;
import com.tpln.plugin_load.PluginLoadException;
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
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.exts.FragmentKt$openPlugin$5", f = "Fragment.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: Fragment.kt */
final class FragmentKt$openPlugin$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayTime;
    final /* synthetic */ Intent $dest;
    final /* synthetic */ ObjectRef<BaseLoadingDialog> $dialog;
    final /* synthetic */ boolean $isShowLoading;
    final /* synthetic */ PluginBean $pluginBean;
    final /* synthetic */ Fragment $this_openPlugin;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            if (!(RePlugin.startActivity(this.$this_openPlugin.requireContext(), this.$dest) || StringsKt.P(this.$pluginBean.getClassPath(), "example", false, 2, null))) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("插件打开失败！包名---");
                stringBuilder.append(this.$pluginBean.getPackageName());
                stringBuilder.append("类名---");
                stringBuilder.append(this.$pluginBean.getClassPath());
                BugReportUtilsKt.reportException$default("CLI002", stringBuilder.toString(), null, new PluginLoadException(null, 1, null), 4, null);
            }
            if (this.$isShowLoading) {
                long j = this.$delayTime;
                this.label = 1;
                if (DelayKt.a(j, this) == d) {
                    return d;
                }
            }
            return Unit.a;
        } else if (i == 1) {
            ResultKt.b(obj);
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        this.$this_openPlugin.requireActivity().runOnUiThread(new u(this.$dialog));
        return Unit.a;
    }

    /* renamed from: invokeSuspend$lambda-0 */
    private static final void m19invokeSuspend$lambda-0(ObjectRef objectRef) {
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    FragmentKt$openPlugin$5(Fragment fragment, Intent intent, PluginBean pluginBean, boolean z, long j, ObjectRef<BaseLoadingDialog> objectRef, Continuation<? super FragmentKt$openPlugin$5> continuation) {
        this.$this_openPlugin = fragment;
        this.$dest = intent;
        this.$pluginBean = pluginBean;
        this.$isShowLoading = z;
        this.$delayTime = j;
        this.$dialog = objectRef;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FragmentKt$openPlugin$5(this.$this_openPlugin, this.$dest, this.$pluginBean, this.$isShowLoading, this.$delayTime, this.$dialog, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FragmentKt$openPlugin$5) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}