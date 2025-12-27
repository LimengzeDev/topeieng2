package com.tpln.preload

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class DownloadTaskExtraItem(downloadTaskExtraKey: String, downloadTaskExtraValue: String) : Serializable {
   public final val downloadTaskExtraKey: String
   public final var downloadTaskExtraValue: String
      internal set

   init {
      Intrinsics.g(var1, "downloadTaskExtraKey");
      Intrinsics.g(var2, "downloadTaskExtraValue");
      super();
      this.downloadTaskExtraKey = var1;
      this.downloadTaskExtraValue = var2;
   }

   public operator fun component1(): String {
      return this.downloadTaskExtraKey;
   }

   public operator fun component2(): String {
      return this.downloadTaskExtraValue;
   }

   public fun copy(downloadTaskExtraKey: String, downloadTaskExtraValue: String): DownloadTaskExtraItem {
      Intrinsics.g(var1, "downloadTaskExtraKey");
      Intrinsics.g(var2, "downloadTaskExtraValue");
      return new DownloadTaskExtraItem(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DownloadTaskExtraItem) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.downloadTaskExtraKey, var1.downloadTaskExtraKey)) {
            return false;
         } else {
            return Intrinsics.b(this.downloadTaskExtraValue, var1.downloadTaskExtraValue);
         }
      }
   }

   public override fun hashCode(): Int {
      return this.downloadTaskExtraKey.hashCode() * 31 + this.downloadTaskExtraValue.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DownloadTaskExtraItem(downloadTaskExtraKey=");
      var1.append(this.downloadTaskExtraKey);
      var1.append(", downloadTaskExtraValue=");
      var1.append(this.downloadTaskExtraValue);
      var1.append(')');
      return var1.toString();
   }
}
