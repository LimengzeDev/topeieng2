package com.tpln.plugin_load.slient;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.model.PluginInfo;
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

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H@"}, d2 = {"<anonymous>", "Lcom/qihoo360/replugin/model/PluginInfo;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$handleDownloadCompletion$1$install$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$handleDownloadCompletion$1$install$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PluginInfo>, Object> {
    final /* synthetic */ String $filePath;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            return RePlugin.install(this.$filePath);
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginManager$handleDownloadCompletion$1$install$1(String str, Continuation<? super PluginManager$handleDownloadCompletion$1$install$1> continuation) {
        this.$filePath = str;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginManager$handleDownloadCompletion$1$install$1(this.$filePath, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super PluginInfo> continuation) {
        return ((PluginManager$handleDownloadCompletion$1$install$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}