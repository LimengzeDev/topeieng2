package com.tpln.deepread.bean.cache

class DrQuizData {
   public final var bookID: String?
      internal set
   public final var lastExerciseID: String?
      internal set
   public final var quizAnswers: List<DrQuizItem>?
      internal set
   public final var rightRate: Int
      internal set
   public final var rightSize: Int
      internal set
   public final var times: Int
      internal set
   public final var totalCount: Int
      internal set

}
