package com.tpln.network.retrofit

import com.tpln.network.RequestServiceExec
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClass
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.Retrofit.Builder
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitToolFactory private constructor(headers: HashMap<String, String>?) {
   @JvmStatic
   public RetrofitToolFactory.Companion Companion = new RetrofitToolFactory.Companion(null);
   @Volatile
   @JvmStatic
   private RetrofitToolFactory instance;

   private final val _pools: Map<Class<*>, Any> = new HashMap()
   private final lateinit var mRetrofit: Retrofit

   init {
      var var3: OkHttpClient = RequestServiceExec.Companion.getInstance().createHttpClient(var1).newBuilder().build();
      var var2: java.lang.String = HostChangeInterceptor.Companion.getDEFAULT_HOST();
      var var4: java.lang.String = var2;
      if (var2 == null) {
         var4 = "";
      }

      var var6: Builder = new Builder();
      var6.g(var3);
      var6.b(new NullOnEmptyConverterFactory());
      var6.b(GsonConverterFactory.create());
      var6.c(var4);
      var var5: Retrofit = var6.e();
      Intrinsics.f(var5, "Builder()\n              …\n                .build()");
      this.mRetrofit = var5;
   }

   private fun getRetrofit(): Retrofit {
      if (this.mRetrofit != null) {
         return this.mRetrofit;
      } else {
         Intrinsics.x("mRetrofit");
         throw null;
      }
   }

   public fun <T> getService(clazz: Class<T>): T {
      Intrinsics.g(var1, "clazz");
      return (T)(if (this._pools.containsKey(var1)) this._pools.get(var1) else this.getRetrofit().b(var1));
   }

   companion object Companion private constructor() {
      public final var instance: RetrofitToolFactory?
         internal set


      public fun getInstance(headers: HashMap<String, String>?): RetrofitToolFactory {
         label23: {
            if (this.getInstance() == null) {
               var var2: KClass = Reflection.b(RetrofitToolFactory.class);
               synchronized (var2){} // $VF: monitorenter 

               try {
                  var var3: RetrofitToolFactory.Companion = RetrofitToolFactory.Companion;
                  if (RetrofitToolFactory.Companion.getInstance() == null) {
                     var3.setInstance(new RetrofitToolFactory(var1, null));
                  }
               } catch (java.lang.Throwable var5) {
                  // $VF: monitorexit
               }

               // $VF: monitorexit
            }

            var var8: RetrofitToolFactory = this.getInstance();
            Intrinsics.d(var8);
            return var8;
         }
      }
   }
}
