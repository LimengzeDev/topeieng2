package com.tpln.deepread.widgetremote

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.View.OnClickListener
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.databinding.DrItemFerruleTextBinding

class FerruleAdapter(mContext: Context) : Adapter<FerruleAdapter.ContentHolder> {
   public final val answer: String
      public final get() {
         return null;
      }

   private final val inflater: LayoutInflater
   private final val mContext: Context
   private final var mDatas: MutableList<String>?
   private final val mOnClickListener: OnClickListener
   private final var mOnItemClickListener: com.tpln.deepread.widgetremote.FerruleAdapter.OnItemClickListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-0`(var0: FerruleAdapter, var1: View) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public fun insertItem(item: String) {
   }

   public open fun onBindViewHolder(holder: com.tpln.deepread.widgetremote.FerruleAdapter.ContentHolder, position: Int) {
   }

   public open fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): com.tpln.deepread.widgetremote.FerruleAdapter.ContentHolder {
      return null;
   }

   public fun removeItem(item: String?) {
   }

   public fun setDatas(list: MutableList<String>?) {
   }

   public fun setOnItemClickListener(listener: com.tpln.deepread.widgetremote.FerruleAdapter.OnItemClickListener?) {
   }

   inner class ContentHolder(itemView: View?) : ViewHolder {
      FerruleAdapter this$0;

      public final var binding: DrItemFerruleTextBinding?
         internal set

   }

   interface OnItemClickListener {
      public abstract fun onClick(text: String) {
      }
   }
}
