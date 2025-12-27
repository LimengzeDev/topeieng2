package com.tpln.plugin_load.fragment;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.tpln.plugin_load.slient.PluginManager;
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
@DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment$initData$1$1", f = "PluginLoadFragment.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$initData$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $filePath;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            PluginManager pluginManager = PluginManager.INSTANCE;
            String str = this.$filePath;
            this.label = 1;
            if (pluginManager.loadPluginInSDCard("com.tpln.plugin.en_audiovisual", str, this) == d) {
                return d;
            }
        } else if (i == 1) {
            ResultKt.b(obj);
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.a;
    }

    PluginLoadFragment$initData$1$1(String str, Continuation<? super PluginLoadFragment$initData$1$1> continuation) {
        this.$filePath = str;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginLoadFragment$initData$1$1(this.$filePath, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginLoadFragment$initData$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}