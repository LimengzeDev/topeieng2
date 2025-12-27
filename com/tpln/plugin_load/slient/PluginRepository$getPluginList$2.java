package com.tpln.plugin_load.slient;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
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
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H@"}, d2 = {"<anonymous>", "Lcom/tpln/network/entity/Result;", "", "Lcom/tpln/plugin_load/bean/PluginBean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginRepository$getPluginList$2", f = "PluginRepository.kt", i = {}, l = {21, 21}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginRepository.kt */
final class PluginRepository$getPluginList$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends List<PluginBean>>>, Object> {
    final /* synthetic */ RequestBody $requestBody;
    int label;
    final /* synthetic */ PluginRepository this$0;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d = IntrinsicsKt.d();
        int i = this.label;
        if (i == 0) {
            ResultKt.b(obj);
            PluginApiService pluginApiService = (PluginApiService) this.this$0.getApi();
            RequestBody requestBody = this.$requestBody;
            this.label = 1;
            obj = pluginApiService.getPluginList(requestBody, this);
            if (obj == d) {
                return d;
            }
        } else if (i == 1) {
            ResultKt.b(obj);
        } else if (i == 2) {
            ResultKt.b(obj);
        } else {
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }
        BaseModel baseModel = (BaseModel) obj;
        this.label = 2;
        obj = BaseModelKt.executeResponse$default(baseModel, null, null, this, 3, null);
        return obj == d ? d : obj;
    }

    PluginRepository$getPluginList$2(PluginRepository pluginRepository, RequestBody requestBody, Continuation<? super PluginRepository$getPluginList$2> continuation) {
        this.this$0 = pluginRepository;
        this.$requestBody = requestBody;
        super(1, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return new PluginRepository$getPluginByPackage$2(this.this$0, this.$requestBody, continuation);
    }

    @Nullable
    public final Object invoke(@Nullable Continuation<? super Result<? extends List<PluginBean>>> continuation) {
        return ((PluginRepository$getPluginList$2) create(continuation)).invokeSuspend(Unit.a);
    }
}