package com.tpln.module.personal.wisdom.entry

data class RewardItem(content: String, type: Int, num: Int, tradeDay: String?) {
   public final val content: String
   public final val num: Int
   public final val tradeDay: String?
   public final val type: Int


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): String? {
      return null;
   }

   public fun copy(content: String, type: Int, num: Int, tradeDay: String?): RewardItem {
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
