package com.tpln.deepread.fill

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Paint.FontMetricsInt
import android.text.Spannable
import android.text.style.ReplacementSpan
import android.widget.TextView

class FillChoiceSpan(mLinePaint: Paint, textPaint: Paint, textWidth: Int, textSize: Float, lineSize: Int) : ReplacementSpan {
   public final var id: Int
      internal set
   private final val lineHeightSize: Int
   private final var lineWidthSize: Int
   private final val mLinePaint: Paint
   private final var mOnClick: com.tpln.deepread.fill.FillChoiceSpan.OnClickListener?
   public final var mText: String
      internal set
   private final val mTextPaint: Paint
   private final val textSize: Float
   private final val textWidth: Int


   public open fun draw(canvas: Canvas, text: CharSequence, start: Int, end: Int, x: Float, top: Int, y: Int, bottom: Int, paint: Paint) {
   }

   public open fun getSize(paint: Paint, text: CharSequence?, start: Int, end: Int, fm: FontMetricsInt?): Int {
      return 0;
   }

   public fun onClick(v: TextView?, buffer: Spannable?, isDown: Boolean, x: Int, y: Int, line: Int, off: Int) {
   }

   public fun setLineDrawColor(color: Int) {
   }

   public fun setOnClickListener(listener: com.tpln.deepread.fill.FillChoiceSpan.OnClickListener?) {
   }

   interface OnClickListener {
      public abstract fun OnClick(v: TextView?, id: Int, span: FillChoiceSpan?) {
      }
   }
}
