package com.tpln.dub.view

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class CustomLoadingView(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : View {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val backgroundPaint: Paint
   private final val circlePaint: Paint
   private final var isShowing: Boolean
   private final var progress: Float
   private final val progressPaint: Paint
   public final val textPaint: Paint



   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun dismiss() {
   }

   protected open fun onDetachedFromWindow() {
   }

   protected open fun onDraw(canvas: Canvas) {
   }

   public fun setProgress(progress: Float) {
   }

   public fun show() {
   }
}
