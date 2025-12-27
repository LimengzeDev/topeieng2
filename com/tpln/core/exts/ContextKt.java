package com.tpln.core.exts

import android.app.ActivityManager
import android.app.Application
import android.app.ActivityManager.RunningAppProcessInfo
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.os.Process
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.inputmethod.InputMethodManager
import androidx.core.content.ContextCompat
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.R
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import java.util.ArrayList
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject

public fun Context.checkPermission(permission: String?): Boolean {
   Intrinsics.g(var0, "<this>");
   var var4: Boolean = TextUtils.isEmpty(var1);
   var var2: Boolean = false;
   if (!var4) {
      Intrinsics.d(var1);
      var2 = false;
      if (ContextCompat.checkSelfPermission(var0, var1) == 0) {
         var2 = true;
      }
   }

   return var2;
}

public fun Context.checkPermissions(permissions: Array<String>): List<String> {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "permissions");
   var var4: ArrayList = new ArrayList();
   var var3: Int = var1.length;

   for (int var2 = 0; var2 < var3; var2++) {
      var var5: java.lang.String = var1[var2];
      if (!checkPermission(var0, var1[var2])) {
         var4.add(var5);
      }
   }

   return var4;
}

public fun Context.getColor(colorId: Int): Int? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return var3.getColor(var1);
      }
   }

   return null;
}

public fun Context.getCurrentProcessName(): String {
   Intrinsics.g(var0, "<this>");
   var var2: Int = Process.myPid();
   var var4: ActivityManager = var0.getSystemService("activity") as ActivityManager;
   var var5: java.lang.String = null;
   if (var4 != null) {
      var var8: java.util.List = var4.getRunningAppProcesses();
      var5 = null;
      if (var8 != null) {
         label30: {
            for (var6 : var8) {
               var var1: Boolean;
               if ((var6 as RunningAppProcessInfo).pid == var2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (var1) {
                  break label30;
               }
            }

            var6 = null;
         }

         var var10: RunningAppProcessInfo = var6 as RunningAppProcessInfo;
         var5 = null;
         if (var10 != null) {
            var5 = var10.processName;
         }
      }
   }

   var var7: java.lang.String = var5;
   if (var5 == null) {
      var7 = "";
   }

   return var7;
}

public fun Context.getDimens(dimensId: Int): Int? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return (int)var3.getDimension(var1);
      }
   }

   return null;
}

public fun Context.getDrawale(resId: Int): Drawable? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return var3.getDrawable(var1);
      }
   }

   return null;
}

public fun Context.getIntArray(arrayId: Int): IntArray? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return var3.getIntArray(var1);
      }
   }

   return null;
}

public fun Context.getString(strId: Int): String? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return var3.getString(var1);
      }
   }

   return null;
}

public fun Context.getStringArray(arrayId: Int): Array<String>? {
   Intrinsics.g(var0, "<this>");
   var var2: Application = AppManagerKt.getApplication();
   if (var2 != null) {
      var var3: Resources = var2.getResources();
      if (var3 != null) {
         return var3.getStringArray(var1);
      }
   }

   return null;
}

public fun Context.inflate(layoutResId: Int): View {
   Intrinsics.g(var0, "<this>");
   var var2: View = LayoutInflater.from(var0).inflate(var1, null);
   Intrinsics.f(var2, "from(this).inflate(layoutResId, null)");
   return var2;
}

public fun Context.isInstalledApkByName(packageName: String?): Boolean {
   Intrinsics.g(var0, "<this>");
   return AppInstallUtilsKt.isInstallApkByName(var1, var0);
}

public fun Context?.navigation(path: String?): Postcard? {
   var var2: Postcard;
   if (var0 != null && !TextUtils.isEmpty(var1)) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("router path = ");
      var3.append(var1);
      L.d(var3.toString());
      var2 = ARouter.getInstance().build(var1);
   } else {
      var2 = null;
   }

   return var2;
}

public fun Context?.navigationWithAnim(path: String?): Postcard? {
   var var2: Postcard;
   if (var0 != null && !TextUtils.isEmpty(var1)) {
      var var3: StringBuilder = new StringBuilder();
      var3.append("router path = ");
      var3.append(var1);
      L.d(var3.toString());
      var2 = ARouter.getInstance().build(var1).withTransition(R.anim.in_from_right, R.anim.out_to_left).withBoolean("hasAnim", true);
   } else {
      var2 = null;
   }

   return var2;
}

public fun Context?.showOrHideKeyboard(view: View?, isShow: Boolean) {
   if (var0 != null && var1 != null) {
      var var3: InputMethodManager = var0.getSystemService("input_method") as InputMethodManager;
      if (var3 != null) {
         if (var2) {
            var3.showSoftInput(var1, 0);
         } else {
            var3.hideSoftInputFromWindow(var1.getWindowToken(), 2);
         }
      }
   }
}

@JvmSynthetic
fun `showOrHideKeyboard$default`(var0: Context, var1: View, var2: Boolean, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   showOrHideKeyboard(var0, var1, var2);
}

public fun Context.stringFormat(str: Int, value: Float): String? {
   Intrinsics.g(var0, "<this>");
   var var4: java.lang.String = var0.getString(var1);
   var var3: StringCompanionObject = StringCompanionObject.a;
   Intrinsics.f(var4, "this");
   var var5: java.lang.String = java.lang.String.format(var4, Arrays.copyOf(new Object[]{var2}, 1));
   Intrinsics.f(var5, "format(format, *args)");
   return var5;
}

public fun Context.stringFormat(str: Int, value: Int): String? {
   Intrinsics.g(var0, "<this>");
   var var3: java.lang.String = var0.getString(var1);
   var var4: StringCompanionObject = StringCompanionObject.a;
   Intrinsics.f(var3, "this");
   var var5: java.lang.String = java.lang.String.format(var3, Arrays.copyOf(new Object[]{var2}, 1));
   Intrinsics.f(var5, "format(format, *args)");
   return var5;
}

public fun Context.stringFormat(str: Int, value1: Int, value2: Int): String? {
   Intrinsics.g(var0, "<this>");
   var var4: java.lang.String = var0.getString(var1);
   var var5: StringCompanionObject = StringCompanionObject.a;
   Intrinsics.f(var4, "this");
   var var6: java.lang.String = java.lang.String.format(var4, Arrays.copyOf(new Object[]{var2, var3}, 2));
   Intrinsics.f(var6, "format(format, *args)");
   return var6;
}

public fun Context.stringFormat(str: Int, value: String?): String? {
   Intrinsics.g(var0, "<this>");
   var var3: java.lang.String = var0.getString(var1);
   var var4: StringCompanionObject = StringCompanionObject.a;
   Intrinsics.f(var3, "this");
   var var5: java.lang.String = java.lang.String.format(var3, Arrays.copyOf(new Object[]{var2}, 1));
   Intrinsics.f(var5, "format(format, *args)");
   return var5;
}

public fun Context.stringFormat(str: Int, value1: String?, value2: String?): String? {
   Intrinsics.g(var0, "<this>");
   var var5: java.lang.String = var0.getString(var1);
   var var4: StringCompanionObject = StringCompanionObject.a;
   Intrinsics.f(var5, "this");
   var var6: java.lang.String = java.lang.String.format(var5, Arrays.copyOf(new Object[]{var2, var3}, 2));
   Intrinsics.f(var6, "format(format, *args)");
   return var6;
}

public fun Context.stringFormat(str: Int, value1: String?, value2: String?, value3: String?, value4: String?): String? {
   Intrinsics.g(var0, "<this>");
   var var7: java.lang.String;
   if (var1 <= -1) {
      var7 = null;
   } else {
      var var6: java.lang.String = var0.getString(var1);
      var var8: StringCompanionObject = StringCompanionObject.a;
      Intrinsics.f(var6, "this");
      var7 = java.lang.String.format(var6, Arrays.copyOf(new Object[]{var2, var3, var4, var5}, 4));
      Intrinsics.f(var7, "format(format, *args)");
   }

   return var7;
}

