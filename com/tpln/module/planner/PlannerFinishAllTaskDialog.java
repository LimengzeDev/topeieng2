package com.tpln.module.planner

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.view.View
import android.view.View.OnClickListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.refactor.databinding.DialogPlannerFinishAllTaskBinding

class PlannerFinishAllTaskDialog(context: Context, finishAllModel: Int?, acceptClick: () -> Unit, dismissClick: () -> Unit) : OnClickListener {
   private final val acceptClick: () -> Unit
   private final val context: Context
   private final val dismissClick: () -> Unit
   private final val finishAllModel: Int?
   public final var isFastPlanner: Boolean
      internal set
   private final var mBinding: DialogPlannerFinishAllTaskBinding?
   private final var mDialog: Dialog?


   @JvmStatic
   fun `createDialog$lambda-2$lambda-1`(var0: PlannerFinishAllTaskDialog, var1: DialogInterface) {
   }

   public fun createDialog(): Dialog {
      return null;
   }

   public fun dismiss() {
   }

   public fun dismissShow() {
   }

   public fun isShowing(): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun show() {
   }
}
