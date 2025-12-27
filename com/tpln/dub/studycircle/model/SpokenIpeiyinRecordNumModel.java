package com.tpln.dub.studycircle.model

import java.io.Serializable

data class SpokenIpeiyinRecordNumModel(ebookNum: Int, thumbUpNum: Int) : Serializable {
   public final var ebookNum: Int
      internal set
   public final var thumbUpNum: Int
      internal set

   fun SpokenIpeiyinRecordNumModel() {
   }


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public fun copy(ebookNum: Int, thumbUpNum: Int): SpokenIpeiyinRecordNumModel {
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
