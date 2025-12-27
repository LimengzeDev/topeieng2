package com.tpln.dub.match.view

import android.app.Activity
import android.view.View
import android.view.Window
import android.view.View.OnClickListener
import android.widget.PopupWindow
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.databinding.DubPopAchievementBinding

class AchievementWindow(context: Activity, name: String, others: Boolean?) : PopupWindow, OnClickListener {
   private final var binding: DubPopAchievementBinding?
   private final var mWindow: Window?


   @SensorsDataInstrumented
   @JvmStatic
   fun `lambda-1$lambda-0`(var0: AchievementWindow, var1: View) {
   }

   public open fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun showAsDropDown(anchor: View?, height1: Int) {
   }
}
