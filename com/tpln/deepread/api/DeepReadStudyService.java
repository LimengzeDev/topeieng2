package com.tpln.deepread.api

import com.tpln.deepread.bean.AddAndDeleLabelModel
import com.tpln.deepread.bean.LabelListResponse.DataBean
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.Headers
import retrofit2.http.POST

interface DeepReadStudyService {
   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/classification/insert")
   public abstract suspend fun getClassificationInsert(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentWordClick/newWordSearch")
   public abstract suspend fun newWordSearch(requestBody: RequestBody): BaseModel<String> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/uploadReadLog/insert")
   public abstract suspend fun putReadLog(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentFavoriteBook/insert")
   public abstract suspend fun studentFavoriteBook(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentFavoriteSentence/listBookFavoriteSentence")
   public abstract suspend fun studentFavoriteSentence(requestBody: RequestBody): BaseModel<MutableList<DataBean>> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentFavoriteSentence/insert")
   public abstract suspend fun studentFavoriteSentenceInsert(requestBody: RequestBody): BaseModel<AddAndDeleLabelModel> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/studentWordClick/senTran")
   public abstract suspend fun studentWordClick(requestBody: RequestBody): BaseModel<String> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-book-web/uploadReadLog/insert")
   public abstract suspend fun uploadReadLog(requestBody: RequestBody): BaseModel<Any> {
   }

   @Headers(["apiServiceBusName:user"])
   @POST("english-course-web/courseStudent/recordRead")
   public abstract suspend fun uploadXKBData(requestBody: RequestBody): BaseModel<Any> {
   }
}
