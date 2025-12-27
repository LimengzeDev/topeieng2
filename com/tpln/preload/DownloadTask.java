package com.tpln.preload

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class DownloadTask(downloadTaskAction: String, downloadTaskExtras: List<DownloadTaskExtraItem>) : Serializable {
   public final val downloadTaskAction: String
   public final val downloadTaskExtras: List<DownloadTaskExtraItem>

   init {
      Intrinsics.g(var1, "downloadTaskAction");
      Intrinsics.g(var2, "downloadTaskExtras");
      super();
      this.downloadTaskAction = var1;
      this.downloadTaskExtras = var2;
   }

   public operator fun component1(): String {
      return this.downloadTaskAction;
   }

   public operator fun component2(): List<DownloadTaskExtraItem> {
      return this.downloadTaskExtras;
   }

   public fun copy(downloadTaskAction: String, downloadTaskExtras: List<DownloadTaskExtraItem>): DownloadTask {
      Intrinsics.g(var1, "downloadTaskAction");
      Intrinsics.g(var2, "downloadTaskExtras");
      return new DownloadTask(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadTask) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.downloadTaskAction, var1.downloadTaskAction)) {
            return false;
         } else {
            return Intrinsics.b(this.downloadTaskExtras, var1.downloadTaskExtras);
         }
      }
   }

   public override fun hashCode(): Int {
      return this.downloadTaskAction.hashCode() * 31 + this.downloadTaskExtras.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadTask(downloadTaskAction=");
      var1.append(this.downloadTaskAction);
      var1.append(", downloadTaskExtras=");
      var1.append(this.downloadTaskExtras);
      var1.append(')');
      return var1.toString();
   }
}
