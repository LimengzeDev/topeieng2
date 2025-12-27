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
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginViewModel$getPluginByPackage$1", f = "PluginViewModel.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginViewModel.kt */
final class PluginViewModel$getPluginByPackage$1 extends SuspendLambda implements Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PluginViewModel this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$Error;", "Lcom/tpln/plugin_load/bean/PluginBean;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginViewModel.kt */
    /* renamed from: com.tpln.plugin_load.slient.PluginViewModel$getPluginByPackage$1$2 */
    static final class AnonymousClass2 extends Lambda implements Function1<Error<PluginBean>, Unit> {
        final /* synthetic */ PluginViewModel this$0;

        public final void invoke(@NotNull Error<PluginBean> error) {
            ReflectUtils.g(error, "it");
            this.this$0.setLiveData(PluginViewModel.GET_PLUGIN_INFO, error);
        }

        AnonymousClass2(PluginViewModel pluginViewModel) {
            this.this$0 = pluginViewModel;
            super(1);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$NoData;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginViewModel.kt */
    /* renamed from: com.tpln.plugin_load.slient.PluginViewModel$getPluginByPackage$1$3 */
    static final class AnonymousClass3 extends Lambda implements Function1<NoData, Unit> {
        final /* synthetic */ PluginViewModel this$0;

        public final void invoke(@NotNull NoData noData) {
            ReflectUtils.g(noData, "it");
            this.this$0.setLiveData(PluginViewModel.GET_PLUGIN_INFO, noData);
        }

        AnonymousClass3(PluginViewModel pluginViewModel) {
            this.this$0 = pluginViewModel;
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
            obj = access$getRepository$p.getPluginByPackage(requestBody, this);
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
        final PluginViewModel pluginViewModel2 = this.this$0;
        AnonymousClass1 anonymousClass1 = new Function1<Success<PluginBean>, Unit>() {
            public final void invoke(@NotNull Success<PluginBean> success) {
                ReflectUtils.g(success, "it");
                r5.setLiveData(PluginViewModel.GET_PLUGIN_INFO, success);
            }
        };
        final PluginViewModel pluginViewModel3 = this.this$0;
        AnonymousClass2 anonymousClass12 = /* anonymous class already generated */;
        final PluginViewModel pluginViewModel4 = this.this$0;
        AnonymousClass3 anonymousClass13 = /* anonymous class already generated */;
        if (obj instanceof NoData) {
            NoData noData = (NoData) obj;
            noData.setDrawable(null);
            noData.setText(null);
            anonymousClass13.invoke(obj);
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

    PluginViewModel$getPluginByPackage$1(PluginViewModel pluginViewModel, Continuation<? super PluginViewModel$getPluginByPackage$1> continuation) {
        this.this$0 = pluginViewModel;
        super(3, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull RequestBody requestBody, @Nullable Continuation<? super Unit> continuation) {
        PluginViewModel$getPluginByPackage$1 pluginViewModel$getPluginByPackage$1 = new PluginViewModel$getPluginByPackage$1(this.this$0, continuation);
        pluginViewModel$getPluginByPackage$1.L$0 = requestBody;
        return pluginViewModel$getPluginByPackage$1.invokeSuspend(Unit.a);
    }
}