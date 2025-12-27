package com.tpln.network.webviewext

import java.io.Serializable
import java.util.HashMap
import java.util.concurrent.ExecutorService
import okhttp3.Response
import okhttp3.Request.Builder

class WebRequestManager {
   @JvmStatic
   public WebRequestManager.Companion Companion = new WebRequestManager.Companion(null);
   @JvmStatic
   private Lazy<WebRequestManager> instance$delegate = LazyKt.b(<unrepresentable>.INSTANCE);

   private final val defaultCallbackName: String
   public final val executor: ExecutorService


   @JvmStatic
   fun `getWithWeb$lambda-2`(
      var0: WebRequestManager, var1: java.lang.String, var2: java.lang.String, var3: java.lang.String, var4: WebResponseListener, var5: java.lang.String
   ) {
   }

   private fun handleResponse(uuid: String, url: String, callbackMethodName: String, response: Response, mWebResponseListener: WebResponseListener) {
   }

   private fun jsonToMap(json: String): HashMap<String, Any> {
      return null;
   }

   private fun performRequest(
      uuid: String,
      url: String,
      headers: String,
      requestBuilderCustomizer: (Builder) -> Builder,
      mWebResponseListener: WebResponseListener,
      callbackMethodName: String
   ) {
   }

   @JvmStatic
   fun `postWithWeb$lambda-4`(
      var0: java.lang.String,
      var1: WebRequestManager,
      var2: java.lang.String,
      var3: java.lang.String,
      var4: java.lang.String,
      var5: WebResponseListener,
      var6: java.lang.String
   ) {
   }

   @JvmStatic
   fun `postWithWeb$lambda-4$lambda-3`(var0: WebResponseListener, var1: java.lang.String, var2: java.lang.String, var3: java.lang.String) {
   }

   public fun getWithWeb(uuid: String, url: String, headers: String, callbackMethodName: String, mWebResponseListener: WebResponseListener) {
   }

   public fun postWithWeb(uuid: String, url: String, headers: String, postParams: String, callbackMethodName: String, mWebResponseListener: WebResponseListener) {
   }

   public fun request(jsonStr: String?, mHttpResponseListener: WebResponseListener) {
   }

   companion object Companion private constructor() {
      public final val instance: WebRequestManager
         public final get() {
            return null;
         }


   }

   data class ErrorResponse(protocol: String, code: Int, message: String, url: String) : Serializable {
      public final val code: Int
      public final val message: String
      public final val protocol: String
      public final val url: String


      public operator fun component1(): String {
         return null;
      }

      public operator fun component2(): Int {
         return 0;
      }

      public operator fun component3(): String {
         return null;
      }

      public operator fun component4(): String {
         return null;
      }

      public fun copy(protocol: String, code: Int, message: String, url: String): com.tpln.network.webviewext.WebRequestManager.ErrorResponse {
         return null;
      }

      public override operator fun equals(other: Any?): Boolean {
         return false;
      }

      public override fun hashCode(): Int {
         return 0;
      }

      public override fun toString(): String {
         return null;
      }
   }
}
