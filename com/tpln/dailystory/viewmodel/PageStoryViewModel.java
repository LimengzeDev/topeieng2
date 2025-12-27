package com.tpln.dailystory.viewmodel

import com.tpln.dailystory.model.StoryInfo
import com.tpln.dailystory.repository.StoryRepository
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import okhttp3.RequestBody

class PageStoryViewModel(storyRepository: StoryRepository) : PageViewModel<java.util.List<? extends StoryInfo>> {
   private final val storyRepository: StoryRepository

   fun PageStoryViewModel() {
   }


   public open fun getPageSize(): Int {
      return 0;
   }

   public open suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<StoryInfo>> {
      return null;
   }
}
