package com.tpln.core.share

import android.os.Bundle
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class AppInfo(appId: Int, routerPath: String?, data: Bundle?, extraJson: String?) : Serializable {
   public final var appId: Int
      internal set
   public final var data: Bundle?
      internal set
   public final var extraJson: String?
      internal set
   public final var routerPath: String?
      internal set

   fun AppInfo() {
      this(0, null, null, null, 15, null);
   }

   init {
      this.appId = var1;
      this.routerPath = var2;
      this.data = var3;
      this.extraJson = var4;
   }

   public operator fun component1(): Int {
      return this.appId;
   }

   public operator fun component2(): String? {
      return this.routerPath;
   }

   public operator fun component3(): Bundle? {
      return this.data;
   }

   public operator fun component4(): String? {
      return this.extraJson;
   }

   public fun copy(appId: Int, routerPath: String?, data: Bundle?, extraJson: String?): AppInfo {
      return new AppInfo(var1, var2, var3, var4);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is AppInfo) {
         return false;
      } else {
         var1 = var1;
         if (this.appId != var1.appId) {
            return false;
         } else if (!Intrinsics.b(this.routerPath, var1.routerPath)) {
            return false;
         } else if (!Intrinsics.b(this.data, var1.data)) {
            return false;
         } else {
            return Intrinsics.b(this.extraJson, var1.extraJson);
         }
      }
   }

   public override fun hashCode(): Int {
      var var3: Int = 0;
      var var1: Int;
      if (this.routerPath == null) {
         var1 = 0;
      } else {
         var1 = this.routerPath.hashCode();
      }

      var var2: Int;
      if (this.data == null) {
         var2 = 0;
      } else {
         var2 = this.data.hashCode();
      }

      if (this.extraJson != null) {
         var3 = this.extraJson.hashCode();
      }

      return ((this.appId * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("AppInfo(appId=");
      var1.append(this.appId);
      var1.append(", routerPath=");
      var1.append(this.routerPath);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(", extraJson=");
      var1.append(this.extraJson);
      var1.append(')');
      return var1.toString();
   }
}
