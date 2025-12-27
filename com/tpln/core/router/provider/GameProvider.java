package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface GameProvider : IProvider {
   public abstract fun openGrowthParadise(env: String, padType: String) {
   }

   public abstract fun startGameParmas() {
   }
}
