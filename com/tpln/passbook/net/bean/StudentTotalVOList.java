package com.tpln.passbook.net.bean

data class StudentTotalVOList(studentId: String, readSecond: String, readSecondStr: String, studySection: Int, studySectionName: String) {
   public final val readSecond: String
   public final val readSecondStr: String
   public final val studentId: String
   public final val studySection: Int
   public final var studySectionName: String
      internal set


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): String {
      return null;
   }

   public fun copy(studentId: String, readSecond: String, readSecondStr: String, studySection: Int, studySectionName: String): StudentTotalVOList {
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
