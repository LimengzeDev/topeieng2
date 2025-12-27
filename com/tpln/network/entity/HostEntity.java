package com.tpln.network.entity

import kotlin.jvm.internal.Intrinsics

data class HostEntity(host: String, suffix: String) {
   public final val host: String
   public final val suffix: String

   init {
      Intrinsics.g(var1, "host");
      Intrinsics.g(var2, "suffix");
      super();
      this.host = var1;
      this.suffix = var2;
   }

   public operator fun component1(): String {
      return this.host;
   }

   public operator fun component2(): String {
      return this.suffix;
   }

   public fun copy(host: String, suffix: String): HostEntity {
      Intrinsics.g(var1, "host");
      Intrinsics.g(var2, "suffix");
      return new HostEntity(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is HostEntity) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.host, var1.host)) {
            return false;
         } else {
            return Intrinsics.b(this.suffix, var1.suffix);
         }
      }
   }

   public override fun hashCode(): Int {
      return this.host.hashCode() * 31 + this.suffix.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("HostEntity(host=");
      var1.append(this.host);
      var1.append(", suffix=");
      var1.append(this.suffix);
      var1.append(')');
      return var1.toString();
   }
}
