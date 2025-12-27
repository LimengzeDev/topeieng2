package com.tpln.deepread.bean

import java.io.Serializable

data class MValuesModel(processType: Long, startTime: Long) : Serializable {
   public final val processType: Long
   public final val startTime: Long


   public operator fun component1(): Long {
      return 0L;
   }

   public operator fun component2(): Long {
      return 0L;
   }

   public fun copy(processType: Long, startTime: Long): MValuesModel {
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
