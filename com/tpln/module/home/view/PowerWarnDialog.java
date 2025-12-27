package com.tpln.module.home.view

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.refactor.R.layout
import com.tpln.refactor.databinding.DialogPowerWarnBinding
import com.tpln.view.dialog.BaseDialog
import com.tpln.view.exts.DialogKt
import kotlin.jvm.internal.Intrinsics

class PowerWarnDialog(context: Context, okClick: () -> Unit) : BaseDialog<DialogPowerWarnBinding> {
   private final val okClick: () -> Unit

   init {
      Intrinsics.g(var1, "context");
      Intrinsics.g(var2, "okClick");
      super(var1);
      this.okClick = var2;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-0`(var0: PowerWarnDialog, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.dismiss();
      var0.okClick.invoke();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public open fun getLayoutId(): Int {
      return layout.dialog_power_warn;
   }

   public open fun initView(binding: DialogPowerWarnBinding) {
      Intrinsics.g(var1, "binding");
      var1.tvKnow.setOnClickListener(new a(this));
   }

   public open fun initWidthHeight() {
      DialogKt.setWidthHeight(this, 1.0F, 1.0F);
   }
}
