package com.tpln.module.passbook.med

import android.annotation.SuppressLint
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tope365.readapp.maincomponent.model.bean.MedRecords

class MedDetailAdapter(dataList: List<MedRecords>) : Adapter<MedDetailAdapter.ViewHolder> {
   private final val dataList: List<MedRecords>


   public open fun getItemCount(): Int {
      return 0;
   }

   @SuppressLint(["SetTextI18n"])
   public open fun onBindViewHolder(holder: com.tpln.module.passbook.med.MedDetailAdapter.ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.module.passbook.med.MedDetailAdapter.ViewHolder {
      return null;
   }

   inner class ViewHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder {
      MedDetailAdapter this$0;

      public final val ivImg: ImageView
      public final val tvName: TextView
      public final val tvName1: TextView
      public final val tvName2: TextView
      public final val tvName3: TextView

   }
}
