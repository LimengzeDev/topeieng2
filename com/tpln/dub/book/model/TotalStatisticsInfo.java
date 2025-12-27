package com.tpln.dub.book.model

import java.io.Serializable

class TotalStatisticsInfo : Serializable {
   public final var accuracy: Int?
      internal set
   public final var avaCode: Int?
      internal set
   public final var fluency: Int?
      internal set
   public final var integrity: Int?
      internal set
   public final var sentenceIndexList: String?
      internal set
   public final var sentenceNums: Int?
      internal set
   public final var totalSentenceNums: Int?
      internal set

}
