package com.tpln.verification.widget

import android.content.Context
import android.text.TextPaint
import android.text.style.ClickableSpan
import android.util.AttributeSet
import android.view.View
import android.widget.TextView.BufferType
import androidx.appcompat.widget.AppCompatTextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class DiyStyleTextView : AppCompatTextView {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var color: Int
   private final var colorRegex: String
   private final val indexArr: MutableList<Int>
   private final val strArr: MutableList<String>



   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun setColorRegex(colorRegex: String, color: Int): DiyStyleTextView {
      return null;
   }

   public open fun setText(text: CharSequence, type: BufferType) {
   }

   public fun setTextStyle(text: CharSequence, flag: Boolean): CharSequence? {
      return null;
   }

   private inner class TextViewClickSpan internal constructor(clickText: String) : ClickableSpan {
      DiyStyleTextView this$0;

      private final val clickText: String


      @SensorsDataInstrumented
      public open fun onClick(widget: View) {
      }

      public open fun updateDrawState(ds: TextPaint) {
      }
   }
}
