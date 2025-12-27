package com.tpln.classwork;

import com.tpln.classwork.entities.StuTaskDetail;
import com.tpln.classwork.entities.StudentTaskResponse;
import com.tpln.network.entity.BaseModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/tpln/classwork/ClassworkApiService;", "", "getStudentTask", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/classwork/entities/StudentTaskResponse;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStudentTaskDetail", "Lcom/tpln/classwork/entities/StuTaskDetail;", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ClassworkApiService.kt */
public interface ClassworkApiService {
    @POST("/english-book-web/studentTask/list")
    @Nullable
    Object getStudentTask(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<StudentTaskResponse>> continuation);

    @POST("/english-book-web/studentTask/get")
    @Nullable
    Object getStudentTaskDetail(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<StuTaskDetail>> continuation);
}