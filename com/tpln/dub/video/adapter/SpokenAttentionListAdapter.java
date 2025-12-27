package com.tpln.dub.video.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import java.util.ArrayList

class SpokenAttentionListAdapter(context: Context, studenteBookId: String, isFinish: Boolean) : Adapter<ViewHolder> {
   private final val context: Context
   private final val isFinish: Boolean
   private final var mDatas: ArrayList<SpokenIpeiyinRankModel>?
   private final val studenteBookId: String


   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-0`(var0: SpokenAttentionListAdapter, var1: SpokenIpeiyinRankModel, var2: View) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   public fun setDatas(currentPage: Int, list: List<SpokenIpeiyinRankModel>?) {
   }

   private class ContentHolder(itemView: View) : ViewHolder {
      public final val header: ImageView
      public final val name: TextView

   }
}
