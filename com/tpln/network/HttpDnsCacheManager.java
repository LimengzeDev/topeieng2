package com.tpln.network

import android.util.LruCache
import com.tpln.network.webviewext.HelperManagerKt
import java.net.InetAddress
import kotlin.jvm.internal.Intrinsics

class HttpDnsCacheManager {
   private final val cache: LruCache<String, List<InetAddress>?> = new LruCache(1000)


   public fun clearIp(hostname: String) {
      Intrinsics.g(var1, "hostname");
      this.cache.remove(var1);
   }

   public fun getCachedIp(hostname: String): List<InetAddress>? {
      Intrinsics.g(var1, "hostname");
      return this.cache.get(HelperManagerKt.extractHostToClient(var1)) as java.util.List<InetAddress>;
   }

   public fun updateCache(hostname: String, ips: List<InetAddress>) {
      Intrinsics.g(var1, "hostname");
      Intrinsics.g(var2, "ips");
      if (var2.isEmpty() xor true) {
         this.cache.put(var1, var2);
      } else {
         this.cache.remove(var1);
      }
   }
}
