package com.tpln.passbook.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.tpln.passbook.adapter.base.BaseAdapter
import com.tpln.passbook.databinding.PassbookItemRealexamDateBinding
import com.tpln.passbook.net.bean.PassBookBean

class RealExamPassBookAdapter(context_: Context, parentPage_: Int, sunMoonPosition_: Int) : BaseAdapter<PassBookBean> {
   private final var dateStr: String?
   private final var mCurrentParentPageType: Int
   private final var sunMoonPosition: Int


   public override fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public override fun onCreateHolderChild(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun setData(parentPage: Int, sunMoonPosition: Int) {
   }

   private class ContentHolder(itemView: View) : ViewHolder {
      public final var binding: PassbookItemRealexamDateBinding?
         internal set

   }
}
