package com.tpln.smartpush.ui.api;

import com.tpln.network.entity.BaseModel;
import com.tpln.smartpush.ui.bean.PushResultBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\r\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/tpln/smartpush/ui/api/SmartPushService;", "", "getPushResult", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/smartpush/ui/bean/PushResultBean;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPushResultNew", "getRecommendAudioVisualInfo", "", "studentId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecommendAudioVisualInfo4", "smartPush_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SmartPushService.kt */
public interface SmartPushService {
    @Nullable
    @POST("/data-smart-push/push/getPushResultNewFix1")
    @Headers({"apiServiceBusName:user"})
    Object getPushResult(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<PushResultBean>> continuation);

    @Nullable
    @POST("/data-smart-push/push/queryOrSavePush")
    @Headers({"apiServiceBusName:user"})
    Object getPushResultNew(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<PushResultBean>> continuation);

    @Nullable
    @GET("/english-ee-server/eeReadV4/isRecommend/{studentId}")
    @Headers({"apiServiceBusName:user"})
    Object getRecommendAudioVisualInfo(@Path("studentId") long j, @NotNull Continuation<? super BaseModel<Integer>> continuation);

    @Nullable
    @GET("/english-ee2-web/eeReadV4/isRecommend/{studentId}")
    @Headers({"apiServiceBusName:user"})
    Object getRecommendAudioVisualInfo4(@Path("studentId") long j, @NotNull Continuation<? super BaseModel<Integer>> continuation);
}