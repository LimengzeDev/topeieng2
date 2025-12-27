package com.tpln.dub.match.view

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.databinding.DubDialogTalentShowSignBinding
import com.tpln.view.dialog.BaseDialog

class TalentShowSignDialog(context: Context, title: String?) : BaseDialog<DubDialogTalentShowSignBinding> {
   public final val title: String?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-1$lambda-0`(var0: TalentShowSignDialog, var1: View) {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DubDialogTalentShowSignBinding) {
   }
}
