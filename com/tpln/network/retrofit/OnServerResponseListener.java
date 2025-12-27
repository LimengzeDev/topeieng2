package com.tpln.network.retrofit

import com.tpln.network.entity.BaseModel

interface OnServerResponseListener<T> {
   public abstract fun onError(throwable: Throwable) {
   }

   public abstract fun onStart() {
   }

   public abstract fun onSuccess(t: BaseModel<Any>) {
   }
}
