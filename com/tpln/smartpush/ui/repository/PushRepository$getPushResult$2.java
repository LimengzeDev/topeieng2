package com.tpln.smartpush.ui.repository;

import com.tpln.network.entity.Result;
import com.tpln.smartpush.ui.bean.PushResultBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H@"}, d2 = {"<anonymous>", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.smartpush.ui.repository.PushRepository$getPushResult$2", f = "PushRepository.kt", i = {}, l = {18, 18, 18, 18}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PushRepository.kt */
final class PushRepository$getPushResult$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends PushResultBean>>, Object> {
    final /* synthetic */ RequestBody $requestBody;
    int label;
    final /* synthetic */ PushRepository this$0;

    PushRepository$getPushResult$2(PushRepository pushRepository, RequestBody requestBody, Continuation<? super PushRepository$getPushResult$2> continuation) {
    }

    @NotNull
    public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
        return null;
    }

    @Nullable
    public final Object invoke(@Nullable Continuation<? super Result<PushResultBean>> continuation) {
        return null;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        return null;
    }
}