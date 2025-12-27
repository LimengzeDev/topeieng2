package com.tpln.module.jacoco

import android.annotation.SuppressLint
import com.tpln.core.utils.AppManagerKt
import java.io.File
import java.security.cert.X509Certificate
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.X509TrustManager
import kotlin.jvm.internal.Intrinsics
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.OkHttpClient.Builder
import org.apache.http.conn.ssl.AllowAllHostnameVerifier

object FileUploadUtil private constructor() {
   @JvmStatic
   public FileUploadUtil INSTANCE;

   private final val client: OkHttpClient
   private final val connectTimeout: Long = 300L
   private final val logEnable: Boolean
   private final val readTimeout: Long = 300L
   public final val trustAllManager: com.tpln.module.jacoco.FileUploadUtil.TrustAllManager
   private final val writeTimeout: Long = 300L

   @JvmStatic
   fun {
      var var4: FileUploadUtil = new FileUploadUtil();
      INSTANCE = var4;
      var var0: Int = AppManagerKt.getMetaDataByInt("LOG_ENABLE");
      var var1: Boolean = true;
      if (var0 != 1) {
         var1 = false;
      }

      logEnable = var1;
      var var3: FileUploadUtil.TrustAllManager = new FileUploadUtil.TrustAllManager();
      trustAllManager = var3;
      var var2: Builder = new Builder().hostnameVerifier(new AllowAllHostnameVerifier());
      var var7: SSLSocketFactory = var4.createTrustAllSSLFactory(var3);
      Intrinsics.d(var7);
      var2 = var2.sslSocketFactory(var7, var3);
      var var6: TimeUnit = TimeUnit.SECONDS;
      client = var2.connectTimeout(300L, TimeUnit.SECONDS).readTimeout(300L, var6).writeTimeout(300L, var6).build();
   }


   private fun createTrustAllSSLFactory(trustAllManager: com.tpln.module.jacoco.FileUploadUtil.TrustAllManager): SSLSocketFactory? {
      return null;
   }

   public fun uploadFileWithParams(url: String, file: File, params: Map<String, String>, callback: Callback) {
   }

   class TrustAllManager : X509TrustManager {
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
}
