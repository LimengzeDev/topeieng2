package com.tpln.dailystory.viewmodel

import androidx.lifecycle.LiveData
import com.tpln.dailystory.model.StoryFavoriteModel
import com.tpln.dailystory.model.StoryInfoModel
import com.tpln.dailystory.model.StoryModelType
import com.tpln.dailystory.model.ThumbDownType
import com.tpln.dailystory.repository.StoryRepository
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class StoryViewModel(storyRepository: StoryRepository) : BaseViewModel {
   @JvmStatic
   public StoryViewModel.Companion Companion = new StoryViewModel.Companion(null);
   @JvmStatic
   public java.lang.String GET_EDUCATION_OPINION_PAD = "GET_EDUCATION_OPINION_PAD";
   @JvmStatic
   public java.lang.String GET_STUDENT_OPINION_READ = "GET_STUDENT_OPINION_READ";
   @JvmStatic
   public java.lang.String INSERT_EDUCATION_FAVORITE_PAD = "INSERT_EDUCATION_FAVORITE_PAD";
   @JvmStatic
   public java.lang.String UPDATE_EDUCATION_THUMB_DOWN_PAD = "UPDATE_EDUCATION_THUMB_DOWN_PAD";

   private final val storyRepository: StoryRepository

   fun StoryViewModel() {
   }


   public fun educationThumbDownPad(educationOpinionId: String, type: Int) {
   }

   public fun educationThumbUpPad(educationOpinionId: String, type: Int) {
   }

   public fun favoriteEducationOpinion(educationOpinionId: String) {
   }

   public fun getEducationOpinionPad(educationOpinionId: String, type: Int) {
   }

   public fun getEducationStory(): LiveData<Result<StoryModelType>> {
      return null;
   }

   public fun getFavoriteEducation(): LiveData<Result<StoryFavoriteModel>> {
      return null;
   }

   public fun getLastEducationOpinion(callback: (Boolean, StoryInfoModel?, String?) -> Unit) {
   }

   public fun getThumbDown(): LiveData<Result<ThumbDownType>> {
      return null;
   }

   public fun studentOpinionRead(educationOpinionId: String) {
   }

   companion object Companion private constructor() {
      public const val GET_EDUCATION_OPINION_PAD: String
      public const val GET_STUDENT_OPINION_READ: String
      public const val INSERT_EDUCATION_FAVORITE_PAD: String
      public const val UPDATE_EDUCATION_THUMB_DOWN_PAD: String

   }
}
