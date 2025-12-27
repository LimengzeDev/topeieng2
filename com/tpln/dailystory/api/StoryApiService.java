package com.tpln.dailystory.api

import com.tpln.dailystory.model.BasePage
import com.tpln.dailystory.model.StoryFavoriteModel
import com.tpln.dailystory.model.StoryInfo
import com.tpln.dailystory.model.StoryInfoModel
import com.tpln.dailystory.model.StoryZanOrCaiModel
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface StoryApiService {
   @POST("english-parent-web/educationFavoritePad/delete")
   public abstract suspend fun deleteFavoriteStory(requestBody: RequestBody): BaseModel<StoryFavoriteModel> {
   }

   @POST("english-parent-web/educationThumbDownPad/update")
   public abstract suspend fun educationThumbDownPad(requestBody: RequestBody): BaseModel<StoryZanOrCaiModel> {
   }

   @POST("english-parent-web/educationThumbUpPad/update")
   public abstract suspend fun educationThumbUpPad(requestBody: RequestBody): BaseModel<StoryZanOrCaiModel> {
   }

   @POST("english-parent-web/educationOpinionPad/list")
   public abstract suspend fun getDailyStoryList(requestBody: RequestBody): BaseModel<BasePage<StoryInfo>> {
   }

   @POST("english-parent-web/educationOpinionPad/get")
   public abstract suspend fun getEducationOpinionPad(requestBody: RequestBody): BaseModel<StoryInfoModel> {
   }

   @POST("english-parent-web/educationFavoritePad/list")
   public abstract suspend fun getFavoriteStoryList(requestBody: RequestBody): BaseModel<BasePage<StoryInfo>> {
   }

   @POST("english-parent-web/educationOpinionPad/getLast")
   public abstract suspend fun getLastEducationOpinion(requestBody: RequestBody): BaseModel<StoryInfoModel> {
   }

   @POST("english-parent-web/educationFavoritePad/insert")
   public abstract suspend fun insertEducationOpinion(requestBody: RequestBody): BaseModel<StoryFavoriteModel> {
   }

   @POST("/english-student-web/studentOpinion/read")
   public abstract suspend fun studentOpinionRead(requestBody: RequestBody): BaseModel<Boolean> {
   }
}
