package com.tpln.dub.book.model

import com.tpln.xsengine.WordScoreModel
import java.io.Serializable

class DubStatisticsBean : Serializable {
   public final var accuracy: Int
      internal set
   public final var evaTimes: Int
      internal set
   public final var finalScore: Int
      internal set
   public final var firstDecrement: Int?
      internal set
   public final var fluency: Int
      internal set
   public final var initScore: Int?
      internal set
   public final var integrity: Int
      internal set
   public final var isRecord: Boolean
      internal set
   public final var isRight: Boolean
      internal set
   public final var rongCount: Int
      internal set
   public final var secondDecrement: Int?
      internal set
   public final var sentenceIndex: String?
      internal set


   public fun getCurrentScore(): Int {
      return 0;
   }

   public fun recordCore(result: WordScoreModel) {
   }

   public fun retry() {
   }
}
