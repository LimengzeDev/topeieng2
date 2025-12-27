package com.tpln.dub.evaluationengine

interface IEvaluationEngine {
   public abstract fun initEngine(resCachePath: String?, handlingStartInit: () -> Unit, handlingInitSuccess: () -> Unit, handlingInitFailed: () -> Unit) {
   }

   public abstract fun removeEngine() {
   }

   public abstract fun startEvaluation(content: String?, bIsReading: Boolean, resId: String?, currentIndex: Int, textTime: Long) {
   }

   public abstract fun stopEvaluationWithOutResult() {
   }

   public abstract fun stopEvaluationWithResult() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
