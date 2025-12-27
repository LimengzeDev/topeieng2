package com.tpln.verification.network

import android.content.Context
import java.nio.charset.Charset
import okhttp3.Interceptor
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.Interceptor.Chain

class CommonInterceptor(cx: Context) : Interceptor {
   private final val cx: Context
   private final val utf8: Charset


   @Throws(java/io/IOException::class)
   private fun getParamContent(body: RequestBody): String {
      return null;
   }

   public open fun intercept(chain: Chain): Response {
      return null;
   }
}
