package com.tpln.classwork;

import com.tpln.classwork.entities.StudentTaskResponse;
import com.tpln.network.entity.Result.Success;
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
@DebugMetadata(c = "com.tpln.classwork.ClassworkViewModel$getStudentTask$1", f = "ClassworkViewModel.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: ClassworkViewModel.kt */
final class ClassworkViewModel$getStudentTask$1 extends SuspendLambda implements Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<StudentTaskResponse, Unit> $callback;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ClassworkViewModel this$0;

    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/tpln/network/entity/Result$Success;", "Lcom/tpln/classwork/entities/StudentTaskResponse;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ClassworkViewModel.kt */
    /* renamed from: com.tpln.classwork.ClassworkViewModel$getStudentTask$1$1 */
    static final class AnonymousClass1 extends Lambda implements Function1<Success<StudentTaskResponse>, Unit> {
        final /* synthetic */ Function1<StudentTaskResponse, Unit> $callback;

        AnonymousClass1(Function1<? super StudentTaskResponse, Unit> function1) {
        }

        public final void invoke(@NotNull Success<StudentTaskResponse> success) {
        }
    }

    ClassworkViewModel$getStudentTask$1(ClassworkViewModel classworkViewModel, Function1<? super StudentTaskResponse, Unit> function1, Continuation<? super ClassworkViewModel$getStudentTask$1> continuation) {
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