package com.tpln.deepread.view

import android.content.Context
import android.graphics.drawable.Drawable
import android.util.AttributeSet
import android.widget.BaseAdapter
import android.widget.LinearLayout
import com.tpln.deepread.bean.ItemData
import com.tpln.deepread.question.line.OnLineMatchListener
import java.util.ArrayList

class LineView(context: Context, attrs: AttributeSet?) : LinearLayout {
   @JvmStatic
   public LineView.Companion Companion = new LineView.Companion(null);
   @JvmStatic
   public int TYPE_ALL_IMAGE = 1;
   @JvmStatic
   public int TYPE_ALL_TEXT = 2;
   @JvmStatic
   public int TYPE_IMAGE_TEXT = 3;
   @JvmStatic
   public int TYPE_TEXT_IMAGE = 4;

   private final var adapterLeft: BaseAdapter?
   private final var adapterRight: BaseAdapter?
   private final var datasLeft: ArrayList<ItemData>?
   private final var datasRight: ArrayList<ItemData>?
   private final var isRandomColor: Boolean
   private final var isRight: Boolean
   private final var isWithPicture: Boolean
   private final val itemBackgroundDrawable: Drawable?
   private final var itemDividerHeight: Float
   private final val itemSelectBackgroundColor: Int
   private final val itemSelectingColor: Int
   private final var itemType: Int
   private final val lineColor: Int
   private final val lineMatchDatas: Unit
      private final get() {
         return null;
      }

   private final val linePadding: Float
   private final var lineView: DrawLineView?
   private final var listener: OnLineMatchListener?
   private final var mCenterWidth: Float
   private final var mLeftWidth: Float
   private final var mRightWidth: Float


   private fun createLeftListView(context: Context) {
   }

   private fun createMiddleView(context: Context) {
   }

   private fun createRightListView(context: Context) {
   }

   public fun fresh() {
   }

   public fun initViews(context: Context) {
   }

   public fun setDatas(datasLeft: ArrayList<ItemData>, datasRight: ArrayList<ItemData>, type: Int, isWithPicture: Boolean) {
   }

   public fun setOnLineMatchListener(listener: OnLineMatchListener?) {
   }

   companion object Companion private constructor() {
      public const val TYPE_ALL_IMAGE: Int
      public const val TYPE_ALL_TEXT: Int
      public const val TYPE_IMAGE_TEXT: Int
      public const val TYPE_TEXT_IMAGE: Int

   }
}
