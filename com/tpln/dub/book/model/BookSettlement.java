package com.tpln.dub.book.model

import java.io.Serializable

data class BookSettlement(passStatus: Int,
      topDescribe: String,
      passSentenceNum: Int,
      skipSentenceNum: Int,
      passRate: String,
      standardPassRate: String,
      bottleDescribe: String?,
      countdown: Int,
      rewardGoldNum: Int,
      rewardEtpNum: Int,
      taskBookType: Int,
      stars: Int?
   ) :
   Serializable {
   public final val bottleDescribe: String?
   public final val countdown: Int
   public final val passRate: String
   public final val passSentenceNum: Int
   public final val passStatus: Int
   public final val rewardEtpNum: Int
   public final val rewardGoldNum: Int
   public final val skipSentenceNum: Int
   public final val standardPassRate: String
   public final val stars: Int?
   public final val taskBookType: Int
   public final val topDescribe: String


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component10(): Int {
      return 0;
   }

   public operator fun component11(): Int {
      return 0;
   }

   public operator fun component12(): Int? {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): String {
      return null;
   }

   public operator fun component6(): String {
      return null;
   }

   public operator fun component7(): String? {
      return null;
   }

   public operator fun component8(): Int {
      return 0;
   }

   public operator fun component9(): Int {
      return 0;
   }

   public fun copy(
      passStatus: Int,
      topDescribe: String,
      passSentenceNum: Int,
      skipSentenceNum: Int,
      passRate: String,
      standardPassRate: String,
      bottleDescribe: String?,
      countdown: Int,
      rewardGoldNum: Int,
      rewardEtpNum: Int,
      taskBookType: Int,
      stars: Int?
   ): BookSettlement {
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
