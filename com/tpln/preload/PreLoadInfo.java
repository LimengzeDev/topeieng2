package com.tpln.preload

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class PreLoadInfo(downloadList: List<DownloadResourceInfo>, rootPath: String, cacheFileName: String?, preloadDownloadStrategy: String) : Serializable {
   public final val cacheFileName: String?
   public final var downloadList: List<DownloadResourceInfo>
      internal set
   public final val preloadDownloadStrategy: String
   public final val rootPath: String

   init {
      Intrinsics.g(var1, "downloadList");
      Intrinsics.g(var2, "rootPath");
      Intrinsics.g(var4, "preloadDownloadStrategy");
      super();
      this.downloadList = var1;
      this.rootPath = var2;
      this.cacheFileName = var3;
      this.preloadDownloadStrategy = var4;
   }

   public operator fun component1(): List<DownloadResourceInfo> {
      return this.downloadList;
   }

   public operator fun component2(): String {
      return this.rootPath;
   }

   public operator fun component3(): String? {
      return this.cacheFileName;
   }

   public operator fun component4(): String {
      return this.preloadDownloadStrategy;
   }

   public fun copy(downloadList: List<DownloadResourceInfo>, rootPath: String, cacheFileName: String?, preloadDownloadStrategy: String): PreLoadInfo {
      Intrinsics.g(var1, "downloadList");
      Intrinsics.g(var2, "rootPath");
      Intrinsics.g(var4, "preloadDownloadStrategy");
      return new PreLoadInfo(var1, var2, var3, var4);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is PreLoadInfo) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.downloadList, var1.downloadList)) {
            return false;
         } else if (!Intrinsics.b(this.rootPath, var1.rootPath)) {
            return false;
         } else if (!Intrinsics.b(this.cacheFileName, var1.cacheFileName)) {
            return false;
         } else {
            return Intrinsics.b(this.preloadDownloadStrategy, var1.preloadDownloadStrategy);
         }
      }
   }

   public override fun hashCode(): Int {
      var var2: Int = this.downloadList.hashCode();
      var var3: Int = this.rootPath.hashCode();
      var var1: Int;
      if (this.cacheFileName == null) {
         var1 = 0;
      } else {
         var1 = this.cacheFileName.hashCode();
      }

      return ((var2 * 31 + var3) * 31 + var1) * 31 + this.preloadDownloadStrategy.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("PreLoadInfo(downloadList=");
      var1.append(this.downloadList);
      var1.append(", rootPath=");
      var1.append(this.rootPath);
      var1.append(", cacheFileName=");
      var1.append(this.cacheFileName);
      var1.append(", preloadDownloadStrategy=");
      var1.append(this.preloadDownloadStrategy);
      var1.append(')');
      return var1.toString();
   }
}
