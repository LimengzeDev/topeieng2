package com.tpln.preload

import android.app.Application
import android.os.Environment
import android.os.StatFs
import android.text.format.Formatter
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.gson.JsonUtil
import java.io.File
import kotlin.jvm.internal.Intrinsics

public const val MINIM_SD_SIZE: Int = 512000

public fun checkDiskSpace(): Boolean {
   if (!isSDCardFree()) {
      var var0: java.lang.String = getAvailableExternalMemorySize();
      var var1: StringBuilder = new StringBuilder();
      var1.append("downloadResource disk space is not enough availableSize=");
      var1.append(var0);
      preloadLog(var1.toString());
      LDBus.INSTANCE.sendSpecial("preloadLowDiskSpace", JsonUtil.INSTANCE.toJson(new LowDiskSpaceInfo("com.tpln.plugin.en_audiovisual", var0)));
      return false;
   } else {
      return true;
   }
}

public fun getAvailableExternalMemorySize(): String {
   var var0: Application = AppManagerKt.getApplication();
   if (var0 != null) {
      var var1: StatFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
      var var2: java.lang.String = Formatter.formatFileSize(var0, var1.getAvailableBlocksLong() * var1.getBlockSizeLong());
      Intrinsics.f(var2, "formatFileSize(it, availableBytes)");
      return var2;
   } else {
      return "";
   }
}

public fun getCachedList(cacheFile: File): MutableList<DownloadResourceInfo>? {
   Intrinsics.g(var0, "cacheFile");

   var var10000: Exception;
   label27: {
      var var2: java.util.List;
      try {
         var2 = JsonUtil.INSTANCE.fromJsonList(FileUtilKt.getFileContent(var0), DownloadResourceInfo.class);
      } catch (Exception var4) {
         var10000 = var4;
         break label27;
      }

      if (var2 == null) {
         return null;
      }

      try {
         return CollectionsKt.Y0(var2);
      } catch (Exception var3) {
         var10000 = var3;
      }
   }

   var10000.printStackTrace();
   return null;
}

public fun isSDCardFree(): Boolean {
   var var0: Boolean;
   if (Environment.getExternalStorageDirectory().getFreeSpace() / (long)1024 >= 512000L) {
      var0 = true;
   } else {
      var0 = false;
   }

   return var0;
}

public fun preloadLog(msg: String) {
   Intrinsics.g(var0, "msg");
   var var1: StringBuilder = new StringBuilder();
   var1.append(' ');
   var1.append(var0);
   L.el("preload", var1.toString());
}

