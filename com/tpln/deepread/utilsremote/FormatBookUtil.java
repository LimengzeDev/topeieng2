package com.tpln.deepread.utilsremote

import java.util.ArrayList
import java.util.LinkedHashMap

object FormatBookUtil private constructor() {
   @JvmStatic
   public FormatBookUtil INSTANCE = new FormatBookUtil();


   private fun getImagePath(iIdx: Int, bookPath: String): String? {
      return null;
   }

   public fun FormatBook(
      bookContentList: MutableList<MutableMap<String, String?>>?,
      bookList: ArrayList<String?>?,
      displayContentList: MutableList<MutableMap<String, Any?>>?,
      isMiddleShow: Boolean,
      assetName: String?,
      bookPath: String
   ): LinkedHashMap<*, *>? {
      return null;
   }

   public fun getDisplayContentBook(contentList: MutableList<MutableMap<String, String?>>, bookPath: String, currentSentence: Int, endSentenceIndex: Int): MutableList<
         MutableMap<String, Any?>
      > {
      return null;
   }

   public fun getVoicePath(iIdx: Int, bookPath: String): String? {
      return null;
   }
}
