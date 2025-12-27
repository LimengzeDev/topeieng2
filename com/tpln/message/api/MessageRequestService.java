package com.tpln.message.api;

import com.tpln.message.model.MainMesssageData;
import com.tpln.message.model.MsgTypeModel;
import com.tpln.message.model.NameValuePairs;
import com.tpln.network.entity.BaseModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ'\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J'\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/tpln/message/api/MessageRequestService;", "", "getMaskRead", "Lcom/tpln/network/entity/BaseModel;", "", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMsgList", "", "Lcom/tpln/message/model/MainMesssageData;", "goldReceive", "listUnreadCount", "Lcom/tpln/message/model/MsgTypeModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestAllGold", "requestGoldMsgList", "Lcom/tpln/message/model/NameValuePairs;", "requestGoldV2MsgList", "unreceivedGoldSum", "", "enmessage_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MessageRequestService.kt */
public interface MessageRequestService {
    @POST("/english-student-web/messageReceive/get")
    @Nullable
    Object getMaskRead(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Unit>> continuation);

    @POST("/english-student-web/messageReceive/list")
    @Nullable
    Object getMsgList(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<MainMesssageData>>> continuation);

    @POST("/english-gold-web/goldRewardDetail/goldReceive")
    @Nullable
    Object goldReceive(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Unit>> continuation);

    @POST("/english-student-web/messageReceive/listUnreadCountNew")
    @Nullable
    Object listUnreadCount(@NotNull Continuation<? super BaseModel<MsgTypeModel>> continuation);

    @POST("/english-gold-web/goldRewardDetail/batchReceive")
    @Nullable
    Object requestAllGold(@NotNull Continuation<? super BaseModel<Unit>> continuation);

    @POST("/english-gold-web/goldRewardDetail/list")
    @Nullable
    Object requestGoldMsgList(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<NameValuePairs>>> continuation);

    @POST("/english-gold-web/goldRewardDetail/v2/list")
    @Nullable
    Object requestGoldV2MsgList(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<NameValuePairs>>> continuation);

    @POST("/english-gold-web/goldRewardDetail/unreceivedGoldSum")
    @Nullable
    Object unreceivedGoldSum(@NotNull Continuation<? super BaseModel<Integer>> continuation);
}