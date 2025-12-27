package com.tpln.deepread.bean

data class MedalTwo(items: Pair<Medal?, Medal?>?) : BaseMedal {
   public final var items: Pair<Medal?, Medal?>?
      internal set


   public operator fun component1(): Pair<Medal?, Medal?>? {
      return null;
   }

   public fun copy(items: Pair<Medal?, Medal?>?): MedalTwo {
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
