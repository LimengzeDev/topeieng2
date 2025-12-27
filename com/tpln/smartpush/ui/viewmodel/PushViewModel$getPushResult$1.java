package com.tpln.smartpush.ui.viewmodel;

import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.Success;
import com.tpln.smartpush.ui.bean.PushResultBean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
@DebugMetadata(c = "com.tpln.smartpush.ui.viewmodel.PushViewModel$getPushResult$1", f = "PushViewModel.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PushViewModel.kt */
final class PushViewModel$getPushResult$1 extends SuspendLambda implements Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PushViewModel this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$Success;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PushViewModel.kt */
    /* renamed from: com.tpln.smartpush.ui.viewmodel.PushViewModel$getPushResult$1$1 */
    static final class AnonymousClass1 extends Lambda implements Function1<Success<PushResultBean>, Unit> {
        final /* synthetic */ PushViewModel this$0;

        AnonymousClass1(PushViewModel pushViewModel) {
        }

        public final void invoke(@NotNull Success<PushResultBean> success) {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$Error;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PushViewModel.kt */
    /* renamed from: com.tpln.smartpush.ui.viewmodel.PushViewModel$getPushResult$1$2 */
    static final class AnonymousClass2 extends Lambda implements Function1<Error<PushResultBean>, Unit> {
        final /* synthetic */ PushViewModel this$0;

        AnonymousClass2(PushViewModel pushViewModel) {
        }

        public final void invoke(@NotNull Error<PushResultBean> error) {
        }
    }

    PushViewModel$getPushResult$1(PushViewModel pushViewModel, Continuation<? super PushViewModel$getPushResult$1> continuation) {
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull RequestBody requestBody, @Nullable Continuation<? super Unit> continuation) {
        return null;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        return null;
    }
}