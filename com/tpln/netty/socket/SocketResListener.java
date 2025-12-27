package com.tpln.netty.socket

import kotlin.jvm.internal.Intrinsics

abstract class SocketResListener {
   public final var mAddTime: Long
      internal set
   private final val mOnce: Boolean
   public final val mTag: Long
   private final val mUrl: String

   open fun SocketResListener(var1: java.lang.String, var2: Long, var4: Boolean) {
      Intrinsics.g(var1, "url");
      super();
      this.mUrl = var1;
      this.mOnce = var4;
      this.mTag = var2;
   }

   public fun getOnce(): Boolean {
      return this.mOnce;
   }

   public fun getUrl(): String {
      return this.mUrl;
   }

   public abstract fun onResponse(code: Int, data: ByteArray?) {
   }
}
