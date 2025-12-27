package com.tpln.module.language

import android.content.Context
import android.os.LocaleList
import android.os.Build.VERSION
import android.text.TextUtils
import com.qihoo360.replugin.RePlugin
import com.readapp.bean.LoginModel
import com.readapp.bean.LoginModel.ProductPowerVOSBean
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tope365.readapp.provider.UserLanguageProviderUtil
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.MyUtilsKt
import com.tpln.core.utils.multilanguage.LanguageType
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import java.util.ArrayList
import java.util.Locale
import kotlin.jvm.internal.Intrinsics

private fun defaultLanguageByCountryCode(): LanguageType? {
   var var0: LanguageType;
   if (AppManagerKt.isInternationChannel()) {
      if (TPSKV.INSTANCE.getCountryCode() === "TW") {
         var0 = LanguageType.TRADITIONAL_CHINESE;
      } else {
         var0 = LanguageType.US;
      }
   } else {
      var0 = LanguageType.SIMPLIFIED_CHINESE;
   }

   return var0;
}

public fun setDefaultLanguage(loginData: LoginModel) {
   Intrinsics.g(var0, "loginData");
   var var9: java.lang.String = var0.getCountryCode();
   var var6: Boolean = var0.isDirectShopAccount();
   var var10: java.lang.String = var0.getUserChoiceLanguage();
   var var7: java.util.List = var0.getProductPowerVOS();
   var var22: Int;
   if (var7 != null) {
      var var11: ArrayList = new ArrayList();

      for (Object var8 : var7) {
         var var1: Boolean;
         if ((var8 as ProductPowerVOSBean).getProductType() == 1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var11.add(var8);
         }
      }

      var var12: java.util.Iterator = var11.iterator();
      var22 = -1;

      while (var12.hasNext()) {
         var22 = (var12.next() as ProductPowerVOSBean).getProductPower();
      }
   } else {
      var22 = -1;
   }

   var var39: StringBuilder = null;
   if ((var6 || var22 > 1) && !TextUtils.isEmpty(var10)) {
      var var35: Array<LanguageType> = LanguageType.values();
      var var5: Int = var35.length;
      var22 = 0;

      while (true) {
         if (var22 >= var5) {
            var13 = null;
            break;
         }

         var13 = var35[var22];
         if (Intrinsics.b(var35[var22].getSimpleName(), var10)) {
            break;
         }

         var22++;
      }

      var var36: LanguageType = var13;
      if (var13 == null) {
         var36 = defaultLanguageByCountryCode();
      }

      var var14: StringBuilder = new StringBuilder();
      var14.append("AppLanguageUtils directShop language:");
      var14.append(var10);
      L.e(var14.toString());
      if (var10 != null && var36 != null) {
         var var21: TPSKV = TPSKV.INSTANCE;
         TPSKV.INSTANCE.clearLanguageType();
         TPSKVExtKt.setDirectShopAccount(var21, var6);
         TPS.INSTANCE.set("language_country", var10);
         var21.setToLanguageSetType(var36.getValue());
         TPSKVExtKt.setLanguageChange(var21, true);
         var21.setLanguage(var10);
         var21.setLanguageType(false);
         var var28: Boolean = false;
         if (var21.getStudentId().length() > 0) {
            var28 = true;
         }

         if (var28) {
            var39 = new StringBuilder();
            var39.append(var21.getStudentId());
            var39.append("languageType");
            var21.setUserSetLanguage(var39.toString(), var36.getValue());
         }

         UserLanguageProviderUtil.a.a();
         MyUtilsKt.saveHabitLanguageData();
         LanguageUtilKt.updateApplication();
         return;
      }
   }

   var var37: TPSKV = TPSKV.INSTANCE;
   TPSKVExtKt.setDirectShopAccount(TPSKV.INSTANCE, false);
   var6 = TPSKVExtKt.getIsHomeSwitchLanguage(var37);
   TPSKVExtKt.setIsHomeSwitchLanguage(var37, false);
   if (var6) {
      var var19: java.lang.String = TPSKVExtKt.getHomeSelectLanguageSimpleName(var37);
      var39 = new StringBuilder();
      var39.append("AppLanguageUtils isHomeSwitchLanguage language:");
      var39.append(var19);
      L.e(var39.toString());
      if (!TextUtils.isEmpty(var19)) {
         TPS.INSTANCE.set("language_country", var19);
      }

      var var30: Int = TPSKVExtKt.getHomeSelectLanguageValue(var37);
      if (var30 != -1) {
         var37.setToLanguageSetType(var30);
         var var27: Boolean = false;
         if (var37.getStudentId().length() > 0) {
            var27 = true;
         }

         if (var27) {
            var var20: StringBuilder = new StringBuilder();
            var20.append(var37.getStudentId());
            var20.append("languageType");
            var37.setUserSetLanguage(var20.toString(), var30);
         }
      }
   } else {
      var var15: StringBuilder = new StringBuilder();
      var15.append(var37.getStudentId());
      var15.append("languageType");
      var var31: Int = var37.getUserSetLanguage(var15.toString());
      if (var31 != 0) {
         var var38: Array<LanguageType> = LanguageType.values();
         var var32: Int = var38.length;
         var22 = 0;

         while (true) {
            var17 = var39;
            if (var22 >= var32) {
               break;
            }

            var17 = var38[var22];
            var var29: Boolean;
            if (var38[var22].getValue() == var31) {
               var29 = true;
            } else {
               var29 = false;
            }

            if (var29) {
               break;
            }

            var22++;
         }

         if (var17 != null) {
            TPS.INSTANCE.set("language_country", var17.getSimpleName());
         }

         var var18: StringBuilder = new StringBuilder();
         var18.append("AppLanguageUtils userLanguageValue language:");
         var18.append(var31);
         L.e(var18.toString());
         TPSKV.INSTANCE.setToLanguageSetType(var31);
         LanguageUtilKt.updateApplication();
      } else {
         label157: {
            label156: {
               label155: {
                  if (var9 != null) {
                     var22 = var9.hashCode();
                     if (var22 != 2155) {
                        if (var22 != 2307) {
                           if (var22 != 2374) {
                              if (var22 != 2466) {
                                 if (var22 != 2476) {
                                    if (var22 != 2644) {
                                       if (var22 != 2676) {
                                          if (var22 != 2691) {
                                             if (var22 == 2718 && var9.equals("US")) {
                                                break label156;
                                             }
                                          } else if (var9.equals("TW")) {
                                             var16 = LanguageType.TRADITIONAL_CHINESE;
                                             break label157;
                                          }
                                       } else if (var9.equals("TH")) {
                                          var16 = LanguageType.TH;
                                          break label157;
                                       }
                                    } else if (var9.equals("SG")) {
                                       break label156;
                                    }
                                 } else if (var9.equals("MY")) {
                                    break label156;
                                 }
                              } else if (var9.equals("MO")) {
                                 break label155;
                              }
                           } else if (var9.equals("JP")) {
                              var16 = LanguageType.JAPAN;
                              break label157;
                           }
                        } else if (var9.equals("HK")) {
                           break label155;
                        }
                     } else if (var9.equals("CN")) {
                        var16 = LanguageType.SIMPLIFIED_CHINESE;
                        break label157;
                     }
                  }

                  var16 = LanguageType.US;
                  break label157;
               }

               var16 = LanguageType.HK;
               break label157;
            }

            var16 = LanguageType.US;
         }

         TPS.INSTANCE.set("language_country", var16.getSimpleName());
         var37.setToLanguageSetType(var16.getValue());
         var39 = new StringBuilder();
         var39.append("AppLanguageUtils localeResult language:");
         var39.append(var16);
         L.e(var39.toString());
         var var25: Boolean = false;
         if (var37.getStudentId().length() > 0) {
            var25 = true;
         }

         if (var25) {
            var39 = new StringBuilder();
            var39.append(var37.getStudentId());
            var39.append("languageType");
            var37.setUserSetLanguage(var39.toString(), var16.getValue());
         }
      }
   }
}

public fun updatePluginLanguage(packageStr: String?) {
   var var10000: Exception;
   label81: {
      try {
         var12 = RePlugin.fetchContext(var0);
      } catch (Exception var11) {
         var10000 = var11;
         break label81;
      }

      if (var12 == null) {
         return;
      }

      var var1: Context;
      try {
         var1 = var12.getApplicationContext();
      } catch (Exception var10) {
         var10000 = var10;
         break label81;
      }

      if (var1 == null) {
         return;
      }

      try {
         var15 = var1.getResources();
      } catch (Exception var9) {
         var10000 = var9;
         break label81;
      }

      if (var15 == null) {
         return;
      }

      try {
         var16 = var15.getConfiguration();
      } catch (Exception var8) {
         var10000 = var8;
         break label81;
      }

      if (var16 == null) {
         return;
      }

      label59: {
         var var3: Locale;
         try {
            L.e("PluginLoadFragment,刷新插件语言资源");
            var3 = LanguageUtilKt.getCurrentUserSettingLanguage();
            if (VERSION.SDK_INT >= 24) {
               var16.setLocale(var3);
               var16.setLocales(new LocaleList(new Locale[]{var3}));
               var12.createConfigurationContext(var16);
               break label59;
            }
         } catch (Exception var7) {
            var10000 = var7;
            break label81;
         }

         try {
            var16.setLocale(var3);
         } catch (Exception var6) {
            var10000 = var6;
            break label81;
         }
      }

      try {
         var13 = var12.getResources();
      } catch (Exception var5) {
         var10000 = var5;
         break label81;
      }

      if (var13 == null) {
         return;
      }

      try {
         Intrinsics.f(var13, "resources");
         var13.updateConfiguration(var16, var13.getDisplayMetrics());
         return;
      } catch (Exception var4) {
         var10000 = var4;
      }
   }

   var10000.printStackTrace();
}

