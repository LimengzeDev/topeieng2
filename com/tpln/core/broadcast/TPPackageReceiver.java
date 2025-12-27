package com.tpln.core.broadcast

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.tpln.core.utils.AppInstallUtilsKt

class TPPackageReceiver : BroadcastReceiver {
   @SuppressLint(["UnsafeProtectedBroadcastReceiver"])
   public open fun onReceive(context: Context?, intent: Intent?) {
      var var4: java.lang.String;
      if (var2 != null) {
         var4 = var2.getAction();
      } else {
         var4 = null;
      }

      if (var4 != null) {
         var var3: Int = var4.hashCode();
         if (var3 != -810471698) {
            if (var3 != 525384130) {
               if (var3 == 1544582882 && var4.equals("android.intent.action.PACKAGE_ADDED")) {
                  AppInstallUtilsKt.refreshInstalledApkName(var2.getDataString(), var1);
               }
            } else if (var4.equals("android.intent.action.PACKAGE_REMOVED")) {
               AppInstallUtilsKt.removeInstallMap(var2.getDataString());
            }
         } else {
            var4.equals("android.intent.action.PACKAGE_REPLACED");
         }
      }
   }
}
