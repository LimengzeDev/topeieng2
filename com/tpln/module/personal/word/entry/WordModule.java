package com.tpln.module.personal.word.entry

data class WordModule(module: Int, collectWordCount: Int, wordList: MutableList<String>) {
   public final val collectWordCount: Int
   public final val module: Int
   public final val wordList: MutableList<String>


   public operator fun component1(): Int {
      return 0;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): MutableList<String> {
      return null;
   }

   public fun copy(module: Int, collectWordCount: Int, wordList: MutableList<String>): WordModule {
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
