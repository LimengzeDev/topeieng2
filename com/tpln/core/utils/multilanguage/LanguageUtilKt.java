package com.tpln.core.utils.multilanguage

import android.app.Application
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.os.LocaleList
import android.os.Build.VERSION
import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ViewUtilsKt
import com.tpln.core.utils.international.InternationalConfig
import java.util.Locale
import kotlin.jvm.internal.Intrinsics

public const val languageType: String = "languageType"

public fun attachLanguageContext(context: Context?): Context? {
   return updateResources(var0);
}

private fun defaultLanguageByCountryCode(): Locale {
   var var1: Locale;
   if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
      TPSKV.INSTANCE.setLanguage(LanguageType.SIMPLIFIED_CHINESE.getSimpleName());
      var1 = Locale.SIMPLIFIED_CHINESE;
      Intrinsics.f(Locale.SIMPLIFIED_CHINESE, "{\n        TPSKV.setLangu….SIMPLIFIED_CHINESE\n    }");
   } else {
      var var0: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "TW")) {
         var0.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
         var1 = Locale.TRADITIONAL_CHINESE;
      } else {
         var0.setLanguage(LanguageType.US.getSimpleName());
         var1 = Locale.US;
      }

      Intrinsics.f(var1, "{\n        if (TPSKV.getC…Locale.US\n        }\n    }");
   }

   return var1;
}

private fun getCurrentLanguageLocale(): Locale {
   var var2: TPSKV = TPSKV.INSTANCE;
   var var1: java.lang.String = TPSKV.INSTANCE.getLanguage();
   var var0: Boolean;
   if (Intrinsics.b(var1, "")) {
      var0 = true;
   } else {
      var0 = Intrinsics.b(var1, "0");
   }

   var var3: Locale;
   if (var0) {
      var3 = getSystemLocale();
   } else if (Intrinsics.b(var1, LanguageType.SIMPLIFIED_CHINESE.getSimpleName())) {
      var3 = Locale.SIMPLIFIED_CHINESE;
      Intrinsics.f(Locale.SIMPLIFIED_CHINESE, "SIMPLIFIED_CHINESE");
   } else if (Intrinsics.b(var1, LanguageType.TRADITIONAL_CHINESE.getSimpleName())) {
      if (!Intrinsics.b(var2.getCountryCode(), "MO") && !Intrinsics.b(var2.getCountryCode(), "HK")) {
         var3 = Locale.TRADITIONAL_CHINESE;
      } else {
         var3 = new Locale("zh", "TH");
      }

      Intrinsics.f(var3, "{\n            if (TPSKV.…E\n            }\n        }");
   } else if (Intrinsics.b(var1, LanguageType.US.getSimpleName())) {
      var3 = Locale.US;
      Intrinsics.f(Locale.US, "US");
   } else if (Intrinsics.b(var1, LanguageType.TH.getSimpleName())) {
      var3 = new Locale("th", "TH");
   } else if (Intrinsics.b(var1, LanguageType.HK.getSimpleName())) {
      var3 = new Locale("zh", "HK");
   } else if (Intrinsics.b(var1, LanguageType.JAPAN.getSimpleName())) {
      var3 = new Locale("ja", "JP");
   } else {
      var3 = Locale.US;
      Intrinsics.f(Locale.US, "US");
   }

   return var3;
}

public fun getCurrentLanguageType(): Int {
   var var5: java.lang.String = TPSKV.INSTANCE.getLanguage();
   var var4: Array<LanguageType> = LanguageType.values();
   var var2: Int = var4.length;
   var var0: Int = 0;

   var var3: LanguageType;
   while (true) {
      if (var0 >= var2) {
         var3 = null;
         break;
      }

      var3 = var4[var0];
      if (Intrinsics.b(var4[var0].getSimpleName(), var5)) {
         break;
      }

      var0++;
   }

   var0 = 0;
   if (var3 != null) {
      var0 = var3.getValue();
   }

   return var0;
}

public fun getCurrentUserSettingLanguage(): Locale {
   var var6: java.lang.String = getSystemLocale().toString();
   Intrinsics.f(var6, "systemLocale.toString()");
   var var7: Array<LanguageType> = LanguageType.values();
   var var1: Int = var7.length;
   var var0: Int = 0;

   var var4: LanguageType;
   var var5: Any;
   while (true) {
      var5 = null;
      if (var0 >= var1) {
         var4 = null;
         break;
      }

      var4 = var7[var0];
      if (TextUtils.equals(var7[var0].getSimpleName(), var6)) {
         break;
      }

      var0++;
   }

   var var19: TPSKV = TPSKV.INSTANCE;
   if ((var4 != null || !TextUtils.isEmpty(TPSKV.INSTANCE.getLanguage()))
      && AppManagerKt.isInternationChannel()
      && (AppManagerKt.getDeviceType() === PadType.I4 || AppManagerKt.getDeviceType() === PadType.I5NORMAL)) {
      if (var19.getLanguageType()) {
         var var11: StringBuilder = new StringBuilder();
         var11.append(var19.getStudentId());
         var11.append("languageType");
         var19.setUserSetLanguage(var11.toString(), var19.getToLanguageSetType());
      }

      var var12: StringBuilder = new StringBuilder();
      var12.append(var19.getStudentId());
      var12.append("languageType");
      var var3: Int = var19.getUserSetLanguage(var12.toString());
      var7 = LanguageType.values();
      var var2: Int = var7.length;
      var0 = 0;

      while (true) {
         var4 = (LanguageType)var5;
         if (var0 < var2) {
            var4 = var7[var0];
            var var10: Boolean;
            if (var7[var0].getValue() == var3) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (!var10) {
               var0++;
               continue;
            }
         }

         if (AppManagerKt.getDeviceAllType() != PadType.I4IEnglish && AppManagerKt.getDeviceAllType() != PadType.I4IChinese) {
            if (AppManagerKt.getDeviceAllType() === PadType.I4International || AppManagerKt.getDeviceAllType() === PadType.I5NORMAL) {
               var5 = var6;
               if (var4 != null) {
                  var5 = var4.getSimpleName();
                  if (var5 == null) {
                     var5 = var6;
                  }
               }

               if (TextUtils.equals((java.lang.CharSequence)var5, Locale.SIMPLIFIED_CHINESE.toString())) {
                  TPSKV.INSTANCE.setLanguage(LanguageType.SIMPLIFIED_CHINESE.getSimpleName());
                  var var17: Locale = Locale.SIMPLIFIED_CHINESE;
                  Intrinsics.f(Locale.SIMPLIFIED_CHINESE, "SIMPLIFIED_CHINESE");
                  return var17;
               }

               if (InternationalConfig.getStatus("isSelectTWLanguage") && TextUtils.equals((java.lang.CharSequence)var5, Locale.TRADITIONAL_CHINESE.toString())
                  )
                {
                  TPSKV.INSTANCE.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
                  var var16: Locale = Locale.TRADITIONAL_CHINESE;
                  Intrinsics.f(Locale.TRADITIONAL_CHINESE, "TRADITIONAL_CHINESE");
                  return var16;
               }

               if (InternationalConfig.getStatus("isSelectEngLanguage")) {
                  var var14: Locale = Locale.US;
                  if (TextUtils.equals((java.lang.CharSequence)var5, Locale.US.toString())) {
                     TPSKV.INSTANCE.setLanguage(LanguageType.US.getSimpleName());
                     Intrinsics.f(var14, "US");
                     return var14;
                  }
               }

               if (InternationalConfig.getStatus("isSelectTHLanguage") && TextUtils.equals((java.lang.CharSequence)var5, new Locale("th", "TH").toString())) {
                  TPSKV.INSTANCE.setLanguage(LanguageType.TH.getSimpleName());
                  return new Locale("th", "TH");
               }

               if (InternationalConfig.getStatus("isSelectHKLanguage") && TextUtils.equals((java.lang.CharSequence)var5, new Locale("zh", "HK").toString())) {
                  TPSKV.INSTANCE.setLanguage(LanguageType.HK.getSimpleName());
                  return new Locale("zh", "HK");
               }

               if (InternationalConfig.getStatus("isSelectJPLanguage") && TextUtils.equals((java.lang.CharSequence)var5, new Locale("ja", "JP").toString())) {
                  TPSKV.INSTANCE.setLanguage(LanguageType.JAPAN.getSimpleName());
                  var var15: Locale = Locale.JAPANESE;
                  Intrinsics.f(Locale.JAPANESE, "JAPANESE");
                  return var15;
               }

               defaultLanguageByCountryCode();
            }
            break;
         }

         if (var4 != null) {
            if (TextUtils.equals(var4.getSimpleName(), LanguageType.SIMPLIFIED_CHINESE.getSimpleName())) {
               TPSKV.INSTANCE.setLanguage(var4.getSimpleName());
               return getCurrentLanguageLocale();
            }

            if (TextUtils.equals(var4.getSimpleName(), LanguageType.TRADITIONAL_CHINESE.getSimpleName()) && InternationalConfig.getStatus("isSelectTWLanguage")
               || TextUtils.equals(var4.getSimpleName(), LanguageType.US.getSimpleName()) && InternationalConfig.getStatus("isSelectEngLanguage")
               || TextUtils.equals(var4.getSimpleName(), LanguageType.TH.getSimpleName()) && InternationalConfig.getStatus("isSelectTHLanguage")
               || TextUtils.equals(var4.getSimpleName(), LanguageType.HK.getSimpleName()) && InternationalConfig.getStatus("isSelectHKLanguage")
               || TextUtils.equals(var4.getSimpleName(), LanguageType.JAPAN.getSimpleName()) && InternationalConfig.getStatus("isSelectJPLanguage")) {
               TPSKV.INSTANCE.setLanguage(var4.getSimpleName());
               return getCurrentLanguageLocale();
            }
         }

         setLanguageByCountryCode();
         break;
      }
   }

   return defaultLanguageByCountryCode();
}

public fun getSystemLocale(): Locale {
   var var0: Locale;
   if (VERSION.SDK_INT >= 24) {
      var0 = LocaleList.getDefault().get(0);
      Intrinsics.f(var0, "{\n    LocaleList.getDefault().get(0)\n}");
   } else {
      var0 = Locale.getDefault();
      Intrinsics.f(var0, "{\n    Locale.getDefault()\n}");
   }

   return var0;
}

private fun setLanguageByCountryCode(): Locale {
   if (InternationalConfig.getStatus("isSelectTWLanguage")) {
      var var0: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "TW")) {
         var0.setLanguage(LanguageType.TRADITIONAL_CHINESE.getSimpleName());
         var var7: Locale = Locale.TRADITIONAL_CHINESE;
         Intrinsics.f(Locale.TRADITIONAL_CHINESE, "{\n        TPSKV.setLangu…TRADITIONAL_CHINESE\n    }");
         return var7;
      }
   }

   if (InternationalConfig.getStatus("isSelectTHLanguage")) {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "TH")) {
         var1.setLanguage(LanguageType.TH.getSimpleName());
         return new Locale("th", "TH");
      }
   }

   if (InternationalConfig.getStatus("isSelectEngLanguage")) {
      var var2: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "US")) {
         var2.setLanguage(LanguageType.US.getSimpleName());
         var var5: Locale = Locale.US;
         Intrinsics.f(Locale.US, "{\n        TPSKV.setLangu…)\n        Locale.US\n    }");
         return var5;
      }
   }

   if (InternationalConfig.getStatus("isSelectHKLanguage")) {
      var var3: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "HK")) {
         var3.setLanguage(LanguageType.HK.getSimpleName());
         return new Locale("zh", "HK");
      }
   }

   if (InternationalConfig.getStatus("isSelectJPLanguage")) {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (Intrinsics.b(TPSKV.INSTANCE.getCountryCode(), "JP")) {
         var4.setLanguage(LanguageType.JAPAN.getSimpleName());
         return new Locale("ja", "JP");
      }
   }

   return defaultLanguageByCountryCode();
}

public fun updateApplication() {
   var var0: Application = AppManagerKt.getApplication();
   var var3: Context;
   if (var0 != null) {
      var3 = var0.getApplicationContext();
   } else {
      var3 = null;
   }

   if (var3 != null) {
      var var1: Resources = var3.getResources();
      if (var1 != null) {
         var var5: Configuration = var1.getConfiguration();
         if (var5 != null) {
            var var2: Locale = getCurrentUserSettingLanguage();
            if (VERSION.SDK_INT >= 24) {
               var5.setLocale(var2);
               var5.setLocales(new LocaleList(new Locale[]{var2}));
               var3.createConfigurationContext(var5);
            } else {
               var5.setLocale(var2);
            }

            var var4: Resources = var3.getResources();
            if (var4 != null) {
               Intrinsics.f(var4, "resources");
               var4.updateConfiguration(var5, var4.getDisplayMetrics());
            }
         }
      }
   }

   ViewUtilsKt.updateLayoutInflater();
}

private fun updateResources(context: Context?): Context? {
   if (var0 != null) {
      var var2: Resources = var0.getResources();
      var var1: Locale = getCurrentUserSettingLanguage();
      var var4: Configuration = new Configuration(var2.getConfiguration());
      var4.setLocale(var1);
      var0 = var0.createConfigurationContext(var4);
   } else {
      var0 = null;
   }

   return var0;
}

