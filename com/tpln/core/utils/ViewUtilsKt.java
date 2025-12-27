package com.tpln.core.utils

import android.app.Application
import android.content.Context
import android.content.res.Resources
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.LayoutParams
import android.widget.GridView
import android.widget.ListAdapter
import com.tpln.core.R
import java.util.WeakHashMap
import kotlin.jvm.internal.Intrinsics

private final val interceptFastClick: WeakHashMap<String, Long>
public final var mLayoutInflater: LayoutInflater?
   internal set

public fun inflateView(layoutResId: Int?, rootView: ViewGroup?): View {
   if (var0 != null) {
      var var2: Int = var0.intValue();
      var var5: View;
      if (mLayoutInflater != null) {
         var5 = mLayoutInflater.inflate(var2, var1, false);
      } else {
         var5 = null;
      }

      if (var5 != null) {
         return var5;
      }
   }

   var var8: Application = AppManagerKt.getApplication();
   var var6: Context = null;
   if (var8 != null) {
      var6 = var8.getApplicationContext();
   }

   return new View(var6);
}

@JvmSynthetic
fun `inflateView$default`(var0: Int, var1: ViewGroup, var2: Int, var3: Any): View {
   if ((var2 and 2) != 0) {
      var1 = null;
   }

   return inflateView(var0, var1);
}

@JvmOverloads
fun interceptFastClick(var0: Any?): Boolean {
   return interceptFastClick$default(var0, 0, 2, null);
}

@JvmOverloads
public fun interceptFastClick(obj: Any?, spaceTime: Int): Boolean {
   var var2: Boolean = false;
   if (var0 != null) {
      var var4: Long = System.currentTimeMillis();
      var var8: WeakHashMap = interceptFastClick;
      var var7: java.lang.Long = interceptFastClick.get(java.lang.String.valueOf(System.identityHashCode(var0)));
      var var6: java.lang.Long = var7;
      if (var7 == null) {
         var6 = 0L;
      }

      Intrinsics.f(var6, "interceptFastClick[Syste…ode(obj).toString()] ?: 0");
      var2 = false;
      if (var4 - var6.longValue() >= (long)var1) {
         var2 = true;
      }

      var8.put(java.lang.String.valueOf(System.identityHashCode(var0)), var4);
   }

   return var2;
}

@JvmSynthetic
fun `interceptFastClick$default`(var0: Any, var1: Int, var2: Int, var3: Any): Boolean {
   if ((var2 and 2) != 0) {
      var1 = 1000;
   }

   return interceptFastClick(var0, var1);
}

public fun setGridOrListViewHeightBasedOnChildren(listView: GridView, numColumns: Int, verticalSpacing: Int) {
   Intrinsics.g(var0, "listView");
   var var7: ListAdapter = var0.getAdapter();
   if (var7 != null) {
      var var5: Int = var7.getCount() - 1;
      var var4: Int = 0;
      var var3: Int = 0;

      while (var4 < var5) {
         var var6: View = var7.getView(var4, null, var0);
         var6.measure(0, 0);
         var3 += var6.getMeasuredHeight() + var2;
         var4 += var1;
      }

      var var10: LayoutParams = var0.getLayoutParams();
      var var9: Int = var3 - var2;
      var10.height = var3 - var2;
      if (var1 >= var5) {
         label22: {
            var var11: Application = AppManagerKt.getApplication();
            if (var11 != null) {
               var var12: Resources = var11.getResources();
               if (var12 != null) {
                  var1 = var12.getDimensionPixelOffset(R.dimen.dp_4);
                  break label22;
               }
            }

            var1 = 8;
         }

         var10.height = var3 + var1;
      } else {
         var10.height = var9;
      }

      var0.setLayoutParams(var10);
   }
}

public fun updateLayoutInflater() {
   var var0: Application = AppManagerKt.getApplication();
   var var1: Context;
   if (var0 != null) {
      var1 = var0.getApplicationContext();
   } else {
      var1 = null;
   }

   mLayoutInflater = LayoutInflater.from(var1);
}

