package com.tpln.deepread.adapter

import android.content.Context
import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.databinding.ChoiceItemImgBinding
import com.tpln.view.adapter.BaseRVSimpleAdapter

class ChoiceImageAdapter(context: Context,
      rootPath: String,
      position: Int,
      isSingle: Boolean,
      list: List<String>?,
      listener: com.tpln.deepread.adapter.ChoiceImageAdapter.OnItemImgChangeListener?
   )
   : BaseRVSimpleAdapter<java.lang.String, ChoiceItemImgBinding> {
   private final val isSingle: Boolean
   private final var mContext: Context
   private final val mOnClickListener: OnClickListener
   private final var mOnItemChangeListener: com.tpln.deepread.adapter.ChoiceImageAdapter.OnItemImgChangeListener?
   private final var mapSelect: MutableMap<Int, String>
   private final var parentPosition: Int
   private final val rightX4: Int
   private final val rightX6: Int
   private final val rootPath: String


   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-0`(var0: Boolean, var1: ChoiceImageAdapter, var2: View) {
   }

   public open fun bindOtherViewIfNeed(binding: ChoiceItemImgBinding, t: String, position: Int) {
   }

   public fun setMapSelect(map: MutableMap<Int, String>?) {
   }

   private inner class ContentHolder(itemView: View?) : ViewHolder {
      ChoiceImageAdapter this$0;

      public final var binding: ChoiceItemImgBinding?
         internal set

   }

   interface OnItemImgChangeListener {
      public abstract fun onChange(parentPosition: Int, mapSelect: MutableMap<Int, String>?) {
      }
   }
}
