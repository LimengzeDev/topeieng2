package com.tpln.core.utils.net

interface NetChangeConnectListener : NetChangeListener {
   public override fun mobileToWifi() {
   }

   public override fun wifiToMobile() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun mobileToWifi(var0: NetChangeConnectListener) {
      }

      @JvmStatic
      fun wifiToMobile(var0: NetChangeConnectListener) {
      }
   }
}
