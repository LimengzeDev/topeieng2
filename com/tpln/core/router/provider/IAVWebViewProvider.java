package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IAVWebViewProvider : IProvider {
   public var mNextCanceled: Boolean
      internal final set

   public abstract fun cancelNextOperate() {
   }
}
