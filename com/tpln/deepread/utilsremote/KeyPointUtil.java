package com.tpln.deepread.utilsremote

import com.tpln.deepread.bean.KeyPointItemModel
import com.tpln.deepread.bean.KeyPointModel
import java.util.ArrayList

object KeyPointUtil private constructor() {
   @JvmStatic
   public KeyPointUtil INSTANCE = new KeyPointUtil();


   private fun chkChunkIsNoncontinue(phrase: String): Boolean {
      return false;
   }

   private fun chkSpecialChar(start: Int, end: Int, subString: String, sentence: String): Boolean {
      return false;
   }

   private fun findLastPoint(a: String, oldChunk: String, end: Int): Int {
      return 0;
   }

   private fun findStartPoint(a: String, oldChunk: String, start: Int): Int {
      return 0;
   }

   private fun replace(phrase: String): String {
      return null;
   }

   public fun addData(list: ArrayList<KeyPointItemModel?>?, model: KeyPointItemModel?, startIndex: Int, endIndex: Int, color: Int): ArrayList<
         KeyPointItemModel?
      >? {
      return null;
   }

   public fun getPositionList(sentence: String, chunks: List<String>): Map<String, MutableList<Map<String, Int>>?> {
      return null;
   }

   public fun rinseChunk(chunkList: List<String>): Map<String, String> {
      return null;
   }

   public fun setKeyPoint(positionList: ArrayList<KeyPointModel?>, text: String, key: ArrayList<String>, color: Int): ArrayList<KeyPointModel?> {
      return null;
   }
}
