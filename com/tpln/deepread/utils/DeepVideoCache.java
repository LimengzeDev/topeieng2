package com.tpln.deepread.utils

data class DeepVideoCache(allCache: MutableMap<String, MutableMap<String, Pair<Int, Int>>>) {
   public final var allCache: MutableMap<String, MutableMap<String, Pair<Int, Int>>>
      internal set


   public operator fun component1(): MutableMap<String, MutableMap<String, Pair<Int, Int>>> {
      return null;
   }

   public fun copy(allCache: MutableMap<String, MutableMap<String, Pair<Int, Int>>>): DeepVideoCache {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
