package com.tpln.crashlib.bandage.entity

import kotlin.jvm.internal.Intrinsics

data class CrashClassBean(className: String, clearCache: Boolean, cachePath: String, closePage: Boolean, toastContent: String, id: String) {
   public final val cachePath: String
   public final val className: String
   public final val clearCache: Boolean
   public final var closePage: Boolean
      internal set
   public final val id: String
   public final val toastContent: String

   fun CrashClassBean() {
      this(null, false, null, false, null, null, 63, null);
   }

   init {
      Intrinsics.g(var1, "className");
      Intrinsics.g(var3, "cachePath");
      Intrinsics.g(var5, "toastContent");
      Intrinsics.g(var6, "id");
      super();
      this.className = var1;
      this.clearCache = var2;
      this.cachePath = var3;
      this.closePage = var4;
      this.toastContent = var5;
      this.id = var6;
   }

   public operator fun component1(): String {
      return this.className;
   }

   public operator fun component2(): Boolean {
      return this.clearCache;
   }

   public operator fun component3(): String {
      return this.cachePath;
   }

   public operator fun component4(): Boolean {
      return this.closePage;
   }

   public operator fun component5(): String {
      return this.toastContent;
   }

   public operator fun component6(): String {
      return this.id;
   }

   public fun copy(className: String, clearCache: Boolean, cachePath: String, closePage: Boolean, toastContent: String, id: String): CrashClassBean {
      Intrinsics.g(var1, "className");
      Intrinsics.g(var3, "cachePath");
      Intrinsics.g(var5, "toastContent");
      Intrinsics.g(var6, "id");
      return new CrashClassBean(var1, var2, var3, var4, var5, var6);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is CrashClassBean) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.className, var1.className)) {
            return false;
         } else if (this.clearCache != var1.clearCache) {
            return false;
         } else if (!Intrinsics.b(this.cachePath, var1.cachePath)) {
            return false;
         } else if (this.closePage != var1.closePage) {
            return false;
         } else if (!Intrinsics.b(this.toastContent, var1.toastContent)) {
            return false;
         } else {
            return Intrinsics.b(this.id, var1.id);
         }
      }
   }

   public override fun hashCode(): Int {
      var var4: Int = this.className.hashCode();
      var var2: Byte = 1;
      var var1: Byte = this.clearCache;
      if (this.clearCache != 0) {
         var1 = 1;
      }

      var var5: Int = this.cachePath.hashCode();
      if (this.closePage == 0) {
         var2 = this.closePage;
      }

      return ((((var4 * 31 + var1) * 31 + var5) * 31 + var2) * 31 + this.toastContent.hashCode()) * 31 + this.id.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("CrashClassBean(className=");
      var1.append(this.className);
      var1.append(", clearCache=");
      var1.append(this.clearCache);
      var1.append(", cachePath=");
      var1.append(this.cachePath);
      var1.append(", closePage=");
      var1.append(this.closePage);
      var1.append(", toastContent=");
      var1.append(this.toastContent);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(')');
      return var1.toString();
   }
}
