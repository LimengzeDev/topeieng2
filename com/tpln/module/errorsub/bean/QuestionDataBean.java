package com.tpln.module.errorsub.bean

import java.io.Serializable

data class QuestionDataBean(current: String,
      hitCount: Boolean,
      orders: List<Any>,
      pages: String,
      records: List<Record>,
      searchCount: Boolean,
      size: String,
      total: String
   ) :
   Serializable {
   public final val current: String
   public final val hitCount: Boolean
   public final val orders: List<Any>
   public final val pages: String
   public final val records: List<Record>
   public final val searchCount: Boolean
   public final val size: String
   public final val total: String


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): Boolean {
      return false;
   }

   public operator fun component3(): List<Any> {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): List<Record> {
      return null;
   }

   public operator fun component6(): Boolean {
      return false;
   }

   public operator fun component7(): String {
      return null;
   }

   public operator fun component8(): String {
      return null;
   }

   public fun copy(
      current: String,
      hitCount: Boolean,
      orders: List<Any>,
      pages: String,
      records: List<Record>,
      searchCount: Boolean,
      size: String,
      total: String
   ): QuestionDataBean {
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
