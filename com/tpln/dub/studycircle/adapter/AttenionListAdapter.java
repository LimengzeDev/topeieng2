package com.tpln.dub.studycircle.adapter

import android.annotation.SuppressLint
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.model.EbookGuanZhuListModel

class AttenionListAdapter(context: FragmentActivity?,
      list: List<EbookGuanZhuListModel?>?,
      isShowHeadImageView: Boolean,
      listener: com.tpln.dub.studycircle.adapter.AttenionListAdapter.onItemClickListener?
   )
   : BasicListAdapter<EbookGuanZhuListModel> {
   private final val isShowHeadImageView: Boolean
   public final var isShowSignButton: Boolean
      internal final set(value) {
      }

   public final var isSignTimePass: Boolean
      internal set
   private final val listener: com.tpln.dub.studycircle.adapter.AttenionListAdapter.onItemClickListener?
   private final val stringBuilder: StringBuilder


   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: EbookGuanZhuListModel?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   interface onItemClickListener {
      public abstract fun onToDetail(position: Int, item: EbookGuanZhuListModel?) {
      }

      public abstract fun onToUserHomePage(position: Int, item: EbookGuanZhuListModel?) {
      }

      public abstract fun onZanClick(position: Int, item: EbookGuanZhuListModel?, ivZan: ImageView?, tvZan: TextView?) {
      }

      public abstract fun toGetEtpGameData() {
      }
   }
}
