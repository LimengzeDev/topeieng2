package com.tpln.deepread.bean

data class QuizReward(bookId: String?,
   rightNum: Int,
   rightRate: Int,
   totalNum: Int,
   videoSecond: String?,
   beforeReadSecond: String?,
   quizSecond: Int,
   intensiveEntrance: Boolean
) {
   public final var beforeReadSecond: String?
      internal set
   public final var bookId: String?
      internal set
   public final var intensiveEntrance: Boolean
      internal set
   public final var quizSecond: Int
      internal set
   public final var rightNum: Int
      internal set
   public final var rightRate: Int
      internal set
   public final var totalNum: Int
      internal set
   public final var videoSecond: String?
      internal set


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): Int {
      return 0;
   }

   public operator fun component8(): Boolean {
      return false;
   }

   public fun copy(
      bookId: String?,
      rightNum: Int,
      rightRate: Int,
      totalNum: Int,
      videoSecond: String?,
      beforeReadSecond: String?,
      quizSecond: Int,
      intensiveEntrance: Boolean
   ): QuizReward {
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
