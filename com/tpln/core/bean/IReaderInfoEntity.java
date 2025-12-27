package com.tpln.core.bean

data class IReaderInfoEntity(text: String, type: Int) {
   public final val text: String
   public final val type: Int


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public fun copy(text: String, type: Int): IReaderInfoEntity {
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
