package com.tpln.module.video

import android.app.Activity

object LightnessController private constructor() {
   @JvmStatic
   public LightnessController INSTANCE = new LightnessController();


   public fun getLightness(act: Activity): Int {
      return 0;
   }

   public fun isAutoBrightness(act: Activity): Boolean {
      return false;
   }

   public fun setLightness(act: Activity, value: Int) {
   }

   public fun startAutoBrightness(activity: Activity) {
   }

   public fun stopAutoBrightness(activity: Activity) {
   }
}
