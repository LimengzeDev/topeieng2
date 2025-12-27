package com.tpln.module.planner

import androidx.recyclerview.widget.DiffUtil.Callback
import com.tpln.module.planner.model.PlannerTask

class PlannerTaskDiffCallback(oldList: List<PlannerTask>, newList: List<PlannerTask>) : Callback {
   private final val newList: List<PlannerTask>
   private final val oldList: List<PlannerTask>


   public open fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
      return false;
   }

   public open fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
      return false;
   }

   public open fun getNewListSize(): Int {
      return 0;
   }

   public open fun getOldListSize(): Int {
      return 0;
   }
}
