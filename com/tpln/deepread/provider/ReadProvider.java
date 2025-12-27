package com.tpln.deepread.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface ReadProvider : IProvider {
   @JvmStatic
   ReadProvider.Companion Companion = ReadProvider.Companion.$$INSTANCE;
   @JvmStatic
   java.lang.String ISFAVORITE = "isFavorite";
   @JvmStatic
   java.lang.String ISHIDDENBAR = "deep_read_hide_bar";
   @JvmStatic
   java.lang.String READBOOKPATH = "bookPath";
   @JvmStatic
   java.lang.String READENDINDEX = "endSentenceIndex";
   @JvmStatic
   java.lang.String READSTARTINDEX = "startSentenceIndex";
   @JvmStatic
   java.lang.String READSTARTINDEX_NUM = "startIndex";

   public abstract fun extensiveReadEnd() {
   }

   public abstract fun updateExtensiveSentenceRead(currentSentenceIndex: Int) {
   }

   companion object Companion private constructor() {
      @JvmStatic
      ReadProvider.Companion $$INSTANCE = new ReadProvider.Companion();

      public const val ISFAVORITE: String = "isFavorite"
      public const val ISHIDDENBAR: String = "deep_read_hide_bar"
      public const val READBOOKPATH: String = "bookPath"
      public const val READENDINDEX: String = "endSentenceIndex"
      public const val READSTARTINDEX: String = "startSentenceIndex"
      public const val READSTARTINDEX_NUM: String = "startIndex"

   }
}
