package com.tpln.core.utils

import android.annotation.SuppressLint
import android.app.ActivityManager
import android.app.Application
import android.content.ComponentName
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.net.Uri
import android.os.Build
import android.text.TextUtils
import android.wintech.AllDevicePolicyManager
import com.ienglish.mdm.IMdmProxy
import com.mid.yuandaolibrary.YuanDaoInterface
import com.tpln.core.R
import com.tpln.core.storage.TPSKV
import java.io.DataOutputStream
import java.util.Locale
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.internal.Intrinsics

class MdmUtils {
   @JvmStatic
   public MdmUtils.Companion Companion = new MdmUtils.Companion(null);
   @JvmStatic
   private Lazy<MdmUtils> INSTANCE$delegate = LazyKt.b(<unrepresentable>.INSTANCE);
   @SuppressLint(["WrongConstant"])
   @JvmStatic
   private AllDevicePolicyManager allDevicePolicyManager;
   @JvmStatic
   private boolean isTCLOpenSilentAndPhone;

   public final var isInitSuccess: Boolean
      internal set
   public final val thirdAppPkgList: List<String>?
      public final get() {
         var var4: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return null;
         } else if (var4.getPadType() == 1) {
            return IMdmProxy.b().getThirdAppPkgList();
         } else if (var4.getPadType() == 2) {
            return com.i3.mdm.IMdmProxy.b().getThirdAppPkgList();
         } else {
            var var2: java.util.List = null;
            if (var4.getPadType() == 4) {
               var2 = null;
               if (allDevicePolicyManager != null) {
                  var2 = allDevicePolicyManager.getThirdAppPkgList(AppManagerKt.getApplication());
               }
            }

            return var2;
         }
      }


   @JvmStatic
   fun {
      var var1: Any = null;
      var var0: Boolean;
      if ((double)Build.TIME >= 1.59980889E12) {
         var0 = true;
      } else {
         var0 = false;
      }

      isTCLOpenSilentAndPhone = var0;
      var var2: Application = AppManagerKt.getApplication();
      if (var2 != null) {
         var1 = var2.getSystemService("wintech");
      }

      allDevicePolicyManager = var1 as AllDevicePolicyManager;
   }


   private fun isSupportEyeProtection(): Boolean {
      var var1: Boolean;
      if (Build.TIME < 1611580464000L || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public fun addAppInstallWhiteList(packageName: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().addAppInstallWhiteList(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().addAppInstallWhiteList(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.addAppInstallWhiteList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun addAppUninstallBlackList(packageName: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().addAppUninstallBlackList(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().addAppUninstallBlackList(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.addAppUninstallBlackList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun clearAppData(packageName: String) {
      Intrinsics.g(var1, "packageName");

      var var10000: Exception;
      label53: {
         var var2: Application;
         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var6) {
            var10000 = var6;
            break label53;
         }

         var var8: Any;
         if (var2 != null) {
            try {
               var8 = var2.getSystemService("activity");
            } catch (Exception var5) {
               var10000 = var5;
               break label53;
            }
         } else {
            var8 = null;
         }

         label37: {
            try {
               if (var8 is ActivityManager) {
                  var8 = var8 as ActivityManager;
                  break label37;
               }
            } catch (Exception var4) {
               var10000 = var4;
               break label53;
            }

            var8 = null;
         }

         try {
            ActivityManager.class
               .getMethod("clearApplicationUserData", java.lang.String.class, Class.forName("android.content.pm.IPackageDataObserver"))
               .invoke(var8, var1, null);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun clearAppInstallWhiteList(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearAppInstallWhiteList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearAppInstallWhiteList(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearAppInstallWhiteList(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun clearAppUninstallBlackList(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearAppUninstallBlackList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearAppUninstallBlackList(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearAppUninstallBlackList(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun clearHomeLauncher(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearHomeLauncher(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearHomeLauncher(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearHomeLauncher(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun clearLockScreen(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearLockScreen(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearLockScreen(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearLockScreen(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun clearNetworkWhiteList(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().clearNetworkWhiteList(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearNetworkWhiteList(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun clearSandbox(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearSandbox(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearSandbox(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearSandbox(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun clearUidAppList(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().clearUidAppList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().clearUidAppList(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.clearUidAppList(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun delAppInstallWhiteList(packageName: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().delAppInstallWhiteList(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().delAppInstallWhiteList(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.delAppInstallWhiteList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun delAppUninstallBlackList(packageName: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().delAppUninstallBlackList(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().delAppUninstallBlackList(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.delAppUninstallBlackList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun delNotificationWhiteList(packageNames: List<String>): Boolean {
      Intrinsics.g(var1, "packageNames");
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return false;
      } else if (var5.getPadType() == 2) {
         return false;
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.delNotificationWhiteList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun forceStopApp(packageName: String?): Boolean {
      var var5: TPSKV;
      try {
         var5 = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }
      } catch (Exception var9) {
         return false;
      }

      try {
         if (var5.getPadType() == 1) {
            return IMdmProxy.b().forceStopApp(AppManagerKt.getApplication(), var1);
         }
      } catch (Exception var8) {
         return false;
      }

      try {
         if (var5.getPadType() == 2) {
            return com.i3.mdm.IMdmProxy.b().forceStopApp(AppManagerKt.getApplication(), var1);
         }
      } catch (Exception var10) {
         return false;
      }

      var var2: Boolean = false;

      try {
         if (var5.getPadType() != 4) {
            return var2;
         }

         var11 = allDevicePolicyManager;
      } catch (Exception var7) {
         return false;
      }

      if (var11 == null) {
         return false;
      } else {
         var var4: Boolean;
         try {
            var4 = var11.forceStopApp(AppManagerKt.getApplication(), var1);
         } catch (Exception var6) {
            return false;
         }

         var2 = false;
         if (var4) {
            var2 = true;
         }

         return var2;
      }
   }

   public fun getAppInstallWhiteList(): List<String>? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().getAppInstallWhiteList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getAppInstallWhiteList(AppManagerKt.getApplication());
      } else {
         var var2: java.util.List = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getAppInstallWhiteList(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getAppRulePackageList(): List<String>? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().getAppRulePackageList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getAppRulePackageList(AppManagerKt.getApplication());
      } else {
         var var2: java.util.List = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getAppRulePackageList(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getAppUnInstallBlackList(): List<String>? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().getAppUnInstallBlackList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getAppUnInstallBlackList(AppManagerKt.getApplication());
      } else {
         var var2: java.util.List = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getAppUnInstallBlackList(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getColorBlindnessState(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else {
         var var2: Boolean;
         if (var4.getPadType() == 1) {
            var2 = false;
            if (this.isSupportEyeProtection()) {
               return IMdmProxy.b().getColorBlindnessState(AppManagerKt.getApplication());
            }
         } else {
            if (var4.getPadType() == 2) {
               return false;
            }

            var2 = false;
            if (var4.getPadType() == 4) {
               var2 = false;
               if (allDevicePolicyManager != null) {
                  var2 = false;
                  if (allDevicePolicyManager.getColorBlindnessState(AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public fun getCountryCode(): String? {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (var1.getPadType() == 1) {
         return "";
      } else if (var1.getPadType() == 2) {
         return "";
      } else if (var1.getPadType() == 4) {
         var var3: java.lang.String;
         if (allDevicePolicyManager != null) {
            var3 = allDevicePolicyManager.getCountryCode(AppManagerKt.getApplication());
         } else {
            var3 = null;
         }

         return var3;
      } else {
         return "";
      }
   }

   public fun getCurrentTime(): String? {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (var1.getPadType() == 1) {
         return "";
      } else if (var1.getPadType() == 2) {
         return "";
      } else if (var1.getPadType() == 4) {
         var var3: java.lang.String;
         if (allDevicePolicyManager != null) {
            var3 = allDevicePolicyManager.getCurrentTime(AppManagerKt.getApplication());
         } else {
            var3 = null;
         }

         return var3;
      } else {
         return "";
      }
   }

   public fun getCurrentTimezone(): String? {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (var1.getPadType() == 1) {
         return "";
      } else if (var1.getPadType() == 2) {
         return "";
      } else if (var1.getPadType() == 4) {
         var var3: java.lang.String;
         if (allDevicePolicyManager != null) {
            var3 = allDevicePolicyManager.getCurrentTimezone(AppManagerKt.getApplication());
         } else {
            var3 = null;
         }

         return var3;
      } else {
         return "";
      }
   }

   public fun getDefaultEnabledPermissions(): List<String>? {
      var var1: java.util.List = null;

      var var10000: Exception;
      label32: {
         var var2: AllDevicePolicyManager;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return null;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            break label32;
         }

         if (var2 != null) {
            try {
               var1 = var2.getDefaultEnabledPermissions(AppManagerKt.getApplication());
            } catch (Exception var3) {
               var10000 = var3;
               break label32;
            }
         }

         return var1;
      }

      var10000.printStackTrace();
      return null;
   }

   public fun getDenyAppPackageNameList(): List<String>? {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().getDenyAppPackageNameList(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getDenyAppPackageNameList(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return null;
      }
   }

   public fun getForbidenAppList(): List<String>? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().getForbidenAppList(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getForbidenAppList(AppManagerKt.getApplication());
      } else {
         var var2: java.util.List = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getForbidenAppList(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getMACaddress(): String? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().getMACaddress(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getMACaddress(AppManagerKt.getApplication());
      } else {
         var var2: java.lang.String = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getMACaddress(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getNightModeState(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else {
         var var2: Boolean;
         if (var4.getPadType() == 1) {
            var2 = false;
            if (this.isSupportEyeProtection()) {
               return IMdmProxy.b().getNightModeState(AppManagerKt.getApplication());
            }
         } else {
            if (var4.getPadType() == 2) {
               return false;
            }

            var2 = false;
            if (var4.getPadType() == 4) {
               var2 = false;
               if (allDevicePolicyManager != null) {
                  var2 = false;
                  if (allDevicePolicyManager.getNightModeState(AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public fun getNotificationWhiteList(): List<String>? {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var4.getPadType() == 1) {
         return null;
      } else if (var4.getPadType() == 2) {
         return null;
      } else {
         var var2: java.util.List = null;
         if (var4.getPadType() == 4) {
            var2 = null;
            if (allDevicePolicyManager != null) {
               var2 = allDevicePolicyManager.getNotificationWhiteList(AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public fun getSilentInstallReturnCode(pkg: String?): String? {
      if (this.isInitSuccess) {
         var var2: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return "-1&-1";
         }

         if (var2.getPadType() == 1) {
            return IMdmProxy.b().getSilentInstallReturnCode(var1);
         }

         if (var2.getPadType() == 4) {
         }
      }

      return "-1&-1";
   }

   public fun getSilentInstallUri(pkg: String?): Uri? {
      if (this.isInitSuccess) {
         var var2: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return null;
         }

         if (var2.getPadType() == 1) {
            return IMdmProxy.b().getSilentInstallUri(var1);
         }

         if (var2.getPadType() == 4) {
         }
      }

      return null;
   }

   public fun getWebWhiteList(var2: Int): List<String>? {
      var var2: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (var2.getPadType() == 1) {
         return IMdmProxy.b().getWebWhiteList(AppManagerKt.getApplication(), var1);
      } else if (var2.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().getWebWhiteList(AppManagerKt.getApplication());
      } else {
         if (var2.getPadType() == 4) {
         }

         return null;
      }
   }

   public fun i3PadCloseWhiteList() {
      var var10000: Exception;
      label42: {
         try {
            var var1: java.lang.String = Build.FINGERPRINT;
            if (TextUtils.isEmpty(Build.FINGERPRINT)) {
               return;
            }

            Intrinsics.f(var1, "name");
            var var2: Locale = Locale.ROOT;
            Intrinsics.f(Locale.ROOT, "ROOT");
            var var8: java.lang.String = var1.toUpperCase(var2);
            Intrinsics.f(var8, "this as java.lang.String).toUpperCase(locale)");
            if (!StringsKt.P(var8, "IENG", false, 2, null) && (!StringsKt.P(var1, "alps", false, 2, null) || !StringsKt.P(var1, "7.0", false, 2, null))) {
               return;
            }
         } catch (Exception var5) {
            var10000 = var5;
            break label42;
         }

         var var9: Process;
         try {
            var9 = Runtime.getRuntime().exec("su");
         } catch (Exception var4) {
            var10000 = var4;
            break label42;
         }

         if (var9 == null) {
            return;
         }

         try {
            var var7: DataOutputStream = new DataOutputStream(var9.getOutputStream());
            var7.writeBytes("iptables -F\n");
            var7.writeBytes("exit\n");
            var7.flush();
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun isDebugMode() {
      this.setADBEnable();
      this.setSDOTGEnable();
      this.setRecentEnable();
      this.setRecentVisible();
      this.setHomeEnable();
   }

   public fun isOnline() {
      if (AppManagerKt.getDeviceType() != PadType.I5) {
         this.setInstallNonMarketApp(true);
         if (!AppManagerKt.getDebugConfig()) {
            var var2: TPSKV = TPSKV.INSTANCE;
            var var1: Boolean = TextUtils.isEmpty(TPSKV.INSTANCE.getLoginName());
            var var3: java.lang.String = null;
            if (var1
               || !StringsKt.v(ResourceUtils.getString(R.string.user_name), var2.getLoginName(), false, 2, null)
               || !StringsKt.v(ResourceUtils.getString(R.string.user_pwd), var2.getPassword(), false, 2, null)) {
               this.setUsbDisable();
               this.setADBDisable();
               if (AppManagerKt.isSupportDeskTop()) {
                  this.setHomeEnable();
               } else {
                  var var5: Application = AppManagerKt.getApplication();
                  var var6: java.lang.String;
                  if (var5 != null) {
                     var6 = var5.getPackageName();
                  } else {
                     var6 = null;
                  }

                  var var4: Application = AppManagerKt.getApplication();
                  if (var4 != null) {
                     var3 = var4.getString(R.string.sethome_path_for_launcher);
                  }

                  this.setHomeLauncher(var6, var3);
                  this.setHomeDisable();
               }

               this.setNotificationDisable();
               this.setRecentDisable();
               this.setRecentGone();
               this.setSDOTGDisable();
               return;
            }
         }

         this.isDebugMode();
      }
   }

   public fun openDialPage() {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() != 3) {
         if (var1.getPadType() == 1) {
            var var3: Intent = new Intent("android.intent.action.DIAL");
            var3.setFlags(268435456);
            var var2: Application = AppManagerKt.getApplication();
            if (var2 != null) {
               var2.startActivity(var3);
            }
         } else {
            if (var1.getPadType() == 2) {
               return;
            }

            if (var1.getPadType() == 4 && allDevicePolicyManager != null) {
               allDevicePolicyManager.openContactsDialPage(AppManagerKt.getApplication());
            }
         }
      }
   }

   public fun openNightModel(isOpen: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else {
         var var3: Boolean;
         if (var5.getPadType() == 1) {
            var3 = false;
            if (this.isSupportEyeProtection()) {
               return IMdmProxy.b().setNightMode(AppManagerKt.getApplication(), var1);
            }
         } else {
            if (var5.getPadType() == 2) {
               return false;
            }

            var3 = false;
            if (var5.getPadType() == 4) {
               var3 = false;
               if (allDevicePolicyManager != null) {
                  var3 = false;
                  if (allDevicePolicyManager.setNightMode(AppManagerKt.getApplication(), var1)) {
                     var3 = true;
                  }
               }
            }
         }

         return var3;
      }
   }

   public fun openOrCloseIpv6(openIpv6: Boolean) {
      var var3: Intent = new Intent();
      var var2: java.lang.String;
      if (var1) {
         var2 = "custom.action.intent.ipv6.off";
      } else {
         var2 = "custom.action.intent.ipv6.on";
      }

      var3.setAction(var2);
      var var4: Application = AppManagerKt.getApplication();
      if (var4 != null) {
         var4.sendBroadcast(var3);
      }
   }

   public fun operOta(): Boolean {
      var var10000: Exception;
      label91: {
         var var1: Int;
         var var2: TPSKV;
         try {
            var2 = TPSKV.INSTANCE;
            var1 = TPSKV.INSTANCE.getPadType();
         } catch (Exception var13) {
            var10000 = var13;
            break label91;
         }

         label88:
         if (var1 == 3) {
            var var3: Intent;
            try {
               var3 = new Intent("com.tcl.ota.action.VIEW_FIRMWARE");
               var15 = AppManagerKt.getApplication();
            } catch (Exception var5) {
               var10000 = var5;
               break label88;
            }

            if (var15 == null) {
               return true;
            }

            try {
               var15.startActivity(var3);
               return true;
            } catch (Exception var4) {
               var10000 = var4;
            }
         } else {
            label95: {
               var var24: Intent;
               label96: {
                  try {
                     if (var2.getPadType() == 1) {
                        var24 = new Intent("com.tcl.ota.action.VIEW_FIRMWARE");
                        var18 = AppManagerKt.getApplication();
                        break label96;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label95;
                  }

                  try {
                     var1 = var2.getPadType();
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label95;
                  }

                  if (var1 == 2) {
                     try {
                        var16 = new Intent("android.intent.action.MAIN");
                        var16.setComponent(new ComponentName("com.adups.fota", "com.adups.fota.GoogleOtaClient"));
                        var21 = AppManagerKt.getApplication();
                     } catch (Exception var8) {
                        var10000 = var8;
                        break label95;
                     }

                     if (var21 == null) {
                        return true;
                     }

                     try {
                        var21.startActivity(var16);
                        return true;
                     } catch (Exception var7) {
                        var10000 = var7;
                        break label95;
                     }
                  } else {
                     try {
                        if (var2.getPadType() != 4) {
                           return true;
                        }

                        var17 = new Intent("android.intent.action.MAIN");
                        var17.setFlags(268435456);
                        var17.setComponent(new ComponentName("com.tpln.baidu.ota", "com.baidu.ota.activity.LaunchActivity"));
                        var23 = AppManagerKt.getApplication();
                     } catch (Exception var10) {
                        var10000 = var10;
                        break label95;
                     }

                     if (var23 == null) {
                        return true;
                     }

                     try {
                        var23.startActivity(var17);
                        return true;
                     } catch (Exception var9) {
                        var10000 = var9;
                        break label95;
                     }
                  }
               }

               if (var18 == null) {
                  return true;
               }

               try {
                  var18.startActivity(var24);
                  return true;
               } catch (Exception var6) {
                  var10000 = var6;
               }
            }
         }
      }

      var10000.printStackTrace();
      return false;
   }

   public fun reboot() {
      var var10000: Exception;
      label25: {
         var var1: AllDevicePolicyManager;
         try {
            var1 = allDevicePolicyManager;
         } catch (Exception var3) {
            var10000 = var3;
            break label25;
         }

         if (var1 == null) {
            return;
         }

         try {
            var1.reboot();
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }

   public fun setADBDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setADBDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setADBDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setADBDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setADBEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setADBEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setADBEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setADBEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setApnDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setApnDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setApnDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setApnDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setApnEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setApnEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setApnEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setApnEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setAppAccessNetwork(packageName: String?, allow: Boolean): Boolean {
      var var3: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var3.getPadType() == 1) {
         return IMdmProxy.b().setAppAccessNetwork(AppManagerKt.getApplication(), var1, var2);
      } else if (var3.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setAppAccessNetwork(AppManagerKt.getApplication(), var1, var2);
      } else {
         if (var3.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setAppCanDisplayAbove(enable: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         var1 = false;
      } else if (AppManagerKt.getDeviceType() === PadType.I4) {
         var var6: IMdmProxy = IMdmProxy.b();
         var var7: Application = AppManagerKt.getApplication();
         var var10: Application = AppManagerKt.getApplication();
         var var9: Int = 0;
         if (var10 != null) {
            var var11: ApplicationInfo = var10.getApplicationInfo();
            var9 = 0;
            if (var11 != null) {
               var9 = var11.uid;
            }
         }

         var var12: Application = AppManagerKt.getApplication();
         var var13: java.lang.String;
         if (var12 != null) {
            var13 = var12.getPackageName();
         } else {
            var13 = null;
         }

         var1 = var6.setAppCanDisplayAbove(var7, var1, var9, var13);
      } else {
         var5.getPadType();
         var1 = false;
      }

      return var1;
   }

   public fun setAppDisable(packageNames: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setAppDisable(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setAppDisable(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setAppDisable(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setAppEnable(packageNames: List<String?>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setAppEnable(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setAppEnable(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setAppEnable(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setBackDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBackDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBackDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBackDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setBackEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBackEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBackEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBackEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setBackGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBackGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBackGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBackGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setBackVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBackVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBackVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBackVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setBluetoothDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBluetoothDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBluetoothDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBluetoothDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setBluetoothEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setBluetoothEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setBluetoothEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setBluetoothEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setCameraDisable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setCameraDisable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setCameraDisable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setCameraEnable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setCameraEnable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setCameraEnable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setColorBlindnessDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else {
         var var6: Int = var4.getPadType();
         var var2: Boolean = true;
         if (var6 == 1) {
            return IMdmProxy.b().setColorBlindnessDisable(AppManagerKt.getApplication());
         } else if (var4.getPadType() == 2) {
            try {
               new YuanDaoInterface(AppManagerKt.getApplication()).a("-1");
            } catch (Exception var5) {
               var2 = com.i3.mdm.IMdmProxy.b().setColorBlindnessDisable(AppManagerKt.getApplication());
            }

            return var2;
         } else {
            var2 = false;
            if (var4.getPadType() == 4) {
               var2 = false;
               if (allDevicePolicyManager != null) {
                  var2 = false;
                  if (allDevicePolicyManager.setColorBlindnessDisable(AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }

            return var2;
         }
      }
   }

   public fun setColorBlindnessEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else {
         var var6: Int = var4.getPadType();
         var var2: Boolean = true;
         if (var6 == 1) {
            return IMdmProxy.b().setColorBlindnessEnable(AppManagerKt.getApplication());
         } else if (var4.getPadType() == 2) {
            try {
               new YuanDaoInterface(AppManagerKt.getApplication()).a("0");
            } catch (Exception var5) {
               var2 = com.i3.mdm.IMdmProxy.b().setColorBlindnessEnable(AppManagerKt.getApplication());
            }

            return var2;
         } else {
            var2 = false;
            if (var4.getPadType() == 4) {
               var2 = false;
               if (allDevicePolicyManager != null) {
                  var2 = false;
                  if (allDevicePolicyManager.setColorBlindnessEnable(AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }

            return var2;
         }
      }
   }

   public fun setDefaultBrowser(packageName: String?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setDefaultBrowser(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDefaultBrowser(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setDefaultBrowser(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setDefaultEnabledPermissions(packageNames: List<String>) {
      Intrinsics.g(var1, "packageNames");

      var var10000: Exception;
      label31: {
         var var2: AllDevicePolicyManager;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            break label31;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.setDefaultEnabledPermissions(AppManagerKt.getApplication(), var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun setDeviceAdministrators(packageName: String?, className: String?): Boolean {
      var var6: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var6.getPadType() == 1) {
         return IMdmProxy.b().setDeviceAdministrators(AppManagerKt.getApplication(), var1, var2);
      } else if (var6.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDeviceAdministrators(AppManagerKt.getApplication(), var1, var2);
      } else {
         var var4: Boolean = false;
         if (var6.getPadType() == 4) {
            var4 = false;
            if (allDevicePolicyManager != null) {
               var4 = false;
               if (allDevicePolicyManager.setDeviceAdministrators(AppManagerKt.getApplication(), var1, var2)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public fun setDeviceDate(time: Long): Boolean {
      var var6: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var6.getPadType() == 1) {
         return IMdmProxy.b().setDeviceDate(AppManagerKt.getApplication(), var1);
      } else if (var6.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDeviceDate(AppManagerKt.getApplication(), var1);
      } else {
         var var4: Boolean = false;
         if (var6.getPadType() == 4) {
            var4 = false;
            if (allDevicePolicyManager != null) {
               var4 = false;
               if (allDevicePolicyManager.setDeviceDate(AppManagerKt.getApplication(), var1)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public fun setDeviceReboot(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setDeviceReboot(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDeviceReboot(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setDeviceReboot(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setDeviceShutDown(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setDeviceShutDown(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDeviceShutDown(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setDeviceShutDown(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setDeviceSleeporWakeup(on: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setDeviceSleeporWakeup(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDeviceSleeporWakeup(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setDeviceSleeporWakeup(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setDeviceTimezone(timeZoneId: String?): Boolean {
      var var19: Exception;
      label86: {
         var var4: Boolean;
         label87: {
            label78: {
               var var5: TPSKV;
               try {
                  var5 = TPSKV.INSTANCE;
                  if (TPSKV.INSTANCE.getPadType() == 3) {
                     return false;
                  }
               } catch (Exception var14) {
                  var19 = var14;
                  break label86;
               } catch (NoSuchMethodError var15) {
                  var10000 = var15;
                  break label78;
               }

               try {
                  if (var5.getPadType() == 1) {
                     return IMdmProxy.b().setDeviceTimezone(AppManagerKt.getApplication(), var1);
                  }
               } catch (Exception var12) {
                  var19 = var12;
                  break label86;
               } catch (NoSuchMethodError var13) {
                  var10000 = var13;
                  break label78;
               }

               try {
                  if (var5.getPadType() == 2) {
                     return IMdmProxy.b().setDeviceTimezone(AppManagerKt.getApplication(), var1);
                  }
               } catch (Exception var10) {
                  var19 = var10;
                  break label86;
               } catch (NoSuchMethodError var11) {
                  var10000 = var11;
                  break label78;
               }

               try {
                  if (var5.getPadType() != 4) {
                     return false;
                  }

                  var18 = allDevicePolicyManager;
               } catch (Exception var8) {
                  var19 = var8;
                  break label86;
               } catch (NoSuchMethodError var9) {
                  var10000 = var9;
                  break label78;
               }

               if (var18 == null) {
                  return false;
               }

               try {
                  var4 = var18.setDeviceTimezone(AppManagerKt.getApplication(), var1);
                  break label87;
               } catch (Exception var6) {
                  var19 = var6;
                  break label86;
               } catch (NoSuchMethodError var7) {
                  var10000 = var7;
               }
            }

            var10000.printStackTrace();
            return false;
         }

         var var2: Boolean = false;
         if (var4) {
            var2 = true;
         }

         return var2;
      }

      var19.printStackTrace();
      return false;
   }

   public fun setDistanceInduction(isOpen: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setDistanceInduction(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDistanceInduction(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setDistanceInduction(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setDistanceInductionDistance(distanceNumber: Int): Boolean {
      var var2: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var2.getPadType() == 1) {
         return IMdmProxy.b().setDistanceInductionDistance(AppManagerKt.getApplication(), var1);
      } else if (var2.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setDistanceInductionDistance(AppManagerKt.getApplication(), var1);
      } else {
         if (var2.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setEnableGlobalNetwork(allow: Boolean): Boolean {
      var var2: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var2.getPadType() == 1) {
         return IMdmProxy.b().setEnableGlobalNetwork(AppManagerKt.getApplication(), var1);
      } else if (var2.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setEnableGlobalNetwork(AppManagerKt.getApplication(), var1);
      } else {
         if (var2.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setGpsDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setGpsDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setGpsDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setGpsDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setGpsEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setGpsEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setGpsEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setGpsEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setHomeDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setHomeDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() != 2) {
            var2 = false;
            if (var4.getPadType() == 4) {
               var2 = false;
               if (allDevicePolicyManager != null) {
                  var2 = false;
                  if (allDevicePolicyManager.setHomeDisable(AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public fun setHomeEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setHomeEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setHomeEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setHomeEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setHomeGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setHomeGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setHomeGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setHomeGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setHomeLauncher(packageName: String?, classPath: String?): Boolean {
      var var6: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var6.getPadType() == 1) {
         return IMdmProxy.b().setHomeLauncher(AppManagerKt.getApplication(), var1, var2);
      } else if (var6.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setHomeLauncher(AppManagerKt.getApplication(), var1, var2);
      } else {
         var var4: Boolean = false;
         if (var6.getPadType() == 4) {
            var4 = false;
            if (allDevicePolicyManager != null) {
               var4 = false;
               if (allDevicePolicyManager.setHomeLauncher(AppManagerKt.getApplication(), var1)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public fun setHomeVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setHomeVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setHomeVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setHomeVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setInstallNonMarketApp(allow: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setInstallNonMarketApp(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setInstallNonMarketApp(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setInstallNonMarketApp(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setMTPDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setMTPDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setMTPDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setMTPDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setMTPEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setMTPEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setMTPEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setMTPEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setNetworkWhiteList(whiteList: List<String?>?, type: Int): Boolean {
      var var3: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var3.getPadType() == 1) {
         return IMdmProxy.b().setNetworkWhiteList(AppManagerKt.getApplication(), var1, var2);
      } else if (var3.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setNetworkWhiteList(AppManagerKt.getApplication(), var1, var2);
      } else {
         if (var3.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setNfcDisable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setNfcDisable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setNfcDisable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setNfcEnable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setNfcEnable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setNfcEnable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setNotificationDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setNotificationDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setNotificationDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setNotificationDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setNotificationEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setNotificationEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setNotificationEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setNotificationEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setNotificationWhiteList(packageNames: List<String>?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return false;
      } else if (var5.getPadType() == 2) {
         return false;
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setNotificationWhiteList(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setPowerKeyDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setPowerKeyDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setPowerKeyDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setPowerKeyDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setPowerKeyEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setPowerKeyEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setPowerKeyEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setPowerKeyEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setRecentDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setRecentDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecentDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setRecentDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setRecentEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setRecentEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecentEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setRecentEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setRecentGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setRecentGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecentGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setRecentGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setRecentVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setRecentVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecentVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setRecentVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setRecordDisable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setRecordDisable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecordDisable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setRecordEnable(): Boolean {
      var var1: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var1.getPadType() == 1) {
         return IMdmProxy.b().setRecordEnable(AppManagerKt.getApplication());
      } else if (var1.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRecordEnable(AppManagerKt.getApplication());
      } else {
         if (var1.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setRotatingScreen(isOpen: Boolean): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setRotatingScreen(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setRotatingScreen(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setRotatingScreen(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setSDOTGDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setSDOTGDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setSDOTGDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setSDOTGDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setSDOTGEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setSDOTGEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setSDOTGEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setSDOTGEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setScreenShotGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setScreenShotGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setScreenShotGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setScreenShotDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setScreenShotVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setScreenShotVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setScreenShotVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setScreenShotEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setSettingOptionGone(type: Int): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setSettingOptionGone(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setSettingOptionGone(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setSettingOptionGone(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setSettingOptionVisible(type: Int): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setSettingOptionVisible(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setSettingOptionVisible(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.setSettingOptionVisible(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun setStatusBarDropDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setStatusBarDropDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setStatusBarDropDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setStatusBarDropDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setStatusBarDropEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setStatusBarDropEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setStatusBarDropEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setStatusBarDropEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setStatusBarGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setStatusBarGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setStatusBarGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setStatusBarGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setStatusBarVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setStatusBarVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setStatusBarVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setStatusBarVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setStatusItem(tilesDefault: String?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().setStatusItem(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() != 2) {
            var3 = false;
            if (var5.getPadType() == 4) {
               var3 = false;
               if (allDevicePolicyManager != null) {
                  var3 = false;
                  if (allDevicePolicyManager.setStatusItem(AppManagerKt.getApplication(), var1)) {
                     var3 = true;
                  }
               }
            }
         }

         return var3;
      }
   }

   public fun setUidToAppList(pkgList: List<String?>?): Boolean {
      var var2: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var2.getPadType() == 1) {
         return IMdmProxy.b().setUidToAppList(AppManagerKt.getApplication(), var1);
      } else if (var2.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setUidToAppList(AppManagerKt.getApplication(), var1);
      } else {
         if (var2.getPadType() == 4) {
         }

         return false;
      }
   }

   public fun setUsageAccessDetails(packageName: String?, allow: Boolean): Boolean {
      var var6: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var6.getPadType() == 1) {
         return IMdmProxy.b().setUsageAccessDetails(AppManagerKt.getApplication(), var1, var2);
      } else if (var6.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setUsageAccessDetails(AppManagerKt.getApplication(), var1, var2);
      } else {
         var var4: Boolean = false;
         if (var6.getPadType() == 4) {
            var4 = false;
            if (allDevicePolicyManager != null) {
               var4 = false;
               if (allDevicePolicyManager.setUsageAccessDetails(AppManagerKt.getApplication(), var1, var2)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public fun setUsbDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setUsbDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setUsbDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setUsbDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setUsbEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setUsbEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setUsbEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setUsbEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setUserCanMakeCalls(canMakeCalls: Boolean) {
      var var10000: Exception;
      label28: {
         var var2: AllDevicePolicyManager;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            break label28;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.setUserCanMakeCalls(var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun setUserCanReceiveCalls(canReceiveCalls: Boolean) {
      var var10000: Exception;
      label28: {
         var var2: AllDevicePolicyManager;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            break label28;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.setUserCanReceiveCalls(var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   public fun setVideo(path: String?): Boolean {
      var var2: Int;
      try {
         var var3: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (var3.getPadType() == 1) {
            return IMdmProxy.b().setVideo(AppManagerKt.getApplication(), var1);
         }

         if (var3.getPadType() == 2) {
            return IMdmProxy.b().setVideo(AppManagerKt.getApplication(), var1);
         }

         var2 = var3.getPadType();
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      } catch (NoSuchMethodError var5) {
         var5.printStackTrace();
         return false;
      }

      return var2 != 4 && false;
   }

   public fun setVolAddDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolAddDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolAddDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolAddDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolAddEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolAddEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolAddEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolAddEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolAddGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolAddGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolAddGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolAddGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolAddVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolAddVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolAddVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolAddVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolSubDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolSubDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolSubDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolSubDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolSubEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolSubEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolSubEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolSubEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolSubGone(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolSubGone(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolSubGone(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolSubGone(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setVolSubVisible(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setVolSubVisible(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setVolSubVisible(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setVolSubVisible(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setWifiAdvanceDisable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setWifiAdvanceDisable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setWifiAdvanceDisable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setWifiAdvanceDisable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun setWifiAdvanceEnable(): Boolean {
      var var4: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var4.getPadType() == 1) {
         return IMdmProxy.b().setWifiAdvanceEnable(AppManagerKt.getApplication());
      } else if (var4.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().setWifiAdvanceEnable(AppManagerKt.getApplication());
      } else {
         var var2: Boolean = false;
         if (var4.getPadType() == 4) {
            var2 = false;
            if (allDevicePolicyManager != null) {
               var2 = false;
               if (allDevicePolicyManager.setWifiAdvanceEnable(AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public fun shutdown() {
      var var10000: Exception;
      label25: {
         var var1: AllDevicePolicyManager;
         try {
            var1 = allDevicePolicyManager;
         } catch (Exception var3) {
            var10000 = var3;
            break label25;
         }

         if (var1 == null) {
            return;
         }

         try {
            var1.shutdown();
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }

   public fun silentInstall(path: String?, autoLaunch: Boolean): Boolean {
      var var3: Boolean = false;
      if (this.isInitSuccess) {
         var var6: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (var6.getPadType() == 1) {
            return IMdmProxy.b().silentInstall(AppManagerKt.getApplication(), var1, var2);
         }

         if (var6.getPadType() == 2) {
            return com.i3.mdm.IMdmProxy.b().silentInstall(AppManagerKt.getApplication(), var1, var2);
         }

         var3 = false;
         if (var6.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.silentInstall(AppManagerKt.getApplication(), var1, var2)) {
                  var3 = true;
               }
            }
         }
      }

      return var3;
   }

   public fun silentInstallForResult(path: String?, pkg: String?, autoLaunch: Boolean): Boolean {
      var var4: Boolean = false;
      if (this.isInitSuccess) {
         var var7: TPSKV = TPSKV.INSTANCE;
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (var7.getPadType() == 1) {
            return IMdmProxy.b().silentInstall(AppManagerKt.getApplication(), var1, var2, var3);
         }

         if (var7.getPadType() == 2) {
            return com.i3.mdm.IMdmProxy.b().silentInstall(AppManagerKt.getApplication(), var1, var3);
         }

         var4 = false;
         if (var7.getPadType() == 4) {
            var4 = false;
            if (allDevicePolicyManager != null) {
               var4 = false;
               if (allDevicePolicyManager.silentInstall(AppManagerKt.getApplication(), var1, var3)) {
                  var4 = true;
               }
            }
         }
      }

      return var4;
   }

   public fun silentScreenShot(ScreenshotPath: String?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().silentScreenShot(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().silentScreenShot(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.silentScreenShot(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public fun silentUninstall(packageName: String?): Boolean {
      var var5: TPSKV = TPSKV.INSTANCE;
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (var5.getPadType() == 1) {
         return IMdmProxy.b().silentUninstall(AppManagerKt.getApplication(), var1);
      } else if (var5.getPadType() == 2) {
         return com.i3.mdm.IMdmProxy.b().silentUninstall(AppManagerKt.getApplication(), var1);
      } else {
         var var3: Boolean = false;
         if (var5.getPadType() == 4) {
            var3 = false;
            if (allDevicePolicyManager != null) {
               var3 = false;
               if (allDevicePolicyManager.silentUninstall(AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public suspend fun updateSystemLocale(mLocale: Locale): Boolean {
      try {
         if (TPSKV.INSTANCE.getPadType() == 4) {
            Class.forName("com.android.internal.app.LocalePicker").getDeclaredMethod("updateLocale", Locale.class).invoke(null, var1);
            return Boxing.a(true);
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      return Boxing.a(false);
   }

   companion object Companion private constructor() {
      public final val INSTANCE: MdmUtils
         public final get() {
            return MdmUtils.access$getINSTANCE$delegate$cp().getValue() as MdmUtils;
         }

      public final val allDevicePolicyManager: AllDevicePolicyManager?
      public final val isTCLOpenSilentAndPhone: Boolean

   }
}
