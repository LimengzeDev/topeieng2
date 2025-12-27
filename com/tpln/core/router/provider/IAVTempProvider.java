package com.tpln.core.router.provider

import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.facade.template.IProvider

interface IAVTempProvider : IProvider {
   public abstract fun dub2followPage(map: Map<String, Any?>) {
   }

   public abstract fun getSettlementFragmentClass(): Class<out Fragment> {
   }
}
