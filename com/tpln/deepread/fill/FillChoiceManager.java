package com.tpln.deepread.fill

import android.text.method.LinkMovementMethod
import android.widget.TextView

class FillChoiceManager(mTextView: TextView, mOnFillBlankClickListener: com.tpln.deepread.fill.FillChoiceManager.OnFillBlankClickListener?) {
   @JvmStatic
   public FillChoiceManager.Companion Companion = new FillChoiceManager.Companion(null);
   @JvmStatic
   private java.lang.String FILL_TAG = "&nbsp;<fill_choice>&nbsp;";
   @JvmStatic
   private java.lang.String FILL_TAG_NAME = "fill_choice";

   public final val answer: String
      public final get() {
         return null;
      }

   public final val checkedReplaceSpan: FillChoiceSpan?
      public final get() {
         return null;
      }

   private final val lineSelect: Int
   private final val lineSize: Int
   private final val lineUnSelect: Int
   private final var mCheckedSpan: FillChoiceSpan?
   private final val mLinkMovementMethod: LinkMovementMethod
   private final val mOnFillBlankClickListener: com.tpln.deepread.fill.FillChoiceManager.OnFillBlankClickListener?
   private final val mSpans: MutableList<FillChoiceSpan>
   private final val mTextView: TextView
   public final val spanSize: Int
      public final get() {
         return 0;
      }

   private final val textColor: Int
   private final val textSize: Float


   public fun clearAllSelect() {
   }

   public fun clearCurrentCheckedSpan() {
   }

   public fun clearFillChoice() {
   }

   public fun init(fillTag: String, textContent: String, lineWidth: Int) {
   }

   public fun setCheckedSpan(index: Int) {
   }

   public fun setCurrentChecked(isChecked: Boolean) {
   }

   public fun setSpanChecked(position: Int): Boolean {
      return false;
   }

   companion object Companion private constructor() {
      private const val FILL_TAG: String
      private const val FILL_TAG_NAME: String

   }

   interface OnFillBlankClickListener {
      public abstract fun onClick(fillChoiceManager: FillChoiceManager?, v: TextView?, id: Int, span: FillChoiceSpan?) {
      }
   }
}
