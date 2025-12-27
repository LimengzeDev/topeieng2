package com.tpln.deepread.bean

data class BookState(bookId: String, bookName: String, state: Int, progress: Int) {
   public final val bookId: String
   public final val bookName: String
   public final val progress: Int
   public final val state: Int


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): Int {
      return 0;
   }

   public operator fun component4(): Int {
      return 0;
   }

   public fun copy(bookId: String, bookName: String, state: Int, progress: Int): BookState {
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
