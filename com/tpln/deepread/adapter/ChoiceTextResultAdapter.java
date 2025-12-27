package com.tpln.deepread.adapter

import android.annotation.SuppressLint
import android.content.Context
import com.tpln.deepread.databinding.ChoiceResultItemTextBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceTextResultAdapter(context: Context, optionList: List<String>?, itemTextSize: Float)
   : BaseRVSimpleAdapter<java.lang.String, ChoiceResultItemTextBinding> {
   @JvmStatic
   public int COLORTYPE_BLUE = 2;
   @JvmStatic
   public int COLORTYPE_NORMAL = 0;
   @JvmStatic
   public int COLORTYPE_RED = 1;
   @JvmStatic
   public ChoiceTextResultAdapter.Companion Companion = new ChoiceTextResultAdapter.Companion(null);

   private final var itemAnswerList: List<String>
   private final val itemTextSize: Float
   private final var selectedList: List<String>


   private fun setFrameColors(binding: ChoiceResultItemTextBinding, colorType: Int) {
   }

   @SuppressLint(["SetTextI18n"])
   public open fun bindOtherViewIfNeed(binding: ChoiceResultItemTextBinding, t: String, position: Int) {
   }

   public fun setAnswerList(itemAnswerList: List<String>?) {
   }

   public fun setSelectedList(selectedList: List<String>) {
   }

   companion object Companion private constructor() {
      public const val COLORTYPE_BLUE: Int
      public const val COLORTYPE_NORMAL: Int
      public const val COLORTYPE_RED: Int

   }
}
