package com.tpln.module.home.input

import java.io.Serializable

data class SougouVersion(versionName: String?,
      downloadLink: String?,
      isForced: Int,
      appName: String?,
      appIconLink: String?,
      versionInfo: String?,
      versionCode: String?,
      packageName: String?,
      checkCode: String?,
      versionShortInfo: String?
   ) :
   Serializable {
   public final val appIconLink: String?
   public final val appName: String?
   public final val checkCode: String?
   public final val downloadLink: String?
   public final val isForced: Int
   public final val packageName: String?
   public final val versionCode: String?
   public final val versionInfo: String?
   public final val versionName: String?
   public final val versionShortInfo: String?

   fun SougouVersion() {
   }


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component10(): String? {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public operator fun component6(): String? {
      return null;
   }

   public operator fun component7(): String? {
      return null;
   }

   public operator fun component8(): String? {
      return null;
   }

   public operator fun component9(): String? {
      return null;
   }

   public fun copy(
      versionName: String?,
      downloadLink: String?,
      isForced: Int,
      appName: String?,
      appIconLink: String?,
      versionInfo: String?,
      versionCode: String?,
      packageName: String?,
      checkCode: String?,
      versionShortInfo: String?
   ): SougouVersion {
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
