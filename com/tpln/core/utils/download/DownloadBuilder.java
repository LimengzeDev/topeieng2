package com.tpln.core.utils.download

import kotlin.jvm.internal.Intrinsics

data class DownloadBuilder(url: String,
   dirPath: String?,
   filename: String?,
   downLoadListener: OnDownLoadListener?,
   level: Int,
   maxParallelRunningCount: Int,
   minIntervalMillisCallbackProcess: Int,
   isShowTips: Boolean,
   tag: Any?
) {
   public final val dirPath: String?
   public final val downLoadListener: OnDownLoadListener?
   public final val filename: String?
   public final val isShowTips: Boolean
   public final val level: Int
   public final val maxParallelRunningCount: Int
   public final val minIntervalMillisCallbackProcess: Int
   public final val tag: Any?
   public final val url: String

   init {
      Intrinsics.g(var1, "url");
      super();
      this.url = var1;
      this.dirPath = var2;
      this.filename = var3;
      this.downLoadListener = var4;
      this.level = var5;
      this.maxParallelRunningCount = var6;
      this.minIntervalMillisCallbackProcess = var7;
      this.isShowTips = var8;
      this.tag = var9;
   }

   public operator fun component1(): String {
      return this.url;
   }

   public operator fun component2(): String? {
      return this.dirPath;
   }

   public operator fun component3(): String? {
      return this.filename;
   }

   public operator fun component4(): OnDownLoadListener? {
      return this.downLoadListener;
   }

   public operator fun component5(): Int {
      return this.level;
   }

   public operator fun component6(): Int {
      return this.maxParallelRunningCount;
   }

   public operator fun component7(): Int {
      return this.minIntervalMillisCallbackProcess;
   }

   public operator fun component8(): Boolean {
      return this.isShowTips;
   }

   public operator fun component9(): Any? {
      return this.tag;
   }

   public fun copy(
      url: String,
      dirPath: String?,
      filename: String?,
      downLoadListener: OnDownLoadListener?,
      level: Int,
      maxParallelRunningCount: Int,
      minIntervalMillisCallbackProcess: Int,
      isShowTips: Boolean,
      tag: Any?
   ): DownloadBuilder {
      Intrinsics.g(var1, "url");
      return new DownloadBuilder(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadBuilder) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.url, var1.url)) {
            return false;
         } else if (!Intrinsics.b(this.dirPath, var1.dirPath)) {
            return false;
         } else if (!Intrinsics.b(this.filename, var1.filename)) {
            return false;
         } else if (!Intrinsics.b(this.downLoadListener, var1.downLoadListener)) {
            return false;
         } else if (this.level != var1.level) {
            return false;
         } else if (this.maxParallelRunningCount != var1.maxParallelRunningCount) {
            return false;
         } else if (this.minIntervalMillisCallbackProcess != var1.minIntervalMillisCallbackProcess) {
            return false;
         } else if (this.isShowTips != var1.isShowTips) {
            return false;
         } else {
            return Intrinsics.b(this.tag, var1.tag);
         }
      }
   }

   public override fun hashCode(): Int {
      var var7: Int = this.url.hashCode();
      var var5: Int = 0;
      var var1: Int;
      if (this.dirPath == null) {
         var1 = 0;
      } else {
         var1 = this.dirPath.hashCode();
      }

      var var2: Int;
      if (this.filename == null) {
         var2 = 0;
      } else {
         var2 = this.filename.hashCode();
      }

      var var3: Int;
      if (this.downLoadListener == null) {
         var3 = 0;
      } else {
         var3 = this.downLoadListener.hashCode();
      }

      var var4: Byte = this.isShowTips;
      if (this.isShowTips != 0) {
         var4 = 1;
      }

      if (this.tag != null) {
         var5 = this.tag.hashCode();
      }

      return (
               (
                        (((((var7 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + this.level) * 31 + this.maxParallelRunningCount) * 31
                           + this.minIntervalMillisCallbackProcess
                     )
                     * 31
                  + var4
            )
            * 31
         + var5;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadBuilder(url=");
      var1.append(this.url);
      var1.append(", dirPath=");
      var1.append(this.dirPath);
      var1.append(", filename=");
      var1.append(this.filename);
      var1.append(", downLoadListener=");
      var1.append(this.downLoadListener);
      var1.append(", level=");
      var1.append(this.level);
      var1.append(", maxParallelRunningCount=");
      var1.append(this.maxParallelRunningCount);
      var1.append(", minIntervalMillisCallbackProcess=");
      var1.append(this.minIntervalMillisCallbackProcess);
      var1.append(", isShowTips=");
      var1.append(this.isShowTips);
      var1.append(", tag=");
      var1.append(this.tag);
      var1.append(')');
      return var1.toString();
   }
}
