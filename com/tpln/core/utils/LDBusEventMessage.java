package com.tpln.core.utils

import androidx.lifecycle.MutableLiveData
import kotlin.jvm.internal.Intrinsics

data class LDBusEventMessage<T>(observer: MutableLiveData<Any>, data: Any?) {
   public final var data: Any?
      internal set
   public final val observer: MutableLiveData<Any>

   init {
      Intrinsics.g(var1, "observer");
      super();
      this.observer = var1;
      this.data = var2;
   }

   public operator fun component1(): MutableLiveData<Any> {
      return this.observer;
   }

   public operator fun component2(): Any? {
      return this.data;
   }

   public fun copy(observer: MutableLiveData<Any>, data: Any?): LDBusEventMessage<Any> {
      Intrinsics.g(var1, "observer");
      return new LDBusEventMessage<>(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is LDBusEventMessage) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.b(this.observer, var1.observer)) {
            return false;
         } else {
            return Intrinsics.b(this.data, var1.data);
         }
      }
   }

   public override fun hashCode(): Int {
      var var2: Int = this.observer.hashCode();
      var var1: Int;
      if (this.data == null) {
         var1 = 0;
      } else {
         var1 = this.data.hashCode();
      }

      return var2 * 31 + var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("LDBusEventMessage(observer=");
      var1.append(this.observer);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(')');
      return var1.toString();
   }
}
