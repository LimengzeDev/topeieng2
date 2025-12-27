package com.tpln.crossprocess

import android.content.Context
import com.alibaba.android.arouter.facade.template.IProvider
import com.tpln.core.router.provider.ConnectionCallback

interface EyeProtectionProvider : IProvider {
   public abstract fun bindService(context: Context?, callback: ConnectionCallback?) {
   }

   public abstract fun setFrom(from: Int) {
   }

   public abstract fun setToken(token: String) {
   }

   public abstract fun show(isShow: Boolean) {
   }

   public abstract fun showDistanceAlert(isShow: Boolean) {
   }

   public abstract fun showEyeProtectionTime(show: Boolean) {
   }

   public abstract fun unbindService() {
   }
}
