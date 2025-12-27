package com.tpln.verification.network

import android.annotation.SuppressLint
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager

internal class TrustAllManager : X509TrustManager {
   @SuppressLint(["TrustAllX509TrustManager"])
   public override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {
   }

   @SuppressLint(["TrustAllX509TrustManager"])
   public override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {
   }

   public override fun getAcceptedIssuers(): Array<X509Certificate?> {
      return null;
   }
}
