package com.tpln.deepread.utilsremote

import com.tpln.deepread.bean.KeyPointItemModel
import com.tpln.deepread.bean.KeyPointModel
import java.util.ArrayList

object KeyPointIndexUtil private constructor() {
   @JvmStatic
   public KeyPointIndexUtil INSTANCE = new KeyPointIndexUtil();


   public fun addData(list: ArrayList<KeyPointItemModel?>?, model: KeyPointItemModel?, startIndex: Int, endIndex: Int, color: Int) {
   }

   public fun removeCommonWords(list: ArrayList<String>?) {
   }

   public fun setKeyPoint(key: String, text: String, color: Int): KeyPointModel? {
      return null;
   }
}
