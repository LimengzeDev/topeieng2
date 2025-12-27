package com.tpln.dub.seg.mode

import java.io.Serializable

class SegSentenceBean : Serializable {
   public final var content_en: String?
      internal set
   public final var isTarget: Boolean
      internal set
   public final var play_begin: Int
      internal set
   public final var play_end: Int
      internal set
   public final var sentenceIndex: Int?
      internal set
   public final var startPos: Long?
      internal set
   public final var targetNo: Int
      internal set
   public final var time_begin: Int
      internal set
   public final var time_end: Int
      internal set


   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public fun getTimeBegin(userSegPts: Boolean): Int {
      return 0;
   }

   public fun getTimeEnd(userSegPts: Boolean): Int {
      return 0;
   }
}
