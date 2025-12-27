package com.tpln.deepread.utils

class DeepReadCache {
   @JvmStatic
   public DeepReadCache.Companion Companion = new DeepReadCache.Companion(null);

   public final val currentSentenceIndex: Int
      public final get() {
         return 0;
      }

   private final var keySentence: String?


   public fun clearCurrentSentence() {
   }

   public fun setCurrentSentenceIndex(key: String, currentSentenceIndex: Int) {
   }

   companion object Companion private constructor() {
      public final val instance: DeepReadCache
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public DeepReadCache.Holder INSTANCE = new DeepReadCache.Holder();
      @JvmStatic
      private DeepReadCache INSTANCE$1 = new DeepReadCache();

      public final var INSTANCE: DeepReadCache
         internal set

   }
}
