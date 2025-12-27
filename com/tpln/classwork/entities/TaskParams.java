package com.tpln.classwork.entities

import java.io.Serializable

data class TaskParams(studentId: String, playDay: String, isFinish: Int, isTask: Int, studentTaskId: String) : Serializable {
   public final val isFinish: Int
   public final val isTask: Int
   public final val playDay: String
   public final var studentId: String
      internal set
   public final val studentTaskId: String


   public operator fun component1(): String {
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

   public fun copy(studentId: String, playDay: String, isFinish: Int, isTask: Int, studentTaskId: String): TaskParams {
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
