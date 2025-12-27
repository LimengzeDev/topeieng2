package com.tpln.preload

import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import kotlin.jvm.internal.Intrinsics

public fun TPSKV.getDownloadData(): String {
   Intrinsics.g(var0, "<this>");
   var var1: TPS = TPS.INSTANCE;
   var var2: StringBuilder = new StringBuilder();
   var2.append("key.");
   var2.append(TPSKV.INSTANCE.getStudentId());
   var2.append(".downloadInfo");
   return var1.get(var2.toString(), "") as java.lang.String;
}

public fun TPSKV.setDownloadData(downloadData: String?) {
   Intrinsics.g(var0, "<this>");
   var var2: TPS = TPS.INSTANCE;
   var var4: StringBuilder = new StringBuilder();
   var4.append("key.");
   var4.append(TPSKV.INSTANCE.getStudentId());
   var4.append(".downloadInfo");
   var var3: java.lang.String = var4.toString();
   var var5: java.lang.String = var1;
   if (var1 == null) {
      var5 = "";
   }

   var2.set(var3, var5);
}

