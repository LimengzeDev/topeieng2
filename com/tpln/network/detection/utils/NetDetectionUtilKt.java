package com.tpln.network.detection.utils

import android.text.TextUtils
import com.tpln.network.detection.task.TaskCallBack
import com.tpln.network.detection.task.TraceTask
import java.net.URL
import java.util.Arrays
import java.util.HashMap
import java.util.LinkedHashMap
import java.util.Locale
import java.util.Map.Entry
import java.util.concurrent.ConcurrentHashMap
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable
import retrofit2.HttpException

private final val detectionRequestCache: ConcurrentHashMap<String, TraceTask> = new ConcurrentHashMap()
private final val diagnosticHttpCodes: List<Int> = CollectionsKt.n(new Integer[]{400, 404, 500, 502, 503, 504})

@JvmSynthetic
fun `access$getDetectionRequestCache$p`(): ConcurrentHashMap {
   return detectionRequestCache;
}

private fun clearExpiredCache() {
   var var3: ConcurrentHashMap = detectionRequestCache;
   if (detectionRequestCache.isEmpty() xor true) {
      var var2: ConcurrentHashMap = new ConcurrentHashMap();
      var var0: Long = System.currentTimeMillis();

      for (Entry var4 : var3.entrySet()) {
         if (var0 - (var4.getValue() as TraceTask).getCreateTime() < (long)3600000) {
            var2.put(var4.getKey(), var4.getValue());
         }
      }

      var3 = detectionRequestCache;
      detectionRequestCache.clear();
      var3.putAll(var2);
   }
}

public fun createCustomMap(vararg pair: Pair<String, Any>): HashMap<String, Any> {
   Intrinsics.g(var0, "pair");
   return MapsKt.k(Arrays.copyOf(var0, var0.length));
}

public fun getDomainName(url: String?): String {
   if (var0 != null) {
      var var10000: Exception;
      label32: {
         label37: {
            try {
               if (StringsKt.K(var0, "http", false, 2, null)) {
                  break label37;
               }
            } catch (Exception var4) {
               var10000 = var4;
               break label32;
            }

            var var1: java.lang.String = var0;

            try {
               if (!StringsKt.K(var0, "https", false, 2, null)) {
                  return var1;
               }
            } catch (Exception var3) {
               var10000 = var3;
               break label32;
            }
         }

         try {
            var var9: java.lang.String = new URL(var0).getHost();
            Intrinsics.f(var9, "{\n                val la…astUrl.host\n            }");
            return var9;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }

   return "";
}

public fun isFinishUpload(): Boolean {
   var var0: Boolean;
   if (detectionRequestCache.size() == 0) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun needDetection(code: Int, message: String?, e: Throwable?): Boolean {
   var var3: java.util.List = diagnosticHttpCodes;
   if (diagnosticHttpCodes.contains(var0)) {
      return true;
   } else if (var2 is HttpException && var3.contains((var2 as HttpException).code())) {
      return true;
   } else {
      var var5: java.lang.String = var1;
      if (var1 == null) {
         if (var2 != null) {
            var5 = var2.getMessage();
         } else {
            var5 = null;
         }
      }

      if (var5 != null) {
         var1 = var5.toLowerCase(Locale.ROOT);
         Intrinsics.f(var1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
         if (StringsKt.P(var1, "connection timed out", false, 2, null)
            || StringsKt.P(var1, "no route to host", false, 2, null)
            || StringsKt.P(var1, "dns lookup failed", false, 2, null)) {
            return true;
         }
      }

      return false;
   }
}

@JvmSynthetic
fun `needDetection$default`(var0: Int, var1: java.lang.String, var2: java.lang.Throwable, var3: Int, var4: Any): Boolean {
   if ((var3 and 1) != 0) {
      var0 = 0;
   }

   if ((var3 and 2) != 0) {
      var1 = null;
   }

   if ((var3 and 4) != 0) {
      var2 = null;
   }

   return needDetection(var0, var1, var2);
}

@JvmOverloads
fun netDetectionTask(var0: java.lang.String?) {
   netDetectionTask$default(var0, false, null, null, 14, null);
}

@JvmOverloads
fun netDetectionTask(var0: java.lang.String?, var1: Boolean) {
   netDetectionTask$default(var0, var1, null, null, 12, null);
}

@JvmOverloads
fun netDetectionTask(var0: java.lang.String?, var1: Boolean, var2: MutableMap<java.lang.String, Any>) {
   Intrinsics.g(var2, "customMapData");
   netDetectionTask$default(var0, var1, var2, null, 8, null);
}

@JvmOverloads
public fun netDetectionTask(url: String?, isNeedPing: Boolean, customMapData: Map<String, Any>, callBack: TaskCallBack?) {
   Intrinsics.g(var2, "customMapData");
   if (!TextUtils.isEmpty(var0)) {
      Intrinsics.d(var0);
      clearExpiredCache();
      var var4: java.lang.String = getDomainName(var0);
      var var5: ConcurrentHashMap = detectionRequestCache;
      if (!detectionRequestCache.containsKey(var4)) {
         var var6: TraceTask = new TraceTask(var4, new TaskCallBack(var3, var4) {
            final TaskCallBack $callBack;
            final java.lang.String $host;

            @Override
            public void onFailed(@Nullable Exception var1) {
            }

            @Override
            public void onFinish(@Nullable java.lang.String var1) {
            }

            @Override
            public void onGetOSSTokenStatus(@Nullable java.lang.Boolean var1) {
            }

            @Override
            public void onUpdated(@Nullable java.lang.String var1) {
            }

            @Override
            public void onUploadStatus(@Nullable java.lang.Boolean var1) {
            }
         });
         var6.setAlwaysPing(var1);
         var6.setCustomDataMap(var2);
         var6.setUrl(var0);
         var6.doTask();
         var5.put(var4, var6);
      }
   }
}

@JvmSynthetic
fun `netDetectionTask$default`(var0: java.lang.String, var1: Boolean, var2: java.util.Map, var3: TaskCallBack, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var1 = true;
   }

   if ((var4 and 4) != 0) {
      var2 = new LinkedHashMap();
   }

   if ((var4 and 8) != 0) {
      var3 = null;
   }

   netDetectionTask(var0, var1, (java.util.Map<java.lang.String, ? extends Object>)var2, var3);
}

