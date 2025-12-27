package com.tpln.network.interfaces

interface RequestCallBack<T> {
   public abstract fun onFail(errorCode: Int, errorMessage: String) {
   }

   public abstract fun onSuccess(data: Any?) {
   }
}
