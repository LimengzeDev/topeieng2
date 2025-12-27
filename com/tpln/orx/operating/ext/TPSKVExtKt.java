package com.tpln.orx.operating.ext

import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.DateUtil
import kotlin.jvm.internal.Intrinsics

private const val DATE_KEY: String = "date_key"

public fun TPSKV.isClickedHoverView(studentId: String?) {
   Intrinsics.g(var0, "<this>");
   var var4: java.lang.String = DateUtil.INSTANCE.timeLongToSimple(System.currentTimeMillis());
   var var2: TPS = TPS.INSTANCE;
   var var3: StringBuilder = new StringBuilder();
   var3.append("date_key");
   var3.append(var1);
   var2.set(var3.toString(), var4);
}

public fun TPSKV.isHoverViewFirstLoad(studentId: String?): Boolean {
   Intrinsics.g(var0, "<this>");
   var var4: TPS = TPS.INSTANCE;
   var var5: StringBuilder = new StringBuilder();
   var5.append("date_key");
   var5.append(var1);
   var var6: java.lang.String = var4.get(var5.toString(), "") as java.lang.String;
   var1 = DateUtil.INSTANCE.timeLongToSimple(System.currentTimeMillis());
   var var3: Boolean = false;
   var var2: Boolean;
   if (var6 != null && var6.length() != 0) {
      var2 = false;
   } else {
      var2 = true;
   }

   if (var2 || !Intrinsics.b(var1, var6)) {
      var3 = true;
   }

   return var3;
}

