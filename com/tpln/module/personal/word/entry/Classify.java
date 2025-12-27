package com.tpln.module.personal.word.entry

data class Classify(classesName: String?, classesSort: Int, iconUrl: String?, wordList: MutableList<Word>) {
   public final val classesName: String?
   public final val classesSort: Int
   public final val iconUrl: String?
   public final val wordList: MutableList<Word>


   public operator fun component1(): String? {
      return null;
   }

   public operator fun component2(): Int {
      return 0;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): MutableList<Word> {
      return null;
   }

   public fun copy(classesName: String?, classesSort: Int, iconUrl: String?, wordList: MutableList<Word>): Classify {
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
