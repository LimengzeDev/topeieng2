package com.tpln.network.interfaces

import android.app.Activity

interface IErrorCode {
   public abstract fun addErrorCodeLisener(activity: Activity, callBack: IErrorCodeCallBack) {
   }

   public abstract fun handleError(code: Int, message: String) {
   }

   public abstract fun loginOut() {
   }

   public abstract fun removeErrorCodeLisener(activity: Activity) {
   }
}
