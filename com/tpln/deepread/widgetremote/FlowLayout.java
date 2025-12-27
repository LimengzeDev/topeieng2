package com.tpln.deepread.widgetremote

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams

open class FlowLayout @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyle: Int) : ViewGroup {
   @JvmStatic
   private int CENTER = 0;
   @JvmStatic
   public FlowLayout.Companion Companion = new FlowLayout.Companion(null);
   @JvmStatic
   private int LEFT = -1;
   @JvmStatic
   private int RIGHT = 1;
   @JvmStatic
   private java.lang.String TAG = "FlowLayout";

   private final var lineViews: MutableList<View?>
   protected final var mAllViews: MutableList<MutableList<View?>>
      internal set
   private final var mGravity: Int
   protected final var mLineHeight: MutableList<Int>
      internal set
   protected final var mLineWidth: MutableList<Int>
      internal set

   @JvmOverloads
   open fun FlowLayout(var1: Context) {
   }

   @JvmOverloads
   open fun FlowLayout(var1: Context, var2: AttributeSet?) {
   }


   protected open fun generateDefaultLayoutParams(): LayoutParams {
      return null;
   }

   public open fun generateLayoutParams(attrs: AttributeSet): LayoutParams {
      return null;
   }

   protected open fun generateLayoutParams(p: LayoutParams): LayoutParams {
      return null;
   }

   protected open fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
   }

   protected open fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
   }

   companion object Companion private constructor() {
      private const val CENTER: Int
      private const val LEFT: Int
      private const val RIGHT: Int
      private const val TAG: String

   }
}
