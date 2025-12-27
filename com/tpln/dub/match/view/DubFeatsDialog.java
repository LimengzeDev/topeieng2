package com.tpln.dub.match.view

import android.animation.ValueAnimator
import android.content.Context
import android.content.DialogInterface
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.databinding.DubDialogFeatsBinding
import com.tpln.dub.match.bean.DubFeatsMode
import com.tpln.view.dialog.BaseDialog

class DubFeatsDialog(context: Context, dubFeatsMode: DubFeatsMode, closeCallBack: (() -> Unit)?) : BaseDialog<DubDialogFeatsBinding> {
   private final val closeCallBack: (() -> Unit)?
   private final val dubFeatsMode: DubFeatsMode


   @JvmStatic
   fun `initView$lambda-2$lambda-0`(var0: DubDialogFeatsBinding, var1: ValueAnimator) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-2$lambda-1`(var0: DubFeatsDialog, var1: View) {
   }

   @JvmStatic
   fun `initView$lambda-3`(var0: DubFeatsDialog, var1: DialogInterface) {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DubDialogFeatsBinding) {
   }

   public open fun initWidthHeight() {
   }
}
