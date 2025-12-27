package com.tpln.core.router.provider

import android.content.Context
import com.alibaba.android.arouter.facade.template.IProvider

interface IVersionUpdateProvider : IProvider {
   public abstract fun versionUpdate(context: Context?) {
   }
}
