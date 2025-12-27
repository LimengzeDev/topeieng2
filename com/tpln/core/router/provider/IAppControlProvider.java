package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IAppControlProvider : IProvider {
   public abstract fun openIChinese() {
   }

   public abstract fun openIEnglish() {
   }
}
