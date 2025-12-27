package com.tpln.dub.match.bean

import java.io.Serializable

data class DubFeatsMode(isFirstTwoDay: Int?, exploit: Int?, totalNum: Int?) : Serializable {
   public final val exploit: Int?
   public final val isFirstTwoDay: Int?
   public final val totalNum: Int?


   public operator fun component1(): Int? {
      return null;
   }

   public operator fun component2(): Int? {
      return null;
   }

   public operator fun component3(): Int? {
      return null;
   }

   public fun copy(isFirstTwoDay: Int?, exploit: Int?, totalNum: Int?): DubFeatsMode {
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
