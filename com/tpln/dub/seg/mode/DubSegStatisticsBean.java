package com.tpln.dub.seg.mode

import android.annotation.SuppressLint
import java.io.Serializable

class DubSegStatisticsBean(segItemViewBean: SegItemViewBean) : Serializable {
   public final var accuracy: Int
      internal set
   public final var continueWrongCount: Int
      internal set
   public final var dubTime: Int?
      internal set
   public final var evaTimes: Int
      internal set
   public final var firstRight: Boolean?
      internal set
   public final var firstScore: Int?
      internal set
   public final var fluency: Int
      internal set
   public final var followScore: Int?
      internal set
   public final var integrity: Int
      internal set
   public final var isExplore: Int?
      internal set
   public final var isLast: Boolean
      internal set
   public final var isRead: Boolean?
      internal set
   public final var isRecord: Boolean
      internal set
   public final var isSkip: Boolean
      internal set
   public final val operationList: MutableList<SegOperationModel>
   public final var rongCount: Int
      internal set
   public final var secondScore: Int?
      internal set
   public final val segItemViewBean: SegItemViewBean
   public final var showSkipDialog: Boolean
      internal set
   public final var threeScore: Int?
      internal set


   private fun checkRight(score: Int, standCore: Int): Boolean {
      return false;
   }

   private fun msToSeconds(timeMs: Long): Long {
      return 0L;
   }

   public fun chooseSkip(skip: Boolean) {
   }

   public fun getStandScore(): Int {
      return 0;
   }

   @SuppressLint(["SimpleDateFormat"])
   public fun recordCore(score: Int, waveTime: Int, autoSkip: Boolean) {
   }
}
