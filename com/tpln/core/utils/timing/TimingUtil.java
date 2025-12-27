package com.tpln.core.utils.timing

import android.os.Handler
import java.util.concurrent.atomic.AtomicLong

open class TimingUtil {
   private final val atomicLong: AtomicLong
   private final var mCancelled: Boolean
   private final val mHandler: Handler
   private final val msgType: Int


   private fun looper() {
   }

   @JvmStatic
   fun `looper$lambda-0`(var0: TimingUtil) {
   }

   private fun plus() {
   }

   public fun cancel() {
   }

   public open fun getDuration(): Long {
      return 0L;
   }

   public open fun reset() {
   }

   public open fun start() {
   }
}
