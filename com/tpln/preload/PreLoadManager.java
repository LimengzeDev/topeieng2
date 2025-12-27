package com.tpln.preload

import android.app.Application
import android.content.Intent
import android.content.IntentFilter
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.gson.JsonUtil

object PreLoadManager private constructor() {
   @JvmStatic
   public PreLoadManager INSTANCE = new PreLoadManager();

   private final var mDownloadReceiver: DownloadReceiver?


   private fun startDownload(preLoadInfo: PreLoadInfo) {
      var var2: Application = AppManagerKt.getApplication();
      if (var2 != null) {
         var var3: Intent = new Intent("action.BROADCAST_DOWNLOAD_APK_RESOURCE");
         var3.putExtra("preload.extra.EXTRA_DOWNLOAD_LIST", JsonUtil.INSTANCE.toJson(var1.getDownloadList()));
         var3.putExtra("preload.extra.DOWNLOAD_STORAGE_PATH", var1.getRootPath());
         var3.putExtra("preload.extra.DOWNLOAD_CACHE_FILE_NAME", "downloadCache.txt");
         var3.putExtra("preload.extra.SCREEN_STATES", var1.getPreloadDownloadStrategy());
         var3.putExtra("preload.extra.ALLOW_DOWNLOAD", "1");
         var2.sendBroadcast(var3);
      }
   }

   public fun init() {
      var var1: Application = AppManagerKt.getApplication();
      if (var1 != null) {
         var var4: DownloadReceiver = new DownloadReceiver();
         mDownloadReceiver = var4;
         var var2: IntentFilter = new IntentFilter();
         var2.addAction("action.BROADCAST_CHECK_APK_INSTALL");
         var2.addAction("action.BROADCAST_INSTALL_APK");
         var2.addAction("action.BROADCAST_DOWNLOAD_APK_RESOURCE");
         var1.registerReceiver(var4, var2);
         if (mDownloadReceiver != null) {
            mDownloadReceiver.registerPowerScreenReceiver(var1);
         }

         if (mDownloadReceiver != null) {
            mDownloadReceiver.registerNetReceiver(var1);
         }

         if (mDownloadReceiver != null) {
            mDownloadReceiver.resetDownloadTask(var1);
         }

         LDBus.INSTANCE.observer("download_res", <unrepresentable>.INSTANCE);
      }
   }

   public fun release() {
      var var10000: Exception;
      label37: {
         var var1: Application;
         try {
            var1 = AppManagerKt.getApplication();
         } catch (Exception var6) {
            var10000 = var6;
            break label37;
         }

         if (var1 != null) {
            var var2: DownloadReceiver;
            try {
               var2 = mDownloadReceiver;
            } catch (Exception var5) {
               var10000 = var5;
               break label37;
            }

            if (var2 != null) {
               try {
                  var2.unRegister(var1);
                  var1.unregisterReceiver(var2);
               } catch (Exception var4) {
                  var10000 = var4;
                  break label37;
               }
            }
         }

         try {
            LDBus.INSTANCE.remove("download_res");
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }
}
