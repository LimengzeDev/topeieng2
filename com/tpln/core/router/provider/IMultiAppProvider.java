package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IMultiAppProvider : IProvider {
   public abstract fun logout() {
   }
}
