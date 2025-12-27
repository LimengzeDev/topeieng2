package com.tpln.core.storage.cache

import java.lang.ref.SoftReference
import java.util.HashMap
import java.util.WeakHashMap
import kotlin.jvm.internal.Intrinsics

class CacheUtil private constructor() {
   @JvmStatic
   public CacheUtil.Companion Companion = new CacheUtil.Companion(null);
   @JvmStatic
   private Lazy<CacheUtil> instance$delegate = LazyKt.b(<unrepresentable>.INSTANCE);

   private final val cacheSoftHashMap: HashMap<String, SoftReference<String>> = new HashMap()
   private final var cacheWeakHashMap: WeakHashMap<String, String> = new WeakHashMap()


   public fun getSoft(key: String): String? {
      Intrinsics.g(var1, "key");
      var var2: SoftReference = this.cacheSoftHashMap.get(var1);
      if (var2 != null) {
         var1 = var2.get() as java.lang.String;
      } else {
         var1 = null;
      }

      return var1;
   }

   public fun getWeak(key: String): String? {
      Intrinsics.g(var1, "key");
      return this.cacheWeakHashMap.get(var1);
   }

   public fun setSoft(key: String, value: String?) {
      Intrinsics.g(var1, "key");
      if (var2 != null) {
         this.cacheSoftHashMap.put(var1, new SoftReference<>(var2));
      }
   }

   public fun setWeak(key: String, value: String?) {
      Intrinsics.g(var1, "key");
      if (var2 != null) {
         this.cacheWeakHashMap.put(var1, var2);
      }
   }

   companion object Companion private constructor() {
      public final val instance: CacheUtil
         public final get() {
            return CacheUtil.access$getInstance$delegate$cp().getValue() as CacheUtil;
         }


   }
}
