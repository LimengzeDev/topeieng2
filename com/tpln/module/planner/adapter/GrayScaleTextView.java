package com.tpln.module.planner.adapter

import android.content.Context
import android.graphics.ColorMatrixColorFilter
import android.util.AttributeSet
import android.view.View
import androidx.appcompat.widget.AppCompatTextView

class GrayScaleTextView @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : AppCompatTextView {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val grayScaleColorFilter: ColorMatrixColorFilter
   private final var isGrayScaleEnabled: Boolean

   @JvmOverloads
   fun GrayScaleTextView(var1: Context) {
   }

   @JvmOverloads
   fun GrayScaleTextView(var1: Context, var2: AttributeSet?) {
   }


   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun setGrayScaleEnabled(enabled: Boolean) {
   }
}
