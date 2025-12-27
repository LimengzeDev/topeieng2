package com.tpln.module.start.utils

import android.app.Application
import androidx.core.content.ContextCompat
import com.crash.EnCrashUtils
import com.crash.EnBaseCrash.AppUndecidedCrash
import com.readapp.basecommon.AppConstant
import com.readapp.basecommon.GlobalStaticVariables
import com.readapp.basecommon.commonutils.AppStatusUtil
import com.readapp.basecommon.commonutils.File.BaseFileUtils
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.MdmUtils
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.MdmUtils.Companion
import com.tpln.refactor.R.string
import kotlin.jvm.internal.Intrinsics

class AppInteractWithSystemUtils {
   private fun isOnline() {
      var var1: Companion = MdmUtils.Companion;
      MdmUtils.Companion.getINSTANCE().setInstallNonMarketApp(true);
      var1.getINSTANCE().setUsbDisable();
      var1.getINSTANCE().setADBDisable();
      var var2: Application = AppManagerKt.getApplication();
      if (var2 != null) {
         if (ContextCompat.checkSelfPermission(var2, "android.permission.READ_EXTERNAL_STORAGE") == 0 && AppManagerKt.isSupportDeskTop()) {
            var1.getINSTANCE().setHomeEnable();
            var1.getINSTANCE().setHomeLauncher("com.tpln.clauncher", ResourceUtils.getString(string.package_name_desktop_client_path));
         } else {
            var1.getINSTANCE().setHomeLauncher(AppManagerKt.getAppPackageName(), ResourceUtils.getString(string.package_name_readapp_client_path));
            var1.getINSTANCE().setHomeDisable();
         }
      }

      var1.getINSTANCE().setNotificationDisable();
      var1.getINSTANCE().setRecentDisable();
      var1.getINSTANCE().setRecentGone();
   }

   private fun isTest() {
      var var1: Companion = MdmUtils.Companion;
      MdmUtils.Companion.getINSTANCE().setHomeEnable();
      var1.getINSTANCE().setADBEnable();
      var1.getINSTANCE().setUsbEnable();
      var1.getINSTANCE().setRecentEnable();
      var1.getINSTANCE().setRecentVisible();
   }

   public fun checkH5Files() {
      if (AppStatusUtil.getInstance().getLaunchMode() != 3 || FileUtilKt.getFileSize(AppConstant.GLocalH5DATAPATH) == 0L) {
         var var1: StringBuilder = new StringBuilder();
         var1.append(AppConstant.GLocalDataDirPath);
         var1.append("baseRes.zip");
         FileUtilKt.deleteFileByPath(var1.toString());
         var var5: java.lang.String = AppConstant.GLocalH5DATAPATH;
         Intrinsics.f(AppConstant.GLocalH5DATAPATH, "GLocalH5DATAPATH");
         FileUtilKt.deleteFileByPath(var5);
         BaseFileUtils.copyAssetH5ToSDCard();

         try {
            var1 = new StringBuilder();
            var1.append(AppConstant.GLocalDataDirPath);
            var1.append("baseRes.zip");
            BaseFileUtils.upZipFile(var1.toString(), AppConstant.GLocalH5DATAPATH);
            TPSKVExtKt.setH5Version(TPSKV.INSTANCE, AppConstant.H5BASE_VERSION);
            AppStatusUtil.getInstance().setLaunchMode(3);
         } catch (Exception var4) {
            var4.printStackTrace();
            var var2: EnCrashUtils = EnCrashUtils.a;
            var var3: StringBuilder = new StringBuilder();
            var3.append("h5 upzip error=");
            var3.append(var4.getMessage());
            var2.c("CLI004", var3.toString(), new AppUndecidedCrash());
         }
      }
   }

   public fun initMdmConfig() {
      label42: {
         label41: {
            label46: {
               label38:
               try {
                  if (!GlobalStaticVariables.isTest && !GlobalStaticVariables.isTCLTest) {
                     break label38;
                  }
                  break label46;
               } catch (Exception var5) {
                  break label42;
               }

               try {
                  this.isOnline();
                  break label41;
               } catch (Exception var4) {
                  break label42;
               }
            }

            try {
               this.isTest();
            } catch (Exception var3) {
               break label42;
            }
         }

         try {
            if (AppManagerKt.getDeviceType() === PadType.I3) {
               MdmUtils.Companion.getINSTANCE().clearNetworkWhiteList();
            }

            return;
         } catch (Exception var2) {
         }
      }

      L.e("mdm 初始化失败");
   }
}
