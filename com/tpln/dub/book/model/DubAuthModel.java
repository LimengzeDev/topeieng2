package com.tpln.dub.book.model

import java.io.Serializable

data class DubAuthModel(endpoint: String?, bucket: String?, defaultPath: String?, securityToken: String?, accessKeySecret: String?, accessKeyId: String?) :
   Serializable {
   public final var accessKeyId: String?
      internal set
   public final var accessKeySecret: String?
      internal set
   public final var bucket: String?
      internal set
   public final var defaultPath: String?
      internal set
   public final var endpoint: String?
      internal set
   public final var securityToken: String?
      internal set


   public operator fun component1(): String? {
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

   public fun copy(endpoint: String?, bucket: String?, defaultPath: String?, securityToken: String?, accessKeySecret: String?, accessKeyId: String?): DubAuthModel {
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
