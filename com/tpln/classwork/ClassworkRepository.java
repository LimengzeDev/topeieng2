package com.tpln.classwork;

import com.tpln.classwork.entities.StuTaskDetail;
import com.tpln.classwork.entities.StudentTaskResponse;
import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/tpln/classwork/ClassworkRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/classwork/ClassworkApiService;", "()V", "getStudentTask", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/classwork/entities/StudentTaskResponse;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTaskDetail", "Lcom/tpln/classwork/entities/StuTaskDetail;", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ClassworkRepository.kt */
public final class ClassworkRepository extends BaseRepository<ClassworkApiService> {
    @Nullable
    public final Object getStudentTask(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<? extends StudentTaskResponse>> continuation) {
        return null;
    }

    @Nullable
    public final Object getTaskDetail(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<? extends StuTaskDetail>> continuation) {
        return null;
    }
}