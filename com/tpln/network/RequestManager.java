package com.tpln.network

import android.text.TextUtils
import com.tpln.network.entity.HostEntity
import com.tpln.network.entity.PostEntity
import com.tpln.network.entity.ResponseEntity
import com.tpln.network.retrofit.HostChangeInterceptor
import java.util.HashMap
import java.util.Map.Entry
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class RequestManager {
   @JvmStatic
   public RequestManager.Companion Companion = new RequestManager.Companion(null);
   @JvmStatic
   private HashMap<java.lang.String, java.lang.String> baseUrl = new HashMap<>();
   @JvmStatic
   private java.lang.String http = "http://";
   @JvmStatic
   private java.lang.String https = "https://";
   @JvmStatic
   private Lazy<RequestManager> instance$delegate = LazyKt.b(<unrepresentable>.INSTANCE);


   public fun <T : ResponseEntity<*>> postAsync(params: PostEntity<T>) {
      Intrinsics.g(var1, "params");
   }

   public fun <T : ResponseEntity<*>, R> postExc(params: PostEntity<T>): ResponseEntity<R> {
      Intrinsics.g(var1, "params");
      var var2: ResponseEntity = new ResponseEntity();
      BuildersKt.d(GlobalScope.a, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
         int label;

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return null;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return null;
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            return null;
         }
      }, 3, null);
      return var2;
   }

   companion object Companion private constructor() {
      public final var baseUrl: HashMap<String, String>
         internal set
      private const val http: String
      private const val https: String
      public final val instance: RequestManager
         public final get() {
            return RequestManager.access$getInstance$delegate$cp().getValue() as RequestManager;
         }



      public fun addOrUpdateMapUrls(map: HashMap<String, HostEntity>) {
         Intrinsics.g(var1, "map");
         HostChangeInterceptor.Companion.putUrls(var1);
      }

      public fun addOrUpdateUrl(key: String, url: String?, suffix: String) {
         Intrinsics.g(var1, "key");
         Intrinsics.g(var3, "suffix");
         if (var2 != null && !TextUtils.isEmpty(var2)) {
            var var4: HashMap = new HashMap();
            var4.put(var1, new HostEntity(var2, var3));
            this.addOrUpdateMapUrls(var4);
         }
      }

      public fun setBaseUrl(urls: HashMap<String, String>?, httpType: HttpType) {
         Intrinsics.g(var2, "httpType");
         if (var1 != null) {
            for (Entry var7 : var1.entrySet()) {
               if (var2 === HttpType.Http) {
                  if (!TextUtils.isEmpty(var7.getValue() as java.lang.CharSequence)) {
                     if (StringsKt.K(var7.getValue() as java.lang.String, "http://", false, 2, null)) {
                        RequestManager.Companion.getBaseUrl().put((java.lang.String)var7.getKey(), (java.lang.String)var7.getValue());
                     } else {
                        var var5: HashMap = RequestManager.Companion.getBaseUrl();
                        var var4: Any = var7.getKey();
                        var var8: java.lang.String = var7.getValue() as java.lang.String;
                        var var9: java.lang.String;
                        if (StringsKt.K(var8, "https://", false, 2, null)) {
                           var9 = StringsKt.E(var8, "https://", "http://", false, 4, null);
                        } else {
                           var var6: StringBuilder = new StringBuilder();
                           var6.append("http://");
                           var6.append(var8);
                           var9 = var6.toString();
                        }

                        var5.put(var4, var9);
                     }
                  }
               } else if (!TextUtils.isEmpty(var7.getValue() as java.lang.CharSequence)) {
                  if (StringsKt.K(var7.getValue() as java.lang.String, "https://", false, 2, null)) {
                     RequestManager.Companion.getBaseUrl().put((java.lang.String)var7.getKey(), (java.lang.String)var7.getValue());
                  } else {
                     var var13: HashMap = RequestManager.Companion.getBaseUrl();
                     var var12: Any = var7.getKey();
                     var var14: java.lang.String = var7.getValue() as java.lang.String;
                     var var10: java.lang.String;
                     if (StringsKt.K(var14, "http://", false, 2, null)) {
                        var10 = StringsKt.E(var14, "http://", "https://", false, 4, null);
                     } else {
                        var var11: StringBuilder = new StringBuilder();
                        var11.append("https://");
                        var11.append(var14);
                        var10 = var11.toString();
                     }

                     var13.put(var12, var10);
                  }
               }
            }
         }
      }
   }

   enum class RequestType {
      @JvmStatic
      GET,
      @JvmStatic
      POST;
      @JvmStatic
      private RequestManager.RequestType[] $VALUES = $values();

   }
}
