package com.tpln.deepread.bean

data class Level(chooseState: Int, levelValue: String, unLockState: Int) {
   public final val chooseState: Int
   public final val levelValue: String
   public final val unLockState: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public fun copy(chooseState: Int, levelValue: String, unLockState: Int): Level {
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
