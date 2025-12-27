package com.tpln.crashlib.bandage

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.crashlib.bandage.entity.CrashClassBean
import java.lang.reflect.Type
import java.util.LinkedHashMap
import kotlin.jvm.internal.Intrinsics

public const val CRASH_DATA: String = "crash_data"
public const val CRASH_FILEPATH: String = "crash_filepath"
public const val REPORT_DATA: String = "report_data"

public fun TPSKV.getCrashData(): MutableMap<String, List<CrashClassBean>> {
   Intrinsics.g(var0, "<this>");
   var var3: java.lang.String = TPS.INSTANCE.get("crash_data", "");
   var var2: Type = (new TypeToken<java.util.Map<java.lang.String, java.util.List<? extends CrashClassBean>>>() {
   }).getType();
   var var1: Boolean;
   if (var3 != null && var3.length() != 0) {
      var1 = false;
   } else {
      var1 = true;
   }

   var var4: Any;
   if (var1) {
      var4 = new LinkedHashMap();
   } else {
      var4 = new Gson().fromJson(var3, var2);
      Intrinsics.f(var4, "{\n        Gson().fromJson(crashData,type)\n    }");
      var4 = var4 as java.util.Map;
   }

   return (java.util.Map<java.lang.String, java.util.List<CrashClassBean>>)var4;
}

public fun TPSKV.getCrashFilepath(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("crash_filepath", "");
}

public fun TPSKV.getLazyReportData(): String {
   Intrinsics.g(var0, "<this>");
   return TPS.INSTANCE.get("report_data", "");
}

public fun TPSKV.removeLazyReportData() {
   Intrinsics.g(var0, "<this>");
   TPS.INSTANCE.remove("report_data");
}

public fun TPSKV.setCrashData(crashData: MutableMap<String, List<CrashClassBean>>) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "crashData");
   var var2: TPS = TPS.INSTANCE;
   var var3: java.lang.String = new Gson().toJson(var1);
   Intrinsics.f(var3, "Gson().toJson(crashData)");
   var2.set("crash_data", var3);
}

public fun TPSKV.setCrashFilepath(crashFilePath: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "crashFilePath");
   TPS.INSTANCE.set("crash_filepath", var1);
}

public fun TPSKV.setLazyReportData(reportData: String) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "reportData");
   TPS.INSTANCE.set("report_data", var1);
}

