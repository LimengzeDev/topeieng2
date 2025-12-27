package com.tpln.dub.studycircle.adapter

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.model.EbookFavouriteListModel

class FavouriteListAdapter(context: Context, list: List<EbookFavouriteListModel?>?, ebookType: Int) : BasicListAdapter<EbookFavouriteListModel> {
   private final val ebookType: Int
   private final var listener: com.tpln.dub.studycircle.adapter.FavouriteListAdapter.onClickListener?


   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-0`(var0: FavouriteListAdapter, var1: EbookFavouriteListModel, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-1`(var0: FavouriteListAdapter, var1: EbookFavouriteListModel, var2: Int, var3: View) {
   }

   protected open fun fillData(baseHolder: BaseHolder?, item: EbookFavouriteListModel?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder {
      return null;
   }

   public fun removeFromList(studentEbookID: String) {
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun setOnClickListener(listener: com.tpln.dub.studycircle.adapter.FavouriteListAdapter.onClickListener?) {
   }

   interface onClickListener {
      public abstract fun onRemove(studentEbookID: String?, position: Int) {
      }
   }
}
