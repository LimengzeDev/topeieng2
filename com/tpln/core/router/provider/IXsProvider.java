package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IXsProvider : IProvider {
   public abstract fun releaseResource() {
   }

   public abstract fun setVadTime(frontVadTime: Long, backVadTime: Long) {
   }

   public abstract fun startEvaluation(text: String, callback: EngineResultCallback) {
   }

   public abstract fun startEvaluation(text: String, enableRealTimeMode: Boolean, callback: EngineResultCallback) {
   }

   public abstract fun stopEvaluation() {
   }

   public abstract fun stopEvaluationNeedResult() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
