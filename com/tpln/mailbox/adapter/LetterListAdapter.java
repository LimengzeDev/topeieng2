package com.tpln.mailbox.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.view.View.OnClickListener
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mailbox.databinding.LetterItemListBinding
import com.tpln.mailbox.model.DiaryHistoryModel

@SuppressLint(["NotifyDataSetChanged"])
class LetterListAdapter(context: Context, pageType: Int) : BaseAdapter<DiaryHistoryModel> {
   private final val context: Context
   private final val mOnClickListener: OnClickListener
   private final val pageType: Int


   private fun covertSimpleTime(time: String): String {
      return null;
   }

   private fun createFooterView(parent: ViewGroup): ViewHolder {
      return null;
   }

   private fun createNormalView(parent: ViewGroup): ViewHolder {
      return null;
   }

   private fun getView(viewType: Int, parent: ViewGroup): ViewHolder {
      return null;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-5`(var0: LetterListAdapter, var1: View) {
   }

   public fun clearData() {
   }

   public fun isLoading(): Boolean {
      return false;
   }

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun remove(model: DiaryHistoryModel) {
   }

   public fun setData(currentPage: Int, list: List<DiaryHistoryModel>?) {
   }

   public fun showLoading() {
   }

   private class ContentHolder(itemView: View) : ViewHolder {
      public final val binding: LetterItemListBinding?

   }
}
