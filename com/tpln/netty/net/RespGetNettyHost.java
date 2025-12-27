package com.tpln.netty.net

import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

data class RespGetNettyHost(message: String?, timestamp: String?, data: List<Host>?) : Serializable {
   public final var data: List<Host>?
      internal set
   public final var message: String?
      internal set
   public final var timestamp: String?
      internal set

   init {
      this.message = var1;
      this.timestamp = var2;
      this.data = var3;
   }

   public operator fun component1(): String? {
      return this.message;
   }

   public operator fun component2(): String? {
      return this.timestamp;
   }

   public operator fun component3(): List<Host>? {
      return this.data;
   }

   public fun copy(message: String?, timestamp: String?, data: List<Host>?): RespGetNettyHost {
      return new RespGetNettyHost(var1, var2, var3);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is RespGetNettyHost) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.message, var1.message)) {
            return false;
         } else if (!Intrinsics.b(this.timestamp, var1.timestamp)) {
            return false;
         } else {
            return Intrinsics.b(this.data, var1.data);
         }
      }
   }

   public override fun hashCode(): Int {
      var var3: Int = 0;
      var var1: Int;
      if (this.message == null) {
         var1 = 0;
      } else {
         var1 = this.message.hashCode();
      }

      var var2: Int;
      if (this.timestamp == null) {
         var2 = 0;
      } else {
         var2 = this.timestamp.hashCode();
      }

      if (this.data != null) {
         var3 = this.data.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("RespGetNettyHost(message=");
      var1.append(this.message);
      var1.append(", timestamp=");
      var1.append(this.timestamp);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
