package com.tpln.module.devLog.xsengine

data class UploadFileBean(localPath: String, objectName: String?) {
   public final val localPath: String
   public final val objectName: String?


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public fun copy(localPath: String, objectName: String?): UploadFileBean {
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
