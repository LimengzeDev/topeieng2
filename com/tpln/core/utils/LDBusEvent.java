package com.tpln.core.utils

import kotlin.jvm.internal.Intrinsics

data class LDBusEvent<T>(key: String, type: Class<Any>?, data: Any?) {
   public final var data: Any?
      internal set
   public final val key: String
   public final val type: Class<Any>?

   init {
      Intrinsics.g(var1, "key");
      super();
      this.key = var1;
      this.type = var2;
      this.data = var3;
   }

   public operator fun component1(): String {
      return this.key;
   }

   public operator fun component2(): Class<Any>? {
      return this.type;
   }

   public operator fun component3(): Any? {
      return this.data;
   }

   public fun copy(key: String, type: Class<Any>?, data: Any?): LDBusEvent<Any> {
      Intrinsics.g(var1, "key");
      return new LDBusEvent<>(var1, var2, var3);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is LDBusEvent) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.key, var1.key)) {
            return false;
         } else if (!Intrinsics.b(this.type, var1.type)) {
            return false;
         } else {
            return Intrinsics.b(this.data, var1.data);
         }
      }
   }

   public override fun hashCode(): Int {
      var var3: Int = this.key.hashCode();
      var var2: Int = 0;
      var var1: Int;
      if (this.type == null) {
         var1 = 0;
      } else {
         var1 = this.type.hashCode();
      }

      if (this.data != null) {
         var2 = this.data.hashCode();
      }

      return (var3 * 31 + var1) * 31 + var2;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("LDBusEvent(key=");
      var1.append(this.key);
      var1.append(", type=");
      var1.append(this.type);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
