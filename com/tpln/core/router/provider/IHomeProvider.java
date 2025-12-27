package com.tpln.core.router.provider

import android.app.Activity
import com.alibaba.android.arouter.facade.template.IProvider

interface IHomeProvider : IProvider {
   public abstract fun saveEvaluationStatus() {
   }

   public abstract fun toGuideOrMain(activity: Activity, index: Int) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
