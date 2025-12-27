package com.tpln.dub.evaluationengine

interface IEvaluationEngineCallback {
   public abstract fun computeSpeed(contentEn: String?, duration: Int?): Int? {
   }

   public abstract fun handlingInitFailed() {
   }

   public abstract fun handlingInitSuccess() {
   }

   public abstract fun handlingPlayCompleted() {
   }

   public abstract fun handlingRecordBegin() {
   }

   public abstract fun handlingRecordError(code: Int, msg: String) {
   }

   public abstract fun handlingRecordLengthOut() {
   }

   public abstract fun handlingRecordNoSoundInput() {
   }

   public abstract fun handlingRecordScore(wordsInfoModel: WordsInfoModel) {
   }

   public abstract fun handlingRecordUpdateVolume(volume: Int) {
   }

   public abstract fun handlingStartInit() {
   }

   public abstract fun playAudio(audioPath: String) {
   }

   public abstract fun stopPlayAudio() {
   }

   public abstract fun updateScore(score: Int) {
   }
}
