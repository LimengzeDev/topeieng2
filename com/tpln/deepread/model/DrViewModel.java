package com.tpln.deepread.model

import com.tpln.deepread.repository.DrRepository
import com.tpln.mvvm.viewmodel.BaseViewModel

class DrViewModel(drRepository: DrRepository) : BaseViewModel {
   @JvmStatic
   public DrViewModel.Companion Companion = new DrViewModel.Companion(null);
   @JvmStatic
   private java.lang.String DR_FAVORITE_BOOK = "dr_favorite_book";
   @JvmStatic
   private java.lang.String DR_GET_SPEED_RANGE_BY_BOOK_LEVEL = "dr_get_speed_range_by_book_level";
   @JvmStatic
   private java.lang.String DR_MID_REWARD = "dr_mid_reward";
   @JvmStatic
   private java.lang.String DR_SAVE_PROGRESS = "dr_save_progress";
   @JvmStatic
   private java.lang.String DR_VIDEO_PLAYAUTH = "dr_video_playauth";

   private final val drRepository: DrRepository

   fun DrViewModel() {
   }


   public fun getRightPair(bookId: String, currentProgress: Int, exerciseId: String?, goldCount: Int, readSecond: Int, readTimesAlready: Int): Array<
         Pair<String, Any>
      > {
      return null;
   }

   public fun getSpeedRangeByBookLevel(bookLevel: String) {
   }

   public fun getVideoPlayAuth(videoId: String) {
   }

   public fun postFavoriteBookInsert(bookId: String) {
   }

   public fun postIntensiveMidReward(bookId: String, currentProgress: Int, exerciseId: String?, goldCount: Int, readSecond: Int, readTimesAlready: Int) {
   }

   public fun postIntensiveRecordProcess(bookId: String, currentProgress: Int, intensiveEntrance: Boolean, loadingSource: Int?) {
   }

   companion object Companion private constructor() {
      public final val DR_FAVORITE_BOOK: String
      public final val DR_GET_SPEED_RANGE_BY_BOOK_LEVEL: String
      public final val DR_MID_REWARD: String
      public final val DR_SAVE_PROGRESS: String
      public final val DR_VIDEO_PLAYAUTH: String

   }
}
