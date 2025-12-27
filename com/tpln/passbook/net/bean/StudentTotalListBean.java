package com.tpln.passbook.net.bean

data class StudentTotalListBean(studentName: String, portraitUrl: String, personalCoverUrl: String, studentTotalVOList: List<StudentTotalVOList>) {
   public final val personalCoverUrl: String
   public final val portraitUrl: String
   public final val studentName: String
   public final var studentTotalVOList: List<StudentTotalVOList>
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

   public operator fun component4(): List<StudentTotalVOList> {
      return null;
   }

   public fun copy(studentName: String, portraitUrl: String, personalCoverUrl: String, studentTotalVOList: List<StudentTotalVOList>): StudentTotalListBean {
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
