package com.tpln.core.bean

data class IReaderIdeaEntity(articleId: String, id: Any, newIdeaNumber: Int, sign: Any) {
   public final val articleId: String
   public final val id: Any
   public final val newIdeaNumber: Int
   public final val sign: Any


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): Any {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Any {
      return null;
   }

   public fun copy(articleId: String, id: Any, newIdeaNumber: Int, sign: Any): IReaderIdeaEntity {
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
