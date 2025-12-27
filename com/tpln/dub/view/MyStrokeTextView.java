package com.tpln.dub.view

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup.LayoutParams
import android.widget.TextView
import android.widget.TextView.BufferType
import androidx.appcompat.widget.AppCompatTextView

class MyStrokeTextView : AppCompatTextView {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var color: Int
      internal set
   public final var currText: CharSequence?
      internal set
   public final var end: Int
      internal set
   public final var isColorText: Boolean
      internal set
   private final var mOutTextView: TextView?
   private final var mStrokeColor: Int
   private final var mStrokeWidth: Float
   public final var start: Int
      internal set




   private fun init(context: Context, attrs: AttributeSet?) {
   }

   @SuppressLint(["CustomViewStyleable"])
   private fun initAttribute(context: Context, attrs: AttributeSet?) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected open fun onDraw(canvas: Canvas) {
   }

   protected open fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
   }

   protected open fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
   }

   public fun setAllText(text: CharSequence?) {
   }

   public fun setColorText(text: CharSequence?, color: Int, start: Int, end: Int) {
   }

   public open fun setGravity(gravity: Int) {
   }

   public open fun setLayoutParams(params: LayoutParams) {
   }

   public open fun setMinimumWidth(minWidth: Int) {
   }

   public fun setNormalText(text: CharSequence?) {
   }

   public fun setText(isColorText: Boolean, text: CharSequence?, type: BufferType?, color: Int, start: Int, end: Int) {
   }

   public open fun setTextSize(size: Float) {
   }

   public open fun setVisibility(visibility: Int) {
   }
}
