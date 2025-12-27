package com.tpln.deepread.view

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.view.View
import com.tpln.deepread.bean.ItemData
import java.util.ArrayList

class DrawLineView(context: Context?,
      leftDatas: ArrayList<ItemData>,
      rightDatas: ArrayList<ItemData>,
      itemHeightLeft: Float,
      itemHeightRight: Float,
      itemDividerHeight: Float,
      itemWidth: Float,
      leftOff: Float,
      rightOff: Float
   )
   : View {
   private final val itemDividerHeight: Float
   private final var itemHeightLeft: Float
   private final var itemHeightRight: Float
   private final val itemWidth: Float
   private final val leftDatas: ArrayList<ItemData>
   private final val leftOff: Float
   private final val paint: Paint
   private final val paintWidth: Int
   private final val rightDatas: ArrayList<ItemData>
   private final val rightOff: Float


   protected open fun onDraw(canvas: Canvas) {
   }

   public fun setPaintColor(color: Int) {
   }

   public fun setPaintWidth(width: Int) {
   }
}
