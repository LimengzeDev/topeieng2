package com.tpln.deepread.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import com.tpln.deepread.widgetremote.FlowLayout
import com.tpln.deepread.widgetremote.TagAdapter

class ChoiceFlowAdapter @JvmOverloads  public constructor(context: Context, datas: List<String>?, isCancel: Boolean) : TagAdapter<java.lang.String> {
   private final val context: Context
   private final val inflater: LayoutInflater
   private final val isCancel: Boolean
   private final var mOnTagCancelClickListener: com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagCancelClickListener?
   private final var mOnTagClickListener: com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagClickListener?
   private final val mapSelect: MutableMap<Int, String?>

   @JvmOverloads
   fun ChoiceFlowAdapter(var1: Context, var2: MutableList<java.lang.String>?) {
   }


   public fun clearDatas() {
   }

   public fun getMapSelect(): Map<Int, String?> {
      return null;
   }

   public open fun getView(parent: FlowLayout, position: Int, flow: String): View {
      return null;
   }

   public fun mapSelect(): Int {
      return 0;
   }

   public override fun onSelected(position: Int, view: View) {
   }

   public fun removeItem(text: String?) {
   }

   public fun setOnTagCancelClickListener(listener: com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagCancelClickListener?) {
   }

   public fun setOnTagClickListener(listener: com.tpln.deepread.adapter.ChoiceFlowAdapter.OnTagClickListener?) {
   }

   interface OnTagCancelClickListener {
      public abstract fun onClick(position: Int, text: String?) {
      }
   }

   interface OnTagClickListener {
      public abstract fun onClick(position: Int, text: String?) {
      }
   }
}
