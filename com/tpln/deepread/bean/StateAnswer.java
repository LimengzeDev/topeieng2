package com.tpln.deepread.bean

data class StateAnswer(readSecond: Int,
   exerciseId: String?,
   answer: List<String>?,
   answerFrequency: Int,
   goldCount: Int,
   isRight: Boolean,
   exerciseType: String?,
   bookId: String?,
   currentProgress: Int,
   readTimesAlready: Int
) {
   public final var answer: List<String>?
      internal set
   public final var answerFrequency: Int
      internal set
   public final var bookId: String?
      internal set
   public final var currentProgress: Int
      internal set
   public final var exerciseId: String?
      internal set
   public final var exerciseType: String?
      internal set
   public final var goldCount: Int
      internal set
   public final var isRight: Boolean
      internal set
   public final var readSecond: Int
      internal set
   public final var readTimesAlready: Int
      internal set

   fun StateAnswer() {
   }


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): List<String>? {
      return null;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): Boolean {
      return false;
   }

   public operator fun component7(): String? {
      return null;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): Int {
      return 0;
   }

   public fun copy(
      readSecond: Int,
      exerciseId: String?,
      answer: List<String>?,
      answerFrequency: Int,
      goldCount: Int,
      isRight: Boolean,
      exerciseType: String?,
      bookId: String?,
      currentProgress: Int,
      readTimesAlready: Int
   ): StateAnswer {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
