package com.tpln.module.errorsub.bean

import java.io.Serializable

data class ErrorQuestionEntity(records: MutableList<QuestionData>?,
      total: String?,
      size: String?,
      current: String?,
      isHitCount: Boolean,
      isSearchCount: Boolean,
      pages: String?,
      orders: MutableList<Any>?
   ) :
   Serializable {
   public final var current: String?
      internal set
   public final var isHitCount: Boolean
      internal set
   public final var isSearchCount: Boolean
      internal set
   public final var orders: MutableList<Any>?
      internal set
   public final var pages: String?
      internal set
   public final var records: MutableList<QuestionData>?
      internal set
   public final var size: String?
      internal set
   public final var total: String?
      internal set

   fun ErrorQuestionEntity() {
   }


   public operator fun component1(): MutableList<QuestionData>? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): Boolean {
      return false;
   }

   public operator fun component6(): Boolean {
      return false;
   }

   public operator fun component7(): String? {
      return null;
   }

   public operator fun component8(): MutableList<Any>? {
      return null;
   }

   public fun copy(
      records: MutableList<QuestionData>?,
      total: String?,
      size: String?,
      current: String?,
      isHitCount: Boolean,
      isSearchCount: Boolean,
      pages: String?,
      orders: MutableList<Any>?
   ): ErrorQuestionEntity {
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
