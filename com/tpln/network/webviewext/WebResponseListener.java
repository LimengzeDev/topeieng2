package com.tpln.network.webviewext

interface WebResponseListener {
   public abstract fun onError(uuid: String, requestUrl: String, callbackMethodName: String, error: String) {
   }

   public abstract fun onResponse(uuid: String, requestUrl: String, callbackMethodName: String, response: String) {
   }
}
