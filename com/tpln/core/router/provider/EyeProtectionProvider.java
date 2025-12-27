package com.tpln.core.router.provider

import android.content.Context
import com.alibaba.android.arouter.facade.template.IProvider

interface EyeProtectionProvider : IProvider {
   public abstract fun bindService(context: Context) {
   }

   public abstract fun setCallback(callback: ConnectionCallback) {
   }

   public abstract fun show(isShow: Boolean, className: String?) {
   }

   public abstract fun showDistanceAlert(isShow: Boolean) {
   }

   public abstract fun unbindService(context: Context) {
   }
}
