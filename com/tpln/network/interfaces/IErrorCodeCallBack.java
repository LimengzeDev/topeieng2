package com.tpln.network.interfaces

interface IErrorCodeCallBack {
   public abstract fun handleError(errorCode: Int, message: String) {
   }

   public abstract fun loginOut() {
   }
}
