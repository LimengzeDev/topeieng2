package com.tpln.deepread.manager

import com.tpln.deepread.bean.StateAnswer
import kotlin.jvm.internal.Intrinsics

class DrMemoryCache {
   @JvmStatic
   public DrMemoryCache.Companion Companion = new DrMemoryCache.Companion(null);
   @JvmStatic
   private java.lang.String TAG;

   @JvmStatic
   fun {
      var var0: java.lang.String = DrMemoryCache.class.getSimpleName();
      Intrinsics.f(var0, "DrMemoryCache::class.java.simpleName");
      TAG = var0;
   }


   private fun updateMemoryState(keyMemory: String, stateAnswer: StateAnswer?, bookID: String, videoTotalDuration: Int): Boolean {
      return false;
   }

   public fun updateMemoryBookID(keyMemory: String, bookID: String) {
   }

   public fun updateMemoryStartTime(keyMemory: String, startTime: Int, lastProgress: Int) {
   }

   public fun updateMemoryStateAnswer(keyMemory: String, stateAnswer: StateAnswer?): Boolean {
      return false;
   }

   public fun updateMemoryVideoTotalDuration(keyMemory: String, videoTotalDuration: Int) {
   }

   companion object Companion private constructor() {
      private final val TAG: String
      public final val instance: DrMemoryCache
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public DrMemoryCache.Holder INSTANCE = new DrMemoryCache.Holder();
      @JvmStatic
      private DrMemoryCache INSTANCE$1 = new DrMemoryCache();

      public final var INSTANCE: DrMemoryCache
         internal set

   }
}
