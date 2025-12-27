package com.tpln.dub.book.model

import java.io.Serializable

data class DubIpeiyinGoldModel(firstEbook: Int,
      firstEbookDesk: String,
      continueTalk: String,
      continueTalkDay: String,
      continueEbook: Int,
      continueEbookDay: String,
      continueFeel: String,
      continueFeelDay: String
   ) :
   Serializable {
   public final var continueEbook: Int
      internal set
   public final var continueEbookDay: String
      internal set
   public final var continueFeel: String
      internal set
   public final var continueFeelDay: String
      internal set
   public final var continueTalk: String
      internal set
   public final var continueTalkDay: String
      internal set
   public final var firstEbook: Int
      internal set
   public final var firstEbookDesk: String
      internal set


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): String {
      return null;
   }

   public operator fun component7(): String {
      return null;
   }

   public operator fun component8(): String {
      return null;
   }

   public fun copy(
      firstEbook: Int,
      firstEbookDesk: String,
      continueTalk: String,
      continueTalkDay: String,
      continueEbook: Int,
      continueEbookDay: String,
      continueFeel: String,
      continueFeelDay: String
   ): DubIpeiyinGoldModel {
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
