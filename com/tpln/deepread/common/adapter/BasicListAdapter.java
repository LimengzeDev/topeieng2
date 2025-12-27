package com.tpln.deepread.common.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import com.tpln.deepread.common.adapter.holder.BaseHolder
import java.util.ArrayList

abstract class BasicListAdapter<T> : BaseAdapter {
   protected final var context: Context
      internal set
   protected final var hasMore: Boolean
      internal set
   public final var itemList: ArrayList<Any>?
      internal final set(<set-?>) {
      }

   private final val mInflater: LayoutInflater?
   private final var pageSize: Int

   open fun BasicListAdapter(var1: Context, var2: MutableList<T>?) {
   }

   public fun addInfoList(list: List<Any>?) {
   }

   public fun clearInfoList() {
   }

   protected abstract fun fillData(baseHolder: BaseHolder?, item: Any, position: Int) {
   }

   public open fun getCount(): Int {
      return 0;
   }

   protected abstract fun getHolder(convertView: View?): BaseHolder? {
   }

   public open fun getItem(position: Int): Any? {
      return null;
   }

   public open fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   public open fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
      return null;
   }

   public open fun getViewTypeCount(): Int {
      return 2;
   }

   public open fun isEnabled(position: Int): Boolean {
      return false;
   }

   public fun isHasMore(isHasMore: Boolean) {
   }

   protected abstract fun setItemXML(): Int {
   }

   public fun setPageSize(pageSize: Int) {
   }
}
