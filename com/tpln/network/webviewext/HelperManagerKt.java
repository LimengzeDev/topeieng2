package com.tpln.network.webviewext

import kotlin.jvm.internal.Intrinsics

public fun extractHostToClient(input: String): String? {
   Intrinsics.g(var0, "input");
   var var4: MatchResult = Regex.find$default(new Regex("^(?:(https?|ws|wss|ftp)://)?([^:/?#]+)(?::(\\d+))?.*$"), var0, 0, 2, null);
   var0 = null;
   if (var4 != null) {
      var var5: java.util.List = var4.getGroupValues();
      var0 = null;
      if (var5 != null) {
         var0 = CollectionsKt.i0(var5, 2) as java.lang.String;
      }
   }

   return var0;
}

