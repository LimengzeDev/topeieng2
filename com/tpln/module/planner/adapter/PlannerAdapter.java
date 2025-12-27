package com.tpln.module.planner.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.module.planner.model.ChildContentItemBean
import com.tpln.module.planner.model.ChildTitleItemBean
import com.tpln.module.planner.model.GroupTitleItemBean
import com.tpln.module.planner.model.NormalItemBean
import com.tpln.module.planner.model.PlannerItemBean
import com.tpln.refactor.databinding.ItemPlannerChildContentBinding
import com.tpln.refactor.databinding.ItemPlannerChildTitleBinding
import com.tpln.refactor.databinding.ItemPlannerGroupTitleBinding
import com.tpln.refactor.databinding.ItemPlannerLastChildContentBinding
import com.tpln.refactor.databinding.ItemPlannerNormalBinding

class PlannerAdapter(mContext: Context, mData: List<PlannerItemBean>, recommendMode: Int, itemClick: (Boolean, Int, String?) -> Unit) : Adapter<ViewHolder> {
   private final val itemClick: (Boolean, Int, String?) -> Unit
   private final val mContext: Context
   private final val mData: List<PlannerItemBean>
   private final val recommendMode: Int


   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-2$lambda-0`(var0: PlannerAdapter, var1: Int, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-2$lambda-1`(var0: PlannerAdapter, var1: Int, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-5$lambda-3`(var0: PlannerAdapter, var1: Int, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onBindViewHolder$lambda-5$lambda-4`(var0: PlannerAdapter, var1: Int, var2: View) {
   }

   public open fun getItemCount(): Int {
      return 0;
   }

   public open fun getItemViewType(position: Int): Int {
      return 0;
   }

   public open fun onBindViewHolder(holder: ViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
      return null;
   }

   private inner class ChildContentViewHolder(itemView: View) : ViewHolder {
      PlannerAdapter this$0;

      private final var bean: ChildContentItemBean?
      public final val binding: ItemPlannerChildContentBinding?


      public fun bindData(bean: ChildContentItemBean?) {
      }
   }

   private inner class ChildTitleViewHolder(itemView: View) : ViewHolder {
      PlannerAdapter this$0;

      private final var bean: ChildTitleItemBean?
      public final val binding: ItemPlannerChildTitleBinding?


      public fun bindData(bean: ChildTitleItemBean?) {
      }
   }

   private inner class GroupTitleViewHolder(itemView: View) : ViewHolder {
      PlannerAdapter this$0;

      private final var bean: GroupTitleItemBean?
      public final val binding: ItemPlannerGroupTitleBinding?


      public fun bindData(bean: GroupTitleItemBean?) {
      }
   }

   private inner class LastChildContentViewHolder(itemView: View) : ViewHolder {
      PlannerAdapter this$0;

      private final var bean: ChildContentItemBean?
      public final val binding: ItemPlannerLastChildContentBinding?


      public fun bindData(bean: ChildContentItemBean?) {
      }
   }

   private inner class NormalViewHolder(itemView: View) : ViewHolder {
      PlannerAdapter this$0;

      private final var bean: NormalItemBean?
      public final val binding: ItemPlannerNormalBinding?


      public fun bindData(bean: NormalItemBean?) {
      }
   }
}
