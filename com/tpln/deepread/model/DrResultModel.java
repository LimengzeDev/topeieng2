package com.tpln.deepread.model

import com.tpln.deepread.bean.QuizReward
import com.tpln.deepread.repository.DrRepository
import com.tpln.mvvm.viewmodel.BaseViewModel

class DrResultModel(drRepository: DrRepository) : BaseViewModel {
   @JvmStatic
   public DrResultModel.Companion Companion = new DrResultModel.Companion(null);
   @JvmStatic
   private java.lang.String DR_CURRENT_BOOK = "dr_current_book";
   @JvmStatic
   private java.lang.String DR_MID_REWARD = "dr_mid_reward";

   private final val drRepository: DrRepository

   fun DrResultModel() {
   }


   public fun getRightPair(bookId: String, currentProgress: Int, exerciseId: String?, goldCount: Int, readSecond: Int, readTimesAlready: Int): Array<
         Pair<String, Any>
      > {
      return null;
   }

   public fun postDelCurrentIntensiveBook(studentID: String, bookID: String) {
   }

   public fun postIntensicveReward(json: QuizReward?) {
   }

   companion object Companion private constructor() {
      public final val DR_CURRENT_BOOK: String
      public final val DR_MID_REWARD: String

   }
}
