package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IAVPreloadingProvider : IProvider {
   public abstract fun clearSDCard() {
   }

   public abstract fun getPreloadingInfo() {
   }
}
