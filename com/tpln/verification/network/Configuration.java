package com.tpln.verification.network

import android.content.Context
import javax.net.ssl.SSLSocketFactory

object Configuration private constructor() {
   @JvmStatic
   public Configuration INSTANCE = new Configuration();

   public final lateinit var server: ServerApi
      internal set
   public final var token: String = ""
      internal set


   private fun createTrustAllSSLFactory(trustAllManager: TrustAllManager): SSLSocketFactory? {
      return null;
   }

   public fun getServer(cx: Context, url: String): ServerApi {
      return null;
   }
}
