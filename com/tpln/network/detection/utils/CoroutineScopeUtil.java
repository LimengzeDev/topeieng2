package com.tpln.network.detection.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.JobKt

object CoroutineScopeUtil private constructor() {
   @JvmStatic
   public CoroutineScopeUtil INSTANCE = new CoroutineScopeUtil();

   private final val mScope: CoroutineScope = CoroutineScopeKt.a(Dispatchers.c().plus(JobKt.b(null, 1, null)))


   @JvmStatic
   public fun cancel() {
   }

   @JvmStatic
   public fun launchIO(callback: () -> Boolean) {
   }

   @JvmStatic
   public fun launchMain(callback: () -> Boolean) {
   }
}
