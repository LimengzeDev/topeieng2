package com.tpln.deepread.bean

data class DrSelfRankModel(studentId: String?, studentName: String?, headerPic: String?, readBookNum: Int, rank: Int, medal: Medal?) {
   public final var headerPic: String?
      internal set
   public final var medal: Medal?
      internal set
   public final var rank: Int
      internal set
   public final var readBookNum: Int
      internal set
   public final var studentId: String?
      internal set
   public final var studentName: String?
      internal set


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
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

   public operator fun component6(): Medal? {
      return null;
   }

   public fun copy(studentId: String?, studentName: String?, headerPic: String?, readBookNum: Int, rank: Int, medal: Medal?): DrSelfRankModel {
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
