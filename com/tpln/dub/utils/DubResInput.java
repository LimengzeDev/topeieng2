package com.tpln.dub.utils

data class DubResInput(type: Int, resId: String, resVersion: String, downloadPath: String, dirPath: String, zipPath: String, pwd: String) {
   public final val dirPath: String
   public final val downloadPath: String
   public final val pwd: String
   public final val resId: String
   public final val resVersion: String
   public final val type: Int
   public final val zipPath: String

   fun DubResInput() {
   }


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String {
      return null;
   }

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): String {
      return null;
   }

   public operator fun component6(): String {
      return null;
   }

   public operator fun component7(): String {
      return null;
   }

   public fun copy(type: Int, resId: String, resVersion: String, downloadPath: String, dirPath: String, zipPath: String, pwd: String): DubResInput {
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
