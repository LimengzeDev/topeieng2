package com.tpln.deepread.adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.deepread.adapter.holder.DrOptionItemRankHolder
import com.tpln.deepread.bean.DrSelfRankModel

abstract class DrOptionRankAdapter : Adapter<DrOptionItemRankHolder> {
   public final val datas: List<DrSelfRankModel>
      public final get() {
         return null;
      }

   public final var mDatas: MutableList<DrSelfRankModel>
      internal set

   public fun addMoreData(list: List<DrSelfRankModel>?) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DrOptionItemRankHolder {
      return null;
   }

   public fun setData(list: List<DrSelfRankModel>?) {
   }
}
