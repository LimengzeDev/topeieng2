package com.tpln.classwork.entities

import java.io.Serializable

data class TaskInfo(studentTaskId: String?, frequency: Int, finishfrequency: Int, isFinish: Int) : Serializable {
   public final var finishfrequency: Int
      internal set
   public final val frequency: Int
   public final var isFinish: Int
      internal set
   public final val studentTaskId: String?


   public operator fun component1(): String? {
      return null;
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

   public fun copy(studentTaskId: String?, frequency: Int, finishfrequency: Int, isFinish: Int): TaskInfo {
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
