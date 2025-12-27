package com.tpln.crossprocess

import com.alibaba.android.arouter.facade.template.IProvider

interface StartActivityProvider : IProvider {
   public abstract fun startActivity(paramsData: String) {
   }
}
