package com.tpln.module.personal.word.entry

data class Word(word: String, phAm: String?, phEn: String?, wordId: String?, wordMean: String?) {
   public final val phAm: String?
   public final val phEn: String?
   public final val word: String
   public final val wordId: String?
   public final val wordMean: String?


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String? {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public operator fun component4(): String? {
      return null;
   }

   public operator fun component5(): String? {
      return null;
   }

   public fun copy(word: String, phAm: String?, phEn: String?, wordId: String?, wordMean: String?): Word {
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
