package com.tpln.dub.video.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel

class SpokenIpeiyinRankAdapter(context: Context, list: List<SpokenIpeiyinRankModel?>?, studenteBookId: String) : BasicListAdapter<SpokenIpeiyinRankModel> {
   private final var coverUrl: String
   private final val studenteBookId: String


   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-2`(var0: SpokenIpeiyinRankAdapter, var1: SpokenIpeiyinRankModel, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-3`(var0: SpokenIpeiyinRankModel, var1: SpokenIpeiyinRankAdapter, var2: View) {
   }

   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: SpokenIpeiyinRankModel?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   public fun setCoverUrl(coverUrl: String) {
   }

   protected override fun setItemXML(): Int {
      return 0;
   }
}
