package com.tpln.passbook.adapter

import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.passbook.net.bean.StudentTotalVOList

class StudentTotalListAdapter(items: List<StudentTotalVOList>, fromType: Int, back: (Int, Int) -> Unit) : Adapter<StudentTotalListAdapter.ViewHolder> {
   private final val back: (Int, Int) -> Unit
   private final val fromType: Int
   private final val items: List<StudentTotalVOList>


   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: com.tpln.passbook.adapter.StudentTotalListAdapter.ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.passbook.adapter.StudentTotalListAdapter.ViewHolder {
      return null;
   }

   class ViewHolder(itemView: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder {
      public final val tvLine: TextView
      public final val tvName: TextView

   }
}
