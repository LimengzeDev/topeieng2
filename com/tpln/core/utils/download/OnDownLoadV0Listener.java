package com.tpln.core.utils.download

interface OnDownLoadV0Listener : OnDownLoadListener {
   public override fun completed() {
   }

   public abstract fun completed(downloadInfo: DownloadInfo) {
   }

   public abstract fun start(downloadInfo: DownloadInfo) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun completed(var0: OnDownLoadV0Listener) {
      }
   }
}
