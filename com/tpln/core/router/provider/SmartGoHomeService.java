package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface SmartGoHomeService : IProvider {
   public abstract fun getCurrentRecommendMode(): Int {
   }

   public abstract fun isComingRecommend(): Boolean {
   }

   public abstract fun smartGoHome(type: Int) {
   }
}
