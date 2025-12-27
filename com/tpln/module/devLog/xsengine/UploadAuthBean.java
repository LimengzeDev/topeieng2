package com.tpln.module.devLog.xsengine

data class UploadAuthBean(endpoint: String, bucket: String?, defaultPath: String?, securityToken: String?, accessKeySecret: String?, accessKeyId: String?) {
   public final val accessKeyId: String?
   public final val accessKeySecret: String?
   public final val bucket: String?
   public final val defaultPath: String?
   public final val endpoint: String
   public final val securityToken: String?


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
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

   public fun copy(endpoint: String, bucket: String?, defaultPath: String?, securityToken: String?, accessKeySecret: String?, accessKeyId: String?): UploadAuthBean {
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
