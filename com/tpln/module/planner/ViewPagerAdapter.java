package com.tpln.module.planner

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.module.planner.model.PlannerTask

class ViewPagerAdapter(context: Context, planModelVoList: List<PlannerTask>, itemClick: (String, Int, Int, String?) -> Unit)
   : Adapter<ViewPagerAdapter.ViewHolder> {
   private final val context: Context
   private final val itemClick: (String, Int, Int, String?) -> Unit
   private final var planModelVoList: List<PlannerTask>


   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: com.tpln.module.planner.ViewPagerAdapter.ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.tpln.module.planner.ViewPagerAdapter.ViewHolder {
      return null;
   }

   public fun updateData(newPlanModelVoList: List<PlannerTask>) {
   }

   class ViewHolder(view: View) : androidx.recyclerview.widget.RecyclerView.ViewHolder {
      public fun bind(task: PlannerTask, itemClick: (String, Int, Int, String?) -> Unit) {
      }
   }
}
