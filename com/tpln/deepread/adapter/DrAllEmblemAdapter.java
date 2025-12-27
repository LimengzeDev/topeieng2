package com.tpln.deepread.adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.deepread.bean.BaseMedal

abstract class DrAllEmblemAdapter : Adapter<ViewHolder> {
   public final val datas: MutableList<BaseMedal>
      public final get() {
         return null;
      }

   public final var mDatas: MutableList<BaseMedal>
      internal set

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun setData(list: MutableList<BaseMedal>?) {
   }
}
