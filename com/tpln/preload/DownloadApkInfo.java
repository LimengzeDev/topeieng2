package com.tpln.preload

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class DownloadApkInfo(url: String, md5: String, packageName: String, savePath: String) : Serializable {
   public final val md5: String
   public final val packageName: String
   public final val savePath: String
   public final val url: String

   init {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "md5");
      Intrinsics.g(var3, "packageName");
      Intrinsics.g(var4, "savePath");
      super();
      this.url = var1;
      this.md5 = var2;
      this.packageName = var3;
      this.savePath = var4;
   }

   public operator fun component1(): String {
      return this.url;
   }

   public operator fun component2(): String {
      return this.md5;
   }

   public operator fun component3(): String {
      return this.packageName;
   }

   public operator fun component4(): String {
      return this.savePath;
   }

   public fun copy(url: String, md5: String, packageName: String, savePath: String): DownloadApkInfo {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "md5");
      Intrinsics.g(var3, "packageName");
      Intrinsics.g(var4, "savePath");
      return new DownloadApkInfo(var1, var2, var3, var4);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadApkInfo) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.url, var1.url)) {
            return false;
         } else if (!Intrinsics.b(this.md5, var1.md5)) {
            return false;
         } else if (!Intrinsics.b(this.packageName, var1.packageName)) {
            return false;
         } else {
            return Intrinsics.b(this.savePath, var1.savePath);
         }
      }
   }

   public override fun hashCode(): Int {
      return ((this.url.hashCode() * 31 + this.md5.hashCode()) * 31 + this.packageName.hashCode()) * 31 + this.savePath.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadApkInfo(url=");
      var1.append(this.url);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", savePath=");
      var1.append(this.savePath);
      var1.append(')');
      return var1.toString();
   }
}
