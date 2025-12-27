package com.tpln.network.retrofit

interface OnNetListener {
   public abstract fun onResult(ip: String, dns: String, operator: String) {
   }
}
