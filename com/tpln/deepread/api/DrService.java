package com.tpln.deepread.api

import com.tpln.deepread.bean.DrResult
import com.tpln.deepread.bean.MidReward
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface DrService {
   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveBook/getSpeedRangeByBookLevel/{bookLevel}")
   public abstract suspend fun getSpeedRangeByBookLevel(bookLevel: String?): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/getVideoPlayAuth")
   public abstract suspend fun intensiveReadGetVideoPlayAuth(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/delCurrentRead")
   public abstract suspend fun postDelCurrentIntensiveBook(requestBody: RequestBody?): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentFavoriteBook/insert")
   public abstract suspend fun postFavoriteBookInsert(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/intensiveQuizReward")
   public abstract suspend fun postIntensicveReward(requestBody: RequestBody): BaseModel<DrResult> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/intensiveMidReward")
   public abstract suspend fun postIntensiveMidReward(requestBody: RequestBody): BaseModel<MidReward> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/intensiveRead/recordProcess")
   public abstract suspend fun postIntensiveRecordProcess(requestBody: RequestBody?): BaseModel<MidReward> {
   }
}
