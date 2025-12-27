package com.tpln.core.router.provider

interface ConnectionCallback {
   public abstract fun onConnection() {
   }

   public abstract fun onDisConnection() {
   }
}
