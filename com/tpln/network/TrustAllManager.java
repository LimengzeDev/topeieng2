package com.tpln.network

import android.annotation.SuppressLint
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager
import kotlin.jvm.internal.Intrinsics

internal class TrustAllManager : X509TrustManager {
   @SuppressLint(["TrustAllX509TrustManager"])
   public override fun checkClientTrusted(chain: Array<X509Certificate>, authType: String) {
      Intrinsics.g(var1, "chain");
      Intrinsics.g(var2, "authType");
   }

   @SuppressLint(["TrustAllX509TrustManager"])
   public override fun checkServerTrusted(chain: Array<X509Certificate>, authType: String) {
      Intrinsics.g(var1, "chain");
      Intrinsics.g(var2, "authType");
   }

   public override fun getAcceptedIssuers(): Array<X509Certificate?> {
      return new X509Certificate[0];
   }
}
