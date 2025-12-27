package com.tpln.deepread.widgetremote

import android.view.View
import java.util.HashSet

abstract class TagAdapter<T> {
   public final val count: Int
      public final get() {
         return 0;
      }

   private final var mOnDataChangedListener: com.tpln.deepread.widgetremote.TagAdapter.OnDataChangedListener?
   public final var mTagDatas: List<Any>?
      internal set
   public final val preCheckedList: HashSet<Int>
      public final get() {
         return null;
      }


   open fun TagAdapter(var1: MutableList<T>?) {
   }

   @Deprecated(message = "")
   open fun TagAdapter(var1: Array<T>) {
   }

   public fun getItem(position: Int): Any {
      return null;
   }

   public abstract fun getView(parent: FlowLayout, position: Int, t: Any): View {
   }

   public fun notifyDataChanged() {
   }

   public open fun onSelected(position: Int, view: View) {
   }

   public fun setOnDataChangedListener(listener: com.tpln.deepread.widgetremote.TagAdapter.OnDataChangedListener?) {
   }

   public fun setSelected(position: Int, t: Any): Boolean {
      return false;
   }

   @Deprecated(message = "")
   public fun setSelectedList(set: Set<Int>?) {
   }

   @Deprecated(message = "")
   public fun setSelectedList(poses: IntArray) {
   }

   public fun unSelected(position: Int, view: View) {
   }

   interface OnDataChangedListener {
      public abstract fun onChanged() {
      }
   }
}
