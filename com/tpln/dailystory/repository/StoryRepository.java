package com.tpln.dailystory.repository

import com.tpln.dailystory.api.StoryApiService
import com.tpln.dailystory.model.BasePage
import com.tpln.dailystory.model.StoryFavoriteModel
import com.tpln.dailystory.model.StoryInfo
import com.tpln.dailystory.model.StoryInfoModel
import com.tpln.dailystory.model.StoryZanOrCaiModel
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class StoryRepository : BaseRepository<StoryApiService> {
   public suspend fun deleteFavoriteStory(body: RequestBody): Result<StoryFavoriteModel> {
      return null;
   }

   public suspend fun educationThumbDownPad(body: RequestBody): Result<StoryZanOrCaiModel> {
      return null;
   }

   public suspend fun educationThumbUpPad(body: RequestBody): Result<StoryZanOrCaiModel> {
      return null;
   }

   public suspend fun getDailyStoryList(body: RequestBody): Result<BasePage<StoryInfo>> {
      return null;
   }

   public suspend fun getEducationOpinionPad(body: RequestBody): Result<StoryInfoModel> {
      return null;
   }

   public suspend fun getFavoriteStoryList(body: RequestBody): Result<BasePage<StoryInfo>> {
      return null;
   }

   public suspend fun getLastEducationOpinion(body: RequestBody): Result<StoryInfoModel> {
      return null;
   }

   public suspend fun insertEducationOpinion(body: RequestBody): Result<StoryFavoriteModel> {
      return null;
   }

   public suspend fun studentOpinionRead(requestBody: RequestBody): Result<Boolean> {
      return null;
   }
}
