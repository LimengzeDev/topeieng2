package com.tpln.core.exts

import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

public fun <T> MutableList<T>.findItem(condition: (T) -> Boolean): Pair<Int?, T?> {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "condition");
   var var3: java.util.Iterator = var0.iterator();

   for (int var2 = 0; var3.hasNext(); var2++) {
      var var4: Any = var3.next();
      if (var2 < 0) {
         CollectionsKt.u();
         throw null;
      }

      if (var1.invoke(var4) as java.lang.Boolean) {
         return new Pair(var2, var4);
      }
   }

   return new Pair(null, null);
}

public fun <T> MutableList<T>.removeWith(condition: (T) -> Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "condition");
   synchronized (var0){} // $VF: monitorenter 

   label38: {
      var var10000: java.lang.Throwable;
      label37: {
         var var2: java.util.Iterator;
         try {
            var2 = var0.iterator();
         } catch (java.lang.Throwable var4) {
            var10000 = var4;
            break label37;
         }

         while (true) {
            try {
               while (var2.hasNext()) {
                  if (var1.invoke(var2.next()) as java.lang.Boolean) {
                     var2.remove();
                  }
               }
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break;
            }

            try {
               break label38;
            } catch (java.lang.Throwable var3) {
               var10000 = var3;
               break;
            }
         }
      }

      // $VF: monitorexit
      throw var10000;
   }

   // $VF: monitorexit
}

@JvmSynthetic
public inline fun <reified T> List<T>?.toArrayList(): ArrayList<T> {
   var var1: Boolean;
   if (var0 != null && !var0.isEmpty()) {
      var1 = false;
   } else {
      var1 = true;
   }

   var var2: ArrayList;
   if (var1) {
      var2 = new ArrayList();
   } else {
      var2 = new ArrayList(var0);
   }

   return var2;
}

