package com.tpln.preload

import java.io.File
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class DownloadResourceInfo(id: Long?,
      downloadUrl: String,
      md5: String?,
      savePath: String,
      fileSize: String?,
      cacheFileName: String?,
      resourceType: String?,
      needUnzip: Boolean?,
      unzipPwd: String?,
      unzipPath: String?,
      cachePath: String?
   ) :
   Serializable {
   public final val cacheFileName: String?
   public final var cachePath: String?
      internal set
   public final val downloadUrl: String
   public final val fileSize: String?
   public final var id: Long?
      internal set
   public final val md5: String?
   public final val needUnzip: Boolean?
   public final val resourceType: String?
   public final val savePath: String
   public final val unzipPath: String?
   public final val unzipPwd: String?

   init {
      Intrinsics.g(var2, "downloadUrl");
      Intrinsics.g(var4, "savePath");
      super();
      this.id = var1;
      this.downloadUrl = var2;
      this.md5 = var3;
      this.savePath = var4;
      this.fileSize = var5;
      this.cacheFileName = var6;
      this.resourceType = var7;
      this.needUnzip = var8;
      this.unzipPwd = var9;
      this.unzipPath = var10;
      this.cachePath = var11;
   }

   public operator fun component1(): Long? {
      return this.id;
   }

   public operator fun component10(): String? {
      return this.unzipPath;
   }

   public operator fun component11(): String? {
      return this.cachePath;
   }

   public operator fun component2(): String {
      return this.downloadUrl;
   }

   public operator fun component3(): String? {
      return this.md5;
   }

   public operator fun component4(): String {
      return this.savePath;
   }

   public operator fun component5(): String? {
      return this.fileSize;
   }

   public operator fun component6(): String? {
      return this.cacheFileName;
   }

   public operator fun component7(): String? {
      return this.resourceType;
   }

   public operator fun component8(): Boolean? {
      return this.needUnzip;
   }

   public operator fun component9(): String? {
      return this.unzipPwd;
   }

   public fun copy(
      id: Long?,
      downloadUrl: String,
      md5: String?,
      savePath: String,
      fileSize: String?,
      cacheFileName: String?,
      resourceType: String?,
      needUnzip: Boolean?,
      unzipPwd: String?,
      unzipPath: String?,
      cachePath: String?
   ): DownloadResourceInfo {
      Intrinsics.g(var2, "downloadUrl");
      Intrinsics.g(var4, "savePath");
      return new DownloadResourceInfo(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public fun downloadPath(): String {
      var var2: java.lang.String;
      if (this.isZipMode()) {
         var var1: StringBuilder = new StringBuilder();
         var1.append(new File(this.savePath).getParentFile().getAbsolutePath());
         var1.append("/unzip/");
         var1.append(this.getFileName());
         var2 = var1.toString();
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append(this.savePath);
         var3.append(this.getFileName());
         var2 = var3.toString();
      }

      return var2;
   }

   public override operator fun equals(other: Any?): Boolean {
      if (var1 !is DownloadResourceInfo) {
         return super.equals(var1);
      } else {
         var var2: Boolean;
         if (Intrinsics.b(this.downloadUrl, (var1 as DownloadResourceInfo).downloadUrl) && Intrinsics.b(this.md5, (var1 as DownloadResourceInfo).md5)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public fun getFileName(): String {
      return StringsKt.S0(this.downloadUrl, "/", null, 2, null);
   }

   public fun hasDownloaded(): Boolean {
      var var1: Boolean;
      if (new File(this.savePath).exists() && new File(this.savePath).length() > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun hashCode(): Int {
      return this.downloadUrl.hashCode() * 31 + this.savePath.hashCode();
   }

   public fun isZipMode(): Boolean {
      var var1: Boolean;
      if (Intrinsics.b(this.resourceType, "2") && Intrinsics.b(this.needUnzip, java.lang.Boolean.TRUE)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadResourceInfo(id=");
      var1.append(this.id);
      var1.append(", downloadUrl=");
      var1.append(this.downloadUrl);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", savePath=");
      var1.append(this.savePath);
      var1.append(", fileSize=");
      var1.append(this.fileSize);
      var1.append(", cacheFileName=");
      var1.append(this.cacheFileName);
      var1.append(", resourceType=");
      var1.append(this.resourceType);
      var1.append(", needUnzip=");
      var1.append(this.needUnzip);
      var1.append(", unzipPwd=");
      var1.append(this.unzipPwd);
      var1.append(", unzipPath=");
      var1.append(this.unzipPath);
      var1.append(", cachePath=");
      var1.append(this.cachePath);
      var1.append(')');
      return var1.toString();
   }
}
