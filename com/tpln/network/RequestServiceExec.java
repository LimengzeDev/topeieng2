package com.tpln.network

import android.annotation.SuppressLint
import android.text.TextUtils
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.network.entity.RequestEntity
import com.tpln.network.retrofit.ErrorInterceptor
import com.tpln.network.retrofit.HostChangeInterceptor
import com.tpln.network.retrofit.RequestEventListener
import java.io.UnsupportedEncodingException
import java.net.URLEncoder
import java.security.SecureRandom
import java.util.HashMap
import java.util.Map.Entry
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLContext
import javax.net.ssl.SSLSocketFactory
import javax.net.ssl.TrustManager
import kotlin.jvm.internal.Intrinsics
import okhttp3.FormBody
import okhttp3.Headers
import okhttp3.MediaType
import okhttp3.OkHttpClient
import okhttp3.OkHttpClient.Builder
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.logging.HttpLoggingInterceptor.Level
import org.apache.http.conn.ssl.AllowAllHostnameVerifier

class RequestServiceExec {
   @JvmStatic
   public RequestServiceExec.Companion Companion = new RequestServiceExec.Companion(null);
   @JvmStatic
   public int errorCode = -1;
   @JvmStatic
   private Lazy<RequestServiceExec> instance$delegate = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, <unrepresentable>.INSTANCE);
   @JvmStatic
   private MediaType json = MediaType.Companion.parse("application/json; charset=utf-8");
   @JvmStatic
   private OkHttpClient mOkHttpClient;

   private final val connectTimeout: Long = 15L
   private final val logEnable: Boolean
   private final val readTimeout: Long = 20L
   private final val writeTimeout: Long = 20L


   private fun Builder.applyAliyunDns(): Builder {
      return var1.dns(AliyunDnsResolver.Companion.getInstance());
   }

   private fun createTrustAllSSLFactory(trustAllManager: TrustAllManager): SSLSocketFactory? {
      var var10000: Exception;
      label28: {
         var var4: SSLContext;
         try {
            var4 = SSLContext.getInstance("TLS");
         } catch (Exception var6) {
            var10000 = var6;
            break label28;
         }

         if (var4 == null) {
            return null;
         }

         try {
            var4.init(null, new TrustManager[]{var1}, new SecureRandom());
            return var4.getSocketFactory();
         } catch (Exception var5) {
            var10000 = var5;
         }
      }

      var10000.printStackTrace();
      return null;
   }

   public fun appendParams(url: String, params: Map<String, Any>?): String {
      var var3: StringBuilder;
      Intrinsics.g(var1, "url");
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append("?");
      label39:
      if (var2 != null && var2.isEmpty() xor true) {
         var var9: java.util.Set = var2.entrySet();

         var var10000: UnsupportedEncodingException;
         label35: {
            var var5: java.util.Iterator;
            try {
               var5 = var9.iterator();
            } catch (UnsupportedEncodingException var8) {
               var10000 = var8;
               break label35;
            }

            while (true) {
               var var4: java.lang.String;
               try {
                  if (!var5.hasNext()) {
                     break label39;
                  }

                  var4 = (var5.next() as Entry).getKey() as java.lang.String;
                  var10 = var2.get(var4);
               } catch (UnsupportedEncodingException var7) {
                  var10000 = var7;
                  break;
               }

               if (var10 != null) {
                  try {
                     var3.append(var4);
                     var3.append("=");
                     var3.append(URLEncoder.encode(var10.toString(), "utf-8"));
                     var3.append("&");
                  } catch (UnsupportedEncodingException var6) {
                     var10000 = var6;
                     break;
                  }
               }
            }
         }

         var10000.printStackTrace();
      }

      var var12: StringBuilder = var3.deleteCharAt(var3.length() - 1);
      Intrinsics.f(var12, "sb.deleteCharAt(sb.length - 1)");
      var1 = var12.toString();
      Intrinsics.f(var1, "sb.toString()");
      return var1;
   }

   public fun <T : RequestEntity<*>> checkUrl(requestEntity: T): Boolean {
      Intrinsics.g(var1, "requestEntity");
      return TextUtils.isEmpty(var1.getUrl()) xor true;
   }

   @SuppressLint(["AllowAllHostnameVerifier"])
   public fun createHttpClient(headers: HashMap<String, String>?): OkHttpClient {
      var var6: Builder = new Builder();
      if (AppManagerKt.getApplication() != null) {
         this.applyAliyunDns(var6).eventListenerFactory(DNSEventListener.Companion.getFACTORY());
      }

      var var5: TrustAllManager = new TrustAllManager();
      var var7: Builder = var6.hostnameVerifier(new AllowAllHostnameVerifier());
      var var11: SSLSocketFactory = this.createTrustAllSSLFactory(var5);
      Intrinsics.d(var11);
      var6 = var7.sslSocketFactory(var11, var5);
      var var9: TimeUnit = TimeUnit.SECONDS;
      var6 = var6.connectTimeout(this.connectTimeout, TimeUnit.SECONDS)
         .readTimeout(this.readTimeout, var9)
         .writeTimeout(this.writeTimeout, var9)
         .addInterceptor(new HostChangeInterceptor(var1));
      var var10: HttpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
      var var8: Level;
      if (this.logEnable) {
         var8 = Level.BODY;
      } else {
         if (this.logEnable) {
            throw new NoWhenBranchMatchedException();
         }

         var8 = Level.BASIC;
      }

      var10.level(var8);
      return var6.addInterceptor(var10)
         .addInterceptor(new ErrorInterceptor())
         .eventListenerFactory(RequestEventListener.Companion.getFACTORY())
         .retryOnConnectionFailure(true)
         .build();
   }

   public fun getBuilder(params: Map<String, String>?): okhttp3.Request.Builder {
      var var2: okhttp3.Request.Builder = new okhttp3.Request.Builder();
      if (var1 != null && var1.isEmpty() xor true) {
         var2.headers(Headers.Companion.of(var1));
      }

      return var2;
   }

   public fun getHttpClient(): OkHttpClient? {
      if (mOkHttpClient == null) {
         mOkHttpClient = createHttpClient$default(this, null, 1, null);
      }

      return mOkHttpClient;
   }

   public fun getPostForm(params: Map<String, Any>?): FormBody {
      var var2: okhttp3.FormBody.Builder = new okhttp3.FormBody.Builder(null, 1, null);
      if (var1 != null && var1.isEmpty() xor true) {
         for (Entry var5 : var1.entrySet()) {
            var var4: java.lang.String = var5.getKey() as java.lang.String;
            var var6: Any = var5.getValue();
            if (var6 is java.lang.String) {
               var6 = var6 as java.lang.String;
            } else if (var6 !is java.lang.Long
               && var6 !is java.lang.Double
               && var6 !is Integer
               && var6 !is java.lang.Short
               && var6 !is java.lang.Float
               && var6 !is java.lang.Byte) {
               var6 = JsonUtil.INSTANCE.toJson(var6);
            } else {
               var6 = var6.toString();
            }

            var2.add(var4, (java.lang.String)var6);
         }
      }

      return var2.build();
   }

   companion object Companion private constructor() {
      public const val errorCode: Int
      public final val instance: RequestServiceExec
         public final get() {
            return RequestServiceExec.access$getInstance$delegate$cp().getValue() as RequestServiceExec;
         }

      public final val json: MediaType?
      private final var mOkHttpClient: OkHttpClient?

   }
}
