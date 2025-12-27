package com.tpln.deepread.adapter

import android.content.Context
import com.tpln.deepread.databinding.ChoiceResultItemImgBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceImageResultAdapter(context: Context, rootPath: String, isSingle: Boolean, list: List<String>?)
   : BaseRVSimpleAdapter<java.lang.String, ChoiceResultItemImgBinding> {
   @JvmStatic
   public int BGTYPE_BLUE = 2;
   @JvmStatic
   public int BGTYPE_NORMAL = 0;
   @JvmStatic
   public int BGTYPE_RED = 1;
   @JvmStatic
   public ChoiceImageResultAdapter.Companion Companion = new ChoiceImageResultAdapter.Companion(null);

   private final val isSingle: Boolean
   private final var itemAnswerList: List<String>
   private final var mContext: Context
   private final val rightX4: Int
   private final val rightX6: Int
   private final val rootPath: String
   private final var selectedList: List<String>


   private fun setChoiceBg(binding: ChoiceResultItemImgBinding, bgType: Int) {
   }

   public open fun bindOtherViewIfNeed(binding: ChoiceResultItemImgBinding, t: String, position: Int) {
   }

   public fun setAnswerList(itemAnswerList: List<String>?) {
   }

   public fun setSelectedList(selectedList: List<String>) {
   }

   companion object Companion private constructor() {
      public const val BGTYPE_BLUE: Int
      public const val BGTYPE_NORMAL: Int
      public const val BGTYPE_RED: Int

   }
}
