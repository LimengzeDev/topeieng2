package com.tpln.plugin_load.slient;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.NoData;
import com.tpln.network.entity.Result.NoNet;
import com.tpln.network.entity.Result.Success;
import com.tpln.plugin_load.bean.PluginBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "requestBody", "Lokhttp3/RequestBody;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginViewModel$getPluginList$1", f = "PluginViewModel.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginViewModel.kt */
final class PluginViewModel$getPluginList$1 extends SuspendLambda implements Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<List<PluginBean>, Unit> $back;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PluginViewModel this$0;

    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$Error;", "", "Lcom/tpln/plugin_load/bean/PluginBean;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginViewModel.kt */
    /* renamed from: com.tpln.plugin_load.slient.PluginViewModel$getPluginList$1$2 */
    static final class AnonymousClass2 extends Lambda implements Function1<Error<List<PluginBean>>, Unit> {
        final /* synthetic */ Function1<List<PluginBean>, Unit> $back;

        public final void invoke(@NotNull Error<List<PluginBean>> error) {
            ReflectUtils.g(error, "it");
            this.$back.invoke(null);
        }

        AnonymousClass2(Function1<? super List<PluginBean>, Unit> function1) {
            this.$back = function1;
            super(1);
        }
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        BaseViewModel baseViewModel;
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            RequestBody requestBody = (RequestBody) this.L$0;
            PluginViewModel pluginViewModel = this.this$0;
            PluginRepository access$getRepository$p = pluginViewModel.repository;
            this.L$0 = pluginViewModel;
            this.label = 1;
            obj = access$getRepository$p.getPluginList(requestBody, this);
            if (obj == d) {
                return d;
            }
            baseViewModel = pluginViewModel;
        } else if (i == 1) {
            baseViewModel = (BaseViewModel) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        obj = (Result) obj;
        final Function1 function1 = this.$back;
        AnonymousClass1 anonymousClass1 = new Function1<Success<List<PluginBean>>, Unit>() {
            public final void invoke(@NotNull Success<List<PluginBean>> success) {
                ReflectUtils.g(success, "it");
                r4.invoke(success.getData());
            }
        };
        final Function1 function12 = this.$back;
        AnonymousClass2 anonymousClass12 = /* anonymous class already generated */;
        if (obj instanceof NoData) {
            NoData noData = (NoData) obj;
            noData.setDrawable(null);
            noData.setText(null);
        }
        boolean z = obj instanceof Success;
        if (z) {
            ((Success) obj).setDismissLoading(true);
        }
        baseViewModel.setLiveData("state_livedata_key", obj);
        if (z) {
            Success success = (Success) obj;
            Object data = success.getData();
            success.setDismissLoading(true);
            anonymousClass1.invoke(obj);
        } else if (obj instanceof Error) {
            anonymousClass12.invoke(obj);
        } else if (obj instanceof NoNet) {
            anonymousClass12.invoke((Object) new Error(null, null, null, -1001, 7, null));
        }
        return Unit.a;
    }

    PluginViewModel$getPluginList$1(PluginViewModel pluginViewModel, Function1<? super List<PluginBean>, Unit> function1, Continuation<? super PluginViewModel$getPluginList$1> continuation) {
        this.this$0 = pluginViewModel;
        this.$back = function1;
        super(3, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull RequestBody requestBody, @Nullable Continuation<? super Unit> continuation) {
        PluginViewModel$getPluginList$1 pluginViewModel$getPluginList$1 = new PluginViewModel$getPluginList$1(this.this$0, this.$back, continuation);
        pluginViewModel$getPluginList$1.L$0 = requestBody;
        return pluginViewModel$getPluginList$1.invokeSuspend(Unit.a);
    }
}