package com.tpln.module.personal.wisdom.entry

data class WisdomInfo(wisdomBallNum: Int) {
   public final val wisdomBallNum: Int


   public operator fun component1(): Int {
      return 0;
   }

   public fun copy(wisdomBallNum: Int): WisdomInfo {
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
