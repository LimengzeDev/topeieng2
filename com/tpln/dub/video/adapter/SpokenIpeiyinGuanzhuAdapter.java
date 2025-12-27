package com.tpln.dub.video.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel

class SpokenIpeiyinGuanzhuAdapter(context: Context, list: List<SpokenIpeiyinRankModel?>?) : BasicListAdapter<SpokenIpeiyinRankModel> {
   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: SpokenIpeiyinRankModel?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }
}
