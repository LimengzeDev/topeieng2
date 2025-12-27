package com.tpln.dub.video.view

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.databinding.DubDialogSaveGetGoldBinding
import com.tpln.view.dialog.BaseDialog

class GoldGetDialog(context: Context, okGetClick: (() -> Unit)?) : BaseDialog<DubDialogSaveGetGoldBinding> {
   private final val okGetClick: (() -> Unit)?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-0`(var0: GoldGetDialog, var1: View) {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DubDialogSaveGetGoldBinding) {
   }

   public open fun initWidthHeight() {
   }
}
