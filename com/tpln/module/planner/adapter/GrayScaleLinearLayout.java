package com.tpln.module.planner.adapter

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import android.widget.LinearLayout

class GrayScaleLinearLayout @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : LinearLayout {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val grayScalePaint: Paint
   private final var isGrayScaleEnabled: Boolean

   @JvmOverloads
   fun GrayScaleLinearLayout(var1: Context) {
   }

   @JvmOverloads
   fun GrayScaleLinearLayout(var1: Context, var2: AttributeSet?) {
   }


   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected open fun dispatchDraw(canvas: Canvas) {
   }

   public fun setGrayScaleEnabled(enabled: Boolean) {
   }
}
