package com.tpln.dub.seg.mode

import java.io.Serializable

data class SegOperationModel(isTrue: Int,
      readingSentence: String?,
      goalSentenceIndex: Int,
      fullSentenceIndex: Int,
      score: Int,
      isSkip: Int,
      effectiveTime: Long,
      totalTime: Long,
      followTime: String?,
      readingType: Int
   ) :
   Serializable {
   public final var effectiveTime: Long
      internal set
   public final var followTime: String?
      internal set
   public final var fullSentenceIndex: Int
      internal set
   public final var goalSentenceIndex: Int
      internal set
   public final var isSkip: Int
      internal set
   public final var isTrue: Int
      internal set
   public final var readingSentence: String?
      internal set
   public final var readingType: Int
      internal set
   public final var score: Int
      internal set
   public final var totalTime: Long
      internal set
   public final var xsDuration: Int
      internal set

   fun SegOperationModel() {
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

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): Int {
      return 0;
   }

   public operator fun component7(): Long {
      return 0L;
   }

   public operator fun component8(): Long {
      return 0L;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      isTrue: Int,
      readingSentence: String?,
      goalSentenceIndex: Int,
      fullSentenceIndex: Int,
      score: Int,
      isSkip: Int,
      effectiveTime: Long,
      totalTime: Long,
      followTime: String?,
      readingType: Int
   ): SegOperationModel {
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
