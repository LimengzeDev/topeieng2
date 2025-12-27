package com.tpln.core.exts

import android.text.TextUtils
import kotlin.jvm.internal.Intrinsics

public fun <T> Any.doSomething(todo: () -> Unit) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "todo");
   var1.invoke();
}

public fun <T> CharSequence?.notnullTo(toDo: () -> T?): T? {
   Intrinsics.g(var1, "toDo");
   var var2: Any = var0;
   if (!TextUtils.isEmpty(var0)) {
      var2 = var1.invoke();
   }

   return (T)var2;
}

public fun <T> T?.nullTo(emptyDo: () -> T): T {
   Intrinsics.g(var1, "emptyDo");
   var var2: Any = var0;
   if (var0 == null) {
      var2 = var1.invoke();
   }

   return (T)var2;
}

public fun <T> Any?.todo(emptyDo: () -> T?, unEmptyDo: () -> T?): T? {
   Intrinsics.g(var1, "emptyDo");
   Intrinsics.g(var2, "unEmptyDo");
   if (var0 == null) {
      var0 = var1.invoke();
   } else {
      var0 = var2.invoke();
   }

   return (T)var0;
}

