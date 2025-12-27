package com.tpln.deepread.adapter

import android.content.Context
import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.databinding.ChoiceItemTextBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceTextAdapter(context: Context,
      position: Int,
      isSingle: Boolean,
      list: List<String>?,
      itemTextSize: Float,
      listener: com.tpln.deepread.adapter.ChoiceTextAdapter.OnItemTextChangeListener?
   )
   : BaseRVSimpleAdapter<java.lang.String, ChoiceItemTextBinding> {
   private final val isSingle: Boolean
   private final val itemTextSize: Float
   private final val mOnClickListener: OnClickListener
   private final var mOnItemChangeListener: com.tpln.deepread.adapter.ChoiceTextAdapter.OnItemTextChangeListener?
   private final var mapSelect: MutableMap<Int, String>
   private final val parentPosition: Int


   private fun getSelection(position: Int): String {
      return null;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-0`(var0: Boolean, var1: ChoiceTextAdapter, var2: View) {
   }

   public open fun bindOtherViewIfNeed(binding: ChoiceItemTextBinding, t: String, position: Int) {
   }

   public fun setMapSelect(mapSelect: MutableMap<Int, String>?) {
   }

   private inner class ContentHolder(itemView: View?) : ViewHolder {
      ChoiceTextAdapter this$0;

      public final var binding: ChoiceItemTextBinding?
         internal set

   }

   interface OnItemTextChangeListener {
      public abstract fun onChange(parentPosition: Int, mapSelect: MutableMap<Int, String>?) {
      }
   }
}
