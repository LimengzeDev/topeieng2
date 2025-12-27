package com.tpln.crashlib.bandage.entity

import kotlin.jvm.internal.Intrinsics

data class OSSAuthMode(endpoint: String, bucket: String, defaultPath: String, securityToken: String, accessKeySecret: String, accessKeyId: String) {
   public final val accessKeyId: String
   public final val accessKeySecret: String
   public final val bucket: String
   public final val defaultPath: String
   public final val endpoint: String
   public final val securityToken: String

   fun OSSAuthMode() {
      this(null, null, null, null, null, null, 63, null);
   }

   init {
      Intrinsics.g(var1, "endpoint");
      Intrinsics.g(var2, "bucket");
      Intrinsics.g(var3, "defaultPath");
      Intrinsics.g(var4, "securityToken");
      Intrinsics.g(var5, "accessKeySecret");
      Intrinsics.g(var6, "accessKeyId");
      super();
      this.endpoint = var1;
      this.bucket = var2;
      this.defaultPath = var3;
      this.securityToken = var4;
      this.accessKeySecret = var5;
      this.accessKeyId = var6;
   }

   public operator fun component1(): String {
      return this.endpoint;
   }

   public operator fun component2(): String {
      return this.bucket;
   }

   public operator fun component3(): String {
      return this.defaultPath;
   }

   public operator fun component4(): String {
      return this.securityToken;
   }

   public operator fun component5(): String {
      return this.accessKeySecret;
   }

   public operator fun component6(): String {
      return this.accessKeyId;
   }

   public fun copy(endpoint: String, bucket: String, defaultPath: String, securityToken: String, accessKeySecret: String, accessKeyId: String): OSSAuthMode {
      Intrinsics.g(var1, "endpoint");
      Intrinsics.g(var2, "bucket");
      Intrinsics.g(var3, "defaultPath");
      Intrinsics.g(var4, "securityToken");
      Intrinsics.g(var5, "accessKeySecret");
      Intrinsics.g(var6, "accessKeyId");
      return new OSSAuthMode(var1, var2, var3, var4, var5, var6);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is OSSAuthMode) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.endpoint, var1.endpoint)) {
            return false;
         } else if (!Intrinsics.b(this.bucket, var1.bucket)) {
            return false;
         } else if (!Intrinsics.b(this.defaultPath, var1.defaultPath)) {
            return false;
         } else if (!Intrinsics.b(this.securityToken, var1.securityToken)) {
            return false;
         } else if (!Intrinsics.b(this.accessKeySecret, var1.accessKeySecret)) {
            return false;
         } else {
            return Intrinsics.b(this.accessKeyId, var1.accessKeyId);
         }
      }
   }

   public override fun hashCode(): Int {
      return (
               (((this.endpoint.hashCode() * 31 + this.bucket.hashCode()) * 31 + this.defaultPath.hashCode()) * 31 + this.securityToken.hashCode()) * 31
                  + this.accessKeySecret.hashCode()
            )
            * 31
         + this.accessKeyId.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("OSSAuthMode(endpoint=");
      var1.append(this.endpoint);
      var1.append(", bucket=");
      var1.append(this.bucket);
      var1.append(", defaultPath=");
      var1.append(this.defaultPath);
      var1.append(", securityToken=");
      var1.append(this.securityToken);
      var1.append(", accessKeySecret=");
      var1.append(this.accessKeySecret);
      var1.append(", accessKeyId=");
      var1.append(this.accessKeyId);
      var1.append(')');
      return var1.toString();
   }
}
