package com.tpln.orx.race.net

import androidx.lifecycle.LiveData
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class RaceViewModel(raceRepository: RaceRepository) : BaseViewModel {
   @JvmStatic
   public RaceViewModel.Companion Companion = new RaceViewModel.Companion(null);
   @JvmStatic
   private java.lang.String USER_VIDEO_LIMIT_STATUS = "user_video_limit_status";

   private final val raceRepository: RaceRepository

   fun RaceViewModel() {
   }


   public fun uploadVideoLookSeconds(seconds: Int) {
   }

   public fun uploadVideoLookSecondsData(): LiveData<Result<Boolean>> {
      return null;
   }

   companion object Companion private constructor() {
      private const val USER_VIDEO_LIMIT_STATUS: String

   }
}
