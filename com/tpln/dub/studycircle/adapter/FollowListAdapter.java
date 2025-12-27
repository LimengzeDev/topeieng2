package com.tpln.dub.studycircle.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.adapter.holder.FollowListHolder
import com.tpln.dub.studycircle.model.EbookGuanzhuModel

class FollowListAdapter(context: Context, list: List<EbookGuanzhuModel?>?, listener: com.tpln.dub.studycircle.adapter.FollowListAdapter.OnGuanzhuClickListener?)
   : BasicListAdapter<EbookGuanzhuModel> {
   private final val listener: com.tpln.dub.studycircle.adapter.FollowListAdapter.OnGuanzhuClickListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-0`(var0: FollowListAdapter, var1: EbookGuanzhuModel, var2: Int, var3: FollowListHolder, var4: View) {
   }

   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: EbookGuanzhuModel?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   interface OnGuanzhuClickListener {
      public abstract fun onClick(model: EbookGuanzhuModel?, position: Int, tvGuanzhu: TextView?) {
      }
   }
}
