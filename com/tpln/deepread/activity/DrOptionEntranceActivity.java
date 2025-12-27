package com.tpln.deepread.activity

import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.databinding.DrActivityOptionEntranceBinding
import com.tpln.mvvm.activity.StateLessActivity

@Route(name = "精读自选入口", path = "/deepread/option_entrance")
class DrOptionEntranceActivity : StateLessActivity<DrActivityOptionEntranceBinding> {
   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-0`(var0: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-1`(var0: DrOptionEntranceActivity, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-2`(var0: View) {
   }

   private fun setI5Theme(binding: DrActivityOptionEntranceBinding) {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onDestroy() {
   }

   public open fun sensorsExposure() {
   }
}
