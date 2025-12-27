package com.tpln.deepread.adapter

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.tpln.deepread.bean.DrRegularData

class DrOptionRegularAdapter(list: List<DrRegularData>?) : BaseAdapter {
   @JvmStatic
   public DrOptionRegularAdapter.Companion Companion = new DrOptionRegularAdapter.Companion(null);
   @JvmStatic
   private int VIEW_TYPE_CONTENT = 1;
   @JvmStatic
   private int VIEW_TYPE_COUNT = 2;
   @JvmStatic
   private int VIEW_TYPE_HEADER = 0;

   private final val mDatas: MutableList<DrRegularData>


   public open fun getCount(): Int {
      return 0;
   }

   public open fun getItem(position: Int): Any? {
      return null;
   }

   public open fun getItemId(position: Int): Long {
      return 0L;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   @SuppressLint(["UseCompatLoadingForDrawables"])
   public open fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
      return null;
   }

   public open fun getViewTypeCount(): Int {
      return 2;
   }

   companion object Companion private constructor() {
      private const val VIEW_TYPE_CONTENT: Int
      private const val VIEW_TYPE_COUNT: Int
      private const val VIEW_TYPE_HEADER: Int

   }
}
