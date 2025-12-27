package com.tpln.orx.operating.bean

data class OperatingBean(total: Int, size: Int, pages: Int, current: Int, records: List<OperatingActivitiesItem>?) {
   public final val current: Int
   public final val pages: Int
   public final val records: List<OperatingActivitiesItem>?
   public final val size: Int
   public final val total: Int


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public operator fun component5(): List<OperatingActivitiesItem>? {
      return null;
   }

   public fun copy(total: Int, size: Int, pages: Int, current: Int, records: List<OperatingActivitiesItem>?): OperatingBean {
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
