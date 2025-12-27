package com.tpln.core.router.provider

interface SpeechEngineCallback {
   public abstract fun onError(errorMsg: String) {
   }

   public abstract fun onFirstVoiceFlowTimeout() {
   }

   public abstract fun onNextVoiceFlowTimeout() {
   }

   public abstract fun onResult(result: String) {
   }

   public abstract fun onStartRecord() {
   }

   public abstract fun onStopRecord() {
   }

   public abstract fun onVoiceVolume(volume: Int) {
   }
}
