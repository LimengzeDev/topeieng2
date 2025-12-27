package com.tpln.plugin_load.fragment;

import android.content.Context;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.tpln.plugin_load.fragment.PluginLoadFragment$showPluginView$1$1.AnonymousClass1;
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

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H@"}, d2 = {"<anonymous>", "Landroid/content/Context;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment$showPluginView$1$1$fetContext$1", f = "PluginLoadFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$showPluginView$1$1$fetContext$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Context>, Object> {
    int label;
    final /* synthetic */ PluginLoadFragment this$0;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            return RePlugin.fetchContext(this.this$0.packageName);
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginLoadFragment$showPluginView$1$1$fetContext$1(PluginLoadFragment pluginLoadFragment, Continuation<? super PluginLoadFragment$showPluginView$1$1$fetContext$1> continuation) {
        this.this$0 = pluginLoadFragment;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AnonymousClass1(this.this$0, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Context> continuation) {
        return ((PluginLoadFragment$showPluginView$1$1$fetContext$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}