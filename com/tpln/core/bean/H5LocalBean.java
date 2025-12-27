package com.tpln.core.bean

data class H5LocalBean(packageId: String, version: String, remoteUrl: String, path: String, mimeType: String) {
   public final var mimeType: String
      internal set
   public final var packageId: String
      internal set
   public final var path: String
      internal set
   public final var remoteUrl: String
      internal set
   public final var version: String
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

   public operator fun component4(): String {
      return null;
   }

   public operator fun component5(): String {
      return null;
   }

   public fun copy(packageId: String, version: String, remoteUrl: String, path: String, mimeType: String): H5LocalBean {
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
