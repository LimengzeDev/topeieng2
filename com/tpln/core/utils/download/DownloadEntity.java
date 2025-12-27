package com.tpln.core.utils.download

import com.liulishuo.okdownload.DownloadTask
import java.io.File
import kotlin.jvm.internal.Intrinsics

data class DownloadEntity(url: String,
   dirPath: File,
   filename: String?,
   level: Int,
   md5: String,
   task: DownloadTask,
   currentState: DownloadState,
   isHasBeenCallback: Boolean,
   isFromPauseAll: Boolean,
   downLoadListener: OnDownLoadListener?,
   timeoutMillis: Long,
   canDownloadCount: Int,
   lastProgress: Long,
   lastUpdateTime: Long,
   noProgressRetryCount: Int
) {
   public final var canDownloadCount: Int
      internal set
   public final var currentState: DownloadState
      internal set
   public final val dirPath: File
   public final var downLoadListener: OnDownLoadListener?
      internal set
   public final val filename: String?
   public final var isFromPauseAll: Boolean
      internal set
   public final var isHasBeenCallback: Boolean
      internal set
   public final var lastProgress: Long
      internal set
   public final var lastUpdateTime: Long
      internal set
   public final val level: Int
   public final val md5: String
   public final var noProgressRetryCount: Int
      internal set
   public final var task: DownloadTask
      internal set
   public final val timeoutMillis: Long
   public final val url: String

   init {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "dirPath");
      Intrinsics.g(var5, "md5");
      Intrinsics.g(var6, "task");
      Intrinsics.g(var7, "currentState");
      super();
      this.url = var1;
      this.dirPath = var2;
      this.filename = var3;
      this.level = var4;
      this.md5 = var5;
      this.task = var6;
      this.currentState = var7;
      this.isHasBeenCallback = var8;
      this.isFromPauseAll = var9;
      this.downLoadListener = var10;
      this.timeoutMillis = var11;
      this.canDownloadCount = var13;
      this.lastProgress = var14;
      this.lastUpdateTime = var16;
      this.noProgressRetryCount = var18;
   }

   public operator fun component1(): String {
      return this.url;
   }

   public operator fun component10(): OnDownLoadListener? {
      return this.downLoadListener;
   }

   public operator fun component11(): Long {
      return this.timeoutMillis;
   }

   public operator fun component12(): Int {
      return this.canDownloadCount;
   }

   public operator fun component13(): Long {
      return this.lastProgress;
   }

   public operator fun component14(): Long {
      return this.lastUpdateTime;
   }

   public operator fun component15(): Int {
      return this.noProgressRetryCount;
   }

   public operator fun component2(): File {
      return this.dirPath;
   }

   public operator fun component3(): String? {
      return this.filename;
   }

   public operator fun component4(): Int {
      return this.level;
   }

   public operator fun component5(): String {
      return this.md5;
   }

   public operator fun component6(): DownloadTask {
      return this.task;
   }

   public operator fun component7(): DownloadState {
      return this.currentState;
   }

   public operator fun component8(): Boolean {
      return this.isHasBeenCallback;
   }

   public operator fun component9(): Boolean {
      return this.isFromPauseAll;
   }

   public fun copy(
      url: String,
      dirPath: File,
      filename: String?,
      level: Int,
      md5: String,
      task: DownloadTask,
      currentState: DownloadState,
      isHasBeenCallback: Boolean,
      isFromPauseAll: Boolean,
      downLoadListener: OnDownLoadListener?,
      timeoutMillis: Long,
      canDownloadCount: Int,
      lastProgress: Long,
      lastUpdateTime: Long,
      noProgressRetryCount: Int
   ): DownloadEntity {
      Intrinsics.g(var1, "url");
      Intrinsics.g(var2, "dirPath");
      Intrinsics.g(var5, "md5");
      Intrinsics.g(var6, "task");
      Intrinsics.g(var7, "currentState");
      return new DownloadEntity(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var13, var14, var16, var18);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadEntity) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.url, var1.url)) {
            return false;
         } else if (!Intrinsics.b(this.dirPath, var1.dirPath)) {
            return false;
         } else if (!Intrinsics.b(this.filename, var1.filename)) {
            return false;
         } else if (this.level != var1.level) {
            return false;
         } else if (!Intrinsics.b(this.md5, var1.md5)) {
            return false;
         } else if (!Intrinsics.b(this.task, var1.task)) {
            return false;
         } else if (this.currentState != var1.currentState) {
            return false;
         } else if (this.isHasBeenCallback != var1.isHasBeenCallback) {
            return false;
         } else if (this.isFromPauseAll != var1.isFromPauseAll) {
            return false;
         } else if (!Intrinsics.b(this.downLoadListener, var1.downLoadListener)) {
            return false;
         } else if (this.timeoutMillis != var1.timeoutMillis) {
            return false;
         } else if (this.canDownloadCount != var1.canDownloadCount) {
            return false;
         } else if (this.lastProgress != var1.lastProgress) {
            return false;
         } else if (this.lastUpdateTime != var1.lastUpdateTime) {
            return false;
         } else {
            return this.noProgressRetryCount == var1.noProgressRetryCount;
         }
      }
   }

   public override fun hashCode(): Int {
      var var7: Int = this.url.hashCode();
      var var6: Int = this.dirPath.hashCode();
      var var4: Int = 0;
      var var1: Int;
      if (this.filename == null) {
         var1 = 0;
      } else {
         var1 = this.filename.hashCode();
      }

      var var10: Int = this.level;
      var var9: Int = this.md5.hashCode();
      var var11: Int = this.task.hashCode();
      var var8: Int = this.currentState.hashCode();
      var var3: Byte = 1;
      var var2: Byte = this.isHasBeenCallback;
      if (this.isHasBeenCallback != 0) {
         var2 = 1;
      }

      if (this.isFromPauseAll == 0) {
         var3 = this.isFromPauseAll;
      }

      if (this.downLoadListener != null) {
         var4 = this.downLoadListener.hashCode();
      }

      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     ((((((var7 * 31 + var6) * 31 + var1) * 31 + var10) * 31 + var9) * 31 + var11) * 31 + var8)
                                                                           * 31
                                                                        + var2
                                                                  )
                                                                  * 31
                                                               + var3
                                                         )
                                                         * 31
                                                      + var4
                                                )
                                                * 31
                                             + c.a(this.timeoutMillis)
                                       )
                                       * 31
                                    + this.canDownloadCount
                              )
                              * 31
                           + c.a(this.lastProgress)
                     )
                     * 31
                  + c.a(this.lastUpdateTime)
            )
            * 31
         + this.noProgressRetryCount;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadEntity(url=");
      var1.append(this.url);
      var1.append(", dirPath=");
      var1.append(this.dirPath);
      var1.append(", filename=");
      var1.append(this.filename);
      var1.append(", level=");
      var1.append(this.level);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", task=");
      var1.append(this.task);
      var1.append(", currentState=");
      var1.append(this.currentState);
      var1.append(", isHasBeenCallback=");
      var1.append(this.isHasBeenCallback);
      var1.append(", isFromPauseAll=");
      var1.append(this.isFromPauseAll);
      var1.append(", downLoadListener=");
      var1.append(this.downLoadListener);
      var1.append(", timeoutMillis=");
      var1.append(this.timeoutMillis);
      var1.append(", canDownloadCount=");
      var1.append(this.canDownloadCount);
      var1.append(", lastProgress=");
      var1.append(this.lastProgress);
      var1.append(", lastUpdateTime=");
      var1.append(this.lastUpdateTime);
      var1.append(", noProgressRetryCount=");
      var1.append(this.noProgressRetryCount);
      var1.append(')');
      return var1.toString();
   }
}
