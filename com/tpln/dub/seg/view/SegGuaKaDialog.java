package com.tpln.dub.seg.view

import android.content.Context
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.databinding.DubDialogSegGuankaBinding
import com.tpln.view.dialog.BaseDialog
import java.util.Timer
import java.util.TimerTask

class SegGuaKaDialog(mContext: Context, confirm: (() -> Unit)?) : BaseDialog<DubDialogSegGuankaBinding> {
   public final var TIME_TOTAL: Int
      internal set
   public final val confirm: (() -> Unit)?
   private final val mContext: Context
   private final var mTask: TimerTask?
   private final var mTimer: Timer?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-0`(var0: SegGuaKaDialog, var1: View) {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initView(binding: DubDialogSegGuankaBinding) {
   }

   public open fun initWidthHeight() {
   }

   public open fun onDetachedFromWindow() {
   }

   public open fun show() {
   }

   public fun stopTimer() {
   }
}
