package com.tpln.core.utils.net

interface NetChangeListener {
   public abstract fun connected() {
   }

   public abstract fun disconnected() {
   }

   public abstract fun mobileToWifi() {
   }

   public abstract fun wifiToMobile() {
   }
}
