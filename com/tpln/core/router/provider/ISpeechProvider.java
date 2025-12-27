package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface ISpeechProvider : IProvider {
   public abstract fun cancelAudioRecognize() {
   }

   public abstract fun disableRepeatStart() {
   }

   public abstract fun initEngine(speechEngineCallback: SpeechEngineCallback) {
   }

   public abstract fun isRecording(): Boolean {
   }

   public abstract fun releaseResource() {
   }

   public abstract fun startAudioRecognize() {
   }

   public abstract fun stopAudioRecognize() {
   }
}
