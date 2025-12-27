package com.tpln.dub.book.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Typeface
import android.view.View
import android.widget.ListView

class StudyCenterListViewAdapter(context: Context,
      list: List<Map<String?, Any?>?>?,
      imageType: String,
      longClickListener: com.tpln.dub.book.adapter.StudyCenterListViewAdapter.GetLongClickListener
   )
   : BasicListAdapter<java.util.Map<java.lang.String, ? extends Object>> {
   private final var currentColor: Int
   private final var currentEnd: Int
   private final var currentPosition: Int
   private final var currentStart: Int
   private final var imageH: String?
   private final var imageW: String?
   private final var isMiddleShow: Boolean
   private final var kEight: Int
   private final var longClickListener: com.tpln.dub.book.adapter.StudyCenterListViewAdapter.GetLongClickListener
   private final val typeface: Typeface


   @JvmStatic
   fun `fillData$lambda-0`(var0: StudyCenterListViewAdapter, var1: View): Boolean {
      return false;
   }

   private fun updateSingleRow(listView: ListView?, id: Int?) {
   }

   @SuppressLint(["RtlHardcoded"])
   protected open fun fillData(baseHolder: BaseHolder?, item: Map<String?, Any?>?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   public fun notifyChange(start1: Int, end1: Int, position: Int?, color: Int, lv: ListView?) {
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun setMiddleShow(isMiddleShow: Boolean) {
   }

   interface GetLongClickListener {
      public abstract fun allSentence(allstr: String?) {
      }
   }
}
