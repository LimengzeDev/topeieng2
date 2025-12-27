package com.tpln.plugin_load.exts;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.exts.FragmentKt$openPluginForResult$5", f = "Fragment.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: Fragment.kt */
final class FragmentKt$openPluginForResult$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayTime;
    final /* synthetic */ Intent $dest;
    final /* synthetic */ ObjectRef<BaseLoadingDialog> $dialog;
    final /* synthetic */ boolean $isShowLoading;
    final /* synthetic */ Fragment $this_openPluginForResult;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            RePlugin.startActivity(this.$this_openPluginForResult.requireContext(), this.$dest);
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
        this.$this_openPluginForResult.requireActivity().runOnUiThread(new v(this.$dialog));
        return Unit.a;
    }

    /* renamed from: invokeSuspend$lambda-0 */
    private static final void m20invokeSuspend$lambda-0(ObjectRef objectRef) {
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    FragmentKt$openPluginForResult$5(Fragment fragment, Intent intent, boolean z, long j, ObjectRef<BaseLoadingDialog> objectRef, Continuation<? super FragmentKt$openPluginForResult$5> continuation) {
        this.$this_openPluginForResult = fragment;
        this.$dest = intent;
        this.$isShowLoading = z;
        this.$delayTime = j;
        this.$dialog = objectRef;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new FragmentKt$openPluginForResult$5(this.$this_openPluginForResult, this.$dest, this.$isShowLoading, this.$delayTime, this.$dialog, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((FragmentKt$openPluginForResult$5) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}