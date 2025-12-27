package com.tpln.deepread.bean

data class Medal(level: Int?, conditionRead: Int?, gained: Int?) : BaseMedal {
   public final var conditionRead: Int?
      internal set
   public final var gained: Int?
      internal set
   public final var level: Int?
      internal set

   fun Medal() {
   }


   public operator fun component1(): Int? {
      return null;
   }

   public operator fun component2(): Int? {
      return null;
   }

   public operator fun component3(): Int? {
      return null;
   }

   public fun copy(level: Int?, conditionRead: Int?, gained: Int?): Medal {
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
