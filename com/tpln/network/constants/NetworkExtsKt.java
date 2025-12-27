package com.tpln.network.constants

import com.tpln.network.entity.HostEntity
import com.tpln.network.retrofit.HostChangeInterceptor
import kotlin.jvm.internal.Intrinsics

public fun getDomain(key: String): String {
   Intrinsics.g(var0, "key");
   var var2: HostEntity = HostChangeInterceptor.Companion.getDomainMap$network_release().get(var0);
   if (var2 != null) {
      var var1: java.lang.String = var2.getHost();
      if (var1 != null) {
         return var1;
      }
   }

   return "";
}

@JvmSynthetic
fun `getDomain$default`(var0: java.lang.String, var1: Int, var2: Any): java.lang.String {
   if ((var1 and 1) != 0) {
      var0 = "base";
   }

   return getDomain(var0);
}

