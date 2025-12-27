package com.tpln.core.utils

import android.app.Application
import android.content.Context
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.util.DisplayMetrics
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import java.util.Arrays
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject

object ResourceUtils private constructor() {
   @JvmStatic
   public ResourceUtils INSTANCE = new ResourceUtils();

   public final var isChange: Boolean = true
      internal set
   private final var resources: Resources?


   @JvmStatic
   public fun getColor(colorId: Int): Int? {
      var var1: Resources = INSTANCE.getResource();
      var var2: Int;
      if (var1 != null) {
         var2 = var1.getColor(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun getDimens(dimensId: Int): Int? {
      var var1: Resources = INSTANCE.getResource();
      var var2: Int;
      if (var1 != null) {
         var2 = (int)var1.getDimension(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun getDrawable(drawableName: String): Int? {
      Intrinsics.g(var0, "drawableName");
      var var1: Resources = INSTANCE.getResource();
      var var2: Int;
      if (var1 != null) {
         var2 = var1.getIdentifier(var0, "drawable", AppManagerKt.getAppPackageName());
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun getDrawale(resId: Int): Drawable? {
      var var1: Resources = INSTANCE.getResource();
      var var2: Drawable;
      if (var1 != null) {
         var2 = var1.getDrawable(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun getIntArray(arrayId: Int): IntArray? {
      var var1: Resources = INSTANCE.getResource();
      var var2: IntArray;
      if (var1 != null) {
         var2 = var1.getIntArray(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   private fun getResource(): Resources? {
      if (isChange) {
         var var2: Resources;
         if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
            var var6: Application = AppManagerKt.getApplication();
            var2 = null;
            if (var6 != null) {
               var2 = var6.getResources();
            }
         } else {
            var var3: Application = AppManagerKt.getApplication();
            var2 = null;
            if (var3 != null) {
               var var5: Context;
               if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
                  var5 = var3.getApplicationContext();
               } else {
                  var5 = LanguageUtilKt.attachLanguageContext(var3.getApplicationContext());
               }

               var2 = null;
               if (var5 != null) {
                  var2 = var5.getResources();
               }
            }
         }

         resources = var2;
         isChange = false;
      }

      return resources;
   }

   @JvmStatic
   public fun getScreenWidth(): Int? {
      var var0: Resources = INSTANCE.getResource();
      if (var0 != null) {
         var var1: DisplayMetrics = var0.getDisplayMetrics();
         if (var1 != null) {
            return var1.widthPixels;
         }
      }

      return null;
   }

   @JvmStatic
   public fun getString(strId: Int): String? {
      var var1: Resources = INSTANCE.getResource();
      var var2: java.lang.String;
      if (var1 != null) {
         var2 = var1.getString(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun getStringArray(arrayId: Int): Array<String>? {
      var var1: Resources = INSTANCE.getResource();
      var var2: Array<java.lang.String>;
      if (var1 != null) {
         var2 = var1.getStringArray(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   @JvmStatic
   public fun stringFormat(str: Int, value: Float): String? {
      var var3: java.lang.String = getString(var0);
      if (var3 != null) {
         var var2: StringCompanionObject = StringCompanionObject.a;
         var var4: java.lang.String = java.lang.String.format(var3, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.f(var4, "format(format, *args)");
         return var4;
      } else {
         return null;
      }
   }

   @JvmStatic
   public fun stringFormat(str: Int, value: Int): String? {
      var var2: java.lang.String = getString(var0);
      if (var2 != null) {
         var var3: StringCompanionObject = StringCompanionObject.a;
         var2 = java.lang.String.format(var2, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.f(var2, "format(format, *args)");
         return var2;
      } else {
         return null;
      }
   }

   @JvmStatic
   public fun stringFormat(str: Int, value1: Int?, value2: Int?): String? {
      var var3: java.lang.String = getString(var0);
      if (var3 != null) {
         var var4: StringCompanionObject = StringCompanionObject.a;
         var var5: java.lang.String = java.lang.String.format(var3, Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.f(var5, "format(format, *args)");
         return var5;
      } else {
         return null;
      }
   }

   @JvmStatic
   public fun stringFormat(str: Int, value: String?): String? {
      var var2: java.lang.String = getString(var0);
      if (var2 != null) {
         var var3: StringCompanionObject = StringCompanionObject.a;
         var1 = java.lang.String.format(var2, Arrays.copyOf(new Object[]{var1}, 1));
         Intrinsics.f(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }

   @JvmStatic
   public fun stringFormat(str: Int, value1: String?, value2: String?): String? {
      var var4: java.lang.String = getString(var0);
      if (var4 != null) {
         var var3: StringCompanionObject = StringCompanionObject.a;
         var1 = java.lang.String.format(var4, Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.f(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }

   @JvmStatic
   public fun stringFormat(str: Int, value1: String?, value2: String?, value3: String?, value4: String?): String? {
      var var5: java.lang.String = getString(var0);
      if (var5 != null) {
         var var6: StringCompanionObject = StringCompanionObject.a;
         var1 = java.lang.String.format(var5, Arrays.copyOf(new Object[]{var1, var2, var3, var4}, 4));
         Intrinsics.f(var1, "format(format, *args)");
         return var1;
      } else {
         return null;
      }
   }
}
