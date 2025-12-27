package com.tpln.module.home.input

import com.tpln.core.utils.download.DownLoadUtils
import java.util.HashMap

object SougouoemVersionUpdateManager private constructor() {
   @JvmStatic
   public SougouoemVersionUpdateManager INSTANCE = new SougouoemVersionUpdateManager();

   private final var downLoadUtils: DownLoadUtils?
   public final var isCancel: Boolean
      internal set
   public final var isDownloadComplete: Boolean
      internal set
   public final var isDownloading: Boolean
      internal set
   public final var isInstalling: Boolean
      internal set
   public final var path: String = ""
      internal set


   private fun downloadAPK(sougouVersion: SougouVersion?) {
   }

   private fun getHeaders(): HashMap<String, String> {
      return null;
   }

   public fun checkVersion(versionCode: Int, versionName: String) {
   }

   public fun downloadCompletion(apkFilePath: String) {
   }
}
