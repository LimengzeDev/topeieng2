package com.tpln.enbook.base.global

import com.tpln.core.storage.TPSKV
import kotlin.jvm.internal.Intrinsics

public final var enBookLogUploading: Boolean
   internal set

public fun getLanguageCtrlShow(): Boolean {
   return Intrinsics.b(TPSKV.INSTANCE.getLanguage(), "zh_CN") xor true;
}

public fun getStringContainsContent(allString: String, content: String, isReplace: Boolean): String {
   Intrinsics.g(var0, "allString");
   Intrinsics.g(var1, "content");
   if (StringsKt.P(var0, var1, false, 2, null)) {
      var var3: java.lang.String = var0;
      if (var2) {
         var3 = StringsKt.E(var0, var1, "", false, 4, null);
      }

      return var3;
   } else {
      return "";
   }
}

