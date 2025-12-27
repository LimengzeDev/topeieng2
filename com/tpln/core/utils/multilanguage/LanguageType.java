package com.tpln.core.utils.multilanguage

import android.app.Application
import android.content.res.Resources
import com.tpln.core.R
import com.tpln.core.utils.AppManagerKt

enum class LanguageType {
   @JvmStatic
   HK,
   @JvmStatic
   JAPAN,
   @JvmStatic
   SIMPLIFIED_CHINESE,
   @JvmStatic
   TH,
   @JvmStatic
   TRADITIONAL_CHINESE,
   @JvmStatic
   US;

   @JvmStatic
   private LanguageType[] $VALUES;

   public final val languageName: String?
   public final val simpleName: String
   public final val value: Int

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @JvmStatic
   fun {
      var var4: java.lang.String;
      label54: {
         var var0: Application = AppManagerKt.getApplication();
         if (var0 != null) {
            var var3: Resources = var0.getResources();
            if (var3 != null) {
               var4 = var3.getString(R.string.lauguage_type_zhcn);
               break label54;
            }
         }

         var4 = null;
      }

      label49: {
         SIMPLIFIED_CHINESE = new LanguageType(1, "zh_CN", var4);
         var var5: Application = AppManagerKt.getApplication();
         if (var5 != null) {
            var var6: Resources = var5.getResources();
            if (var6 != null) {
               var4 = var6.getString(R.string.lauguage_type_zhtw);
               break label49;
            }
         }

         var4 = null;
      }

      label44: {
         TRADITIONAL_CHINESE = new LanguageType(2, "zh_TW", var4);
         var var8: Application = AppManagerKt.getApplication();
         if (var8 != null) {
            var var9: Resources = var8.getResources();
            if (var9 != null) {
               var4 = var9.getString(R.string.lauguage_type_enus);
               break label44;
            }
         }

         var4 = null;
      }

      label39: {
         US = new LanguageType(3, "en_US", var4);
         var var11: Application = AppManagerKt.getApplication();
         if (var11 != null) {
            var var12: Resources = var11.getResources();
            if (var12 != null) {
               var4 = var12.getString(R.string.lauguage_type_thth);
               break label39;
            }
         }

         var4 = null;
      }

      label34: {
         TH = new LanguageType(4, "th_TH", var4);
         var var14: Application = AppManagerKt.getApplication();
         if (var14 != null) {
            var var15: Resources = var14.getResources();
            if (var15 != null) {
               var4 = var15.getString(R.string.lauguage_type_zhhk);
               break label34;
            }
         }

         var4 = null;
      }

      HK = new LanguageType(5, "zh_HK", var4);
      var var2: Application = AppManagerKt.getApplication();
      var4 = null;
      if (var2 != null) {
         var var18: Resources = var2.getResources();
         var4 = null;
         if (var18 != null) {
            var4 = var18.getString(R.string.lauguage_type_jajp);
         }
      }

      JAPAN = new LanguageType(6, "ja_JP", var4);
      $VALUES = $values();
   }

   init {
      this.value = var3;
      this.simpleName = var4;
      this.languageName = var5;
   }
}
