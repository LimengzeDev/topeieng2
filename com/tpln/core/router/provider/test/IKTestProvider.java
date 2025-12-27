package com.tpln.core.router.provider.test

import com.alibaba.android.arouter.facade.template.IProvider

interface IKTestProvider : IProvider {
   public abstract fun test(param: String): String {
   }
}
