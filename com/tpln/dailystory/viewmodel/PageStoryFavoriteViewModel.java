package com.tpln.dailystory.viewmodel

import androidx.lifecycle.LiveData
import com.tpln.dailystory.model.StoryFavoriteModel
import com.tpln.dailystory.model.StoryInfo
import com.tpln.dailystory.repository.StoryRepository
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class PageStoryFavoriteViewModel(storyRepository: StoryRepository) : PageViewModel<java.util.List<? extends StoryInfo>> {
   @JvmStatic
   public PageStoryFavoriteViewModel.Companion Companion = new PageStoryFavoriteViewModel.Companion(null);
   @JvmStatic
   public java.lang.String DELETE_FAVORITE_STORY = "DELETE_FAVORITE_STORY";

   private final val storyRepository: StoryRepository

   fun PageStoryFavoriteViewModel() {
   }


   public fun deleteFavorite(): LiveData<Result<StoryFavoriteModel>> {
      return null;
   }

   public fun deleteFavoriteStory(studentFavoriteEducationID: String, callBack: (Boolean?) -> Unit) {
   }

   public open fun getPageSize(): Int {
      return 0;
   }

   public open suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<StoryInfo>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val DELETE_FAVORITE_STORY: String

   }
}
