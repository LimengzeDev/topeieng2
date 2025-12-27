package com.tpln.core.bean

data class RecommendBookMsg(coverImg: String?, elementName: String?, elementType: Int, elementId: String?, name: String?) {
   public final val coverImg: String?
   public final val elementId: String?
   public final val elementName: String?
   public final val elementType: Int
   public final val name: String?


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public fun copy(coverImg: String?, elementName: String?, elementType: Int, elementId: String?, name: String?): RecommendBookMsg {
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
