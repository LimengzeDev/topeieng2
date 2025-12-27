package com.tpln.module.home.input

import android.app.Application
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import kotlin.jvm.internal.Intrinsics

private final val SOUGOU_PKG: String = "com.sohu.inputmethod.sogouoem"
private final val SOUGOU_TAG: String = "sougou"

@JvmSynthetic
fun `access$getSOUGOU_TAG$p`(): java.lang.String {
   return SOUGOU_TAG;
}

public fun updateSougouoem() {
   var var10000: Exception;
   label46: {
      var var2: Application;
      try {
         var2 = AppManagerKt.getApplication();
      } catch (Exception var6) {
         var10000 = var6;
         break label46;
      }

      if (var2 == null) {
         return;
      }

      var var1: java.lang.String;
      try {
         var1 = SOUGOU_PKG;
         if (!AppInstallUtilsKt.havePackageNameAPK(SOUGOU_PKG)) {
            return;
         }

         var10 = var2.getPackageManager();
      } catch (Exception var5) {
         var10000 = var5;
         break label46;
      }

      if (var10 == null) {
         return;
      }

      try {
         var7 = var10.getPackageInfo(var1, 0);
      } catch (Exception var4) {
         var10000 = var4;
         break label46;
      }

      if (var7 == null) {
         return;
      }

      try {
         var var0: Int = var7.versionCode;
         var1 = var7.versionName;
         var var11: SougouoemVersionUpdateManager = SougouoemVersionUpdateManager.INSTANCE;
         Intrinsics.f(var7.versionName, "tpVersionName");
         var11.checkVersion(var0, var1);
         return;
      } catch (Exception var3) {
         var10000 = var3;
      }
   }

   var10000.printStackTrace();
}

