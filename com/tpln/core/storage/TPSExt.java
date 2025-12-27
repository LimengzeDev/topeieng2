package com.tpln.core.storage

object TPSExt private constructor() {
   @JvmStatic
   public TPSExt INSTANCE = new TPSExt();

   private const val tps_is_login: String = "tps_process_is_login"
   private const val tps_token: String = "tps_process_token"


   public fun getToken(): String? {
      return null;
   }

   public fun isLogin(isLogin: Boolean) {
   }

   public fun isLogin(): Boolean {
      return false;
   }

   public fun setToken(token: String?) {
   }
}
