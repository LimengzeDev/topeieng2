package com.tpln.core.utils.download

import kotlin.jvm.internal.Intrinsics

data class DownloadInfo(taskId: String?, path: String?, url: String?, tag: Any?) {
   public final val path: String?
   public final val tag: Any?
   public final val taskId: String?
   public final val url: String?

   fun DownloadInfo() {
      this(null, null, null, null, 15, null);
   }

   init {
      this.taskId = var1;
      this.path = var2;
      this.url = var3;
      this.tag = var4;
   }

   public operator fun component1(): String? {
      return this.taskId;
   }

   public operator fun component2(): String? {
      return this.path;
   }

   public operator fun component3(): String? {
      return this.url;
   }

   public operator fun component4(): Any? {
      return this.tag;
   }

   public fun copy(taskId: String?, path: String?, url: String?, tag: Any?): DownloadInfo {
      return new DownloadInfo(var1, var2, var3, var4);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadInfo) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.taskId, var1.taskId)) {
            return false;
         } else if (!Intrinsics.b(this.path, var1.path)) {
            return false;
         } else if (!Intrinsics.b(this.url, var1.url)) {
            return false;
         } else {
            return Intrinsics.b(this.tag, var1.tag);
         }
      }
   }

   public override fun hashCode(): Int {
      var var4: Int = 0;
      var var1: Int;
      if (this.taskId == null) {
         var1 = 0;
      } else {
         var1 = this.taskId.hashCode();
      }

      var var2: Int;
      if (this.path == null) {
         var2 = 0;
      } else {
         var2 = this.path.hashCode();
      }

      var var3: Int;
      if (this.url == null) {
         var3 = 0;
      } else {
         var3 = this.url.hashCode();
      }

      if (this.tag != null) {
         var4 = this.tag.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadInfo(taskId=");
      var1.append(this.taskId);
      var1.append(", path=");
      var1.append(this.path);
      var1.append(", url=");
      var1.append(this.url);
      var1.append(", tag=");
      var1.append(this.tag);
      var1.append(')');
      return var1.toString();
   }
}
