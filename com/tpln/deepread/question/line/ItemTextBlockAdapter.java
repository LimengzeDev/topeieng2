package com.tpln.deepread.question.line

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.ItemData
import java.util.ArrayList

class ItemTextBlockAdapter(context: Context,
      datasLeft: ArrayList<ItemData>,
      datasRight: ArrayList<ItemData>,
      type: Int,
      isRandomColor: Boolean,
      itemSelectColor: Int,
      itemBackgroundDrawable: Drawable?,
      itemSelectingColor: Int,
      isWithPicture: Boolean
   )
   : BaseAdapter {
   private final val context: Context
   private final val datasLeft: ArrayList<ItemData>
   private final val datasRight: ArrayList<ItemData>
   private final val isRandomColor: Boolean
   private final val isWithPictrue: Boolean
   private final val itemBackgroundDrawable: Drawable?
   private final val itemSelectColor: Int
   private final val itemSelectingColor: Int
   private final var listener: com.tpln.deepread.question.line.ItemTextBlockAdapter.onLineListener?
   private final val type: Int


   @SensorsDataInstrumented
   @JvmStatic
   fun `getView$lambda-0`(var0: ItemTextBlockAdapter, var1: Int, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `getView$lambda-1`(var0: ItemTextBlockAdapter, var1: Int, var2: View) {
   }

   private fun setData(holder: com.tpln.deepread.question.line.ItemTextBlockAdapter.Holder?, data: ItemData) {
   }

   public open fun getCount(): Int {
      return 0;
   }

   public open fun getItem(position: Int): Any {
      return null;
   }

   public open fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public open fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
      return null;
   }

   public fun setOnLineListener(listener: com.tpln.deepread.question.line.ItemTextBlockAdapter.onLineListener?) {
   }

   internal inner class Holder {
      ItemTextBlockAdapter this$0;

      public final var block: TextView?
         internal set

   }

   interface onLineListener {
      public abstract fun onLine() {
      }
   }
}
