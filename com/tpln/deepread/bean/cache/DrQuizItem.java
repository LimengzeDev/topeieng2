package com.tpln.deepread.bean.cache

import java.util.ArrayList

class DrQuizItem {
   public final var answer: List<String>?
      internal set
   public final var exerciseID: String?
      internal set
   public final var exerciseType: String?
      internal set
   public final var inputAnswer: ArrayList<String>?
      internal set
   public final var isRight: Boolean
      internal set

}
