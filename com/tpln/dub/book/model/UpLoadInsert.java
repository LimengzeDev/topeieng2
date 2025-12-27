package com.tpln.dub.book.model

import java.io.Serializable

data class UpLoadInsert(isReadComplete: Int, passCondition: Int, readSecond: String?, skipSentenceNum: Int, skipSentenceRate: Int, settlementVo: BookSettlement?) :
   Serializable {
   public final val isReadComplete: Int
   public final val passCondition: Int
   public final val readSecond: String?
   public final val settlementVo: BookSettlement?
   public final val skipSentenceNum: Int
   public final val skipSentenceRate: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): Int {
      return 0;
   }

   public operator fun component6(): BookSettlement? {
      return null;
   }

   public fun copy(isReadComplete: Int, passCondition: Int, readSecond: String?, skipSentenceNum: Int, skipSentenceRate: Int, settlementVo: BookSettlement?): UpLoadInsert {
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
