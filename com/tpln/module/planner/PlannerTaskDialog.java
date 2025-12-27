package com.tpln.module.planner

import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.view.View
import android.view.View.OnClickListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.module.planner.adapter.PlannerAdapter
import com.tpln.module.planner.model.PlannerItemBean
import com.tpln.refactor.databinding.DialogPlannerTaskBinding

class PlannerTaskDialog(context: Context,
      celebrityQuotesCn: String?,
      celebrityQuotesEn: String?,
      celebrityQuotesAuthor: String?,
      needShowNextModuleInfo: Boolean,
      copywritingPrompt: String?,
      plannerDatas: List<PlannerItemBean>,
      itemClick: (Boolean, Int, String?) -> Unit,
      acceptClick: () -> Unit,
      cancelClick: () -> Unit,
      dismissClick: () -> Unit
   ) :
   OnClickListener {
   private final val acceptClick: () -> Unit
   private final val cancelClick: () -> Unit
   private final val celebrityQuotesAuthor: String?
   private final val celebrityQuotesCn: String?
   private final val celebrityQuotesEn: String?
   private final val context: Context
   private final val copywritingPrompt: String?
   private final val dismissClick: () -> Unit
   public final var isFastPlanner: Boolean
      internal set
   private final val itemClick: (Boolean, Int, String?) -> Unit
   private final var mAdapter: PlannerAdapter?
   private final var mBinding: DialogPlannerTaskBinding?
   private final val mCurrentRecommendMode: Int
   private final var mDialog: Dialog?
   private final val needShowNextModuleInfo: Boolean
   private final val plannerDatas: List<PlannerItemBean>


   @JvmStatic
   fun `createDialog$lambda-1$lambda-0`(var0: PlannerTaskDialog, var1: DialogInterface) {
   }

   private fun initTopView(celebrityQuotesCn: String?, celebrityQuotesEn: String?, celebrityQuotesAuthor: String?) {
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
