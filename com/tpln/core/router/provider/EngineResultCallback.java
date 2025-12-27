package com.tpln.core.router.provider

interface EngineResultCallback {
   public abstract fun onBackVadTimeOut() {
   }

   public abstract fun onBegin() {
   }

   public abstract fun onFrontVadTimeOut() {
   }

   public abstract fun onRecordStop() {
   }

   public abstract fun onResult(score: Int, code: Int, result: String?) {
   }

   public abstract fun onUpdateVolume(p0: Int) {
   }
}
