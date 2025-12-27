package com.tpln.passbook.adapter.base

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import java.util.ArrayList

abstract class BasicListAdapter<T> : android.widget.BaseAdapter {
   public final var context: Context
      internal set
   public final var hasMore: Boolean
      internal set
   public final var list: ArrayList<Any>
      internal set
   private final val mInflater: LayoutInflater
      private final get() {
         return null;
      }

   private final var pageSize: Int

   open fun BasicListAdapter(var1: Context) {
   }

   public open fun addInfoList(list: List<Any>?) {
   }

   public fun clearInfoList() {
   }

   public abstract fun fillData(baseHolder: BaseHolder?, item: Any?, position: Int) {
   }

   public open fun getCount(): Int {
      return 0;
   }

   public abstract fun getHolder(convertView: View): BaseHolder? {
   }

   public open fun getItem(position: Int): Any? {
      return null;
   }

   public open fun getItemId(position: Int): Long {
      return (long)var1;
   }

   public fun getItemList(): ArrayList<Any>? {
      return null;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   public open fun getView(position: Int, convertView_: View?, parent: ViewGroup?): View? {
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

   public abstract fun setItemXML(): Int {
   }

   public fun setPageSize(pageSize: Int) {
   }
}
