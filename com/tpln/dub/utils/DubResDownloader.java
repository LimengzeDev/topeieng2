package com.tpln.dub.utils

import com.tpln.core.utils.download.DownLoadUtils
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.seg.mode.SegDubResModel

class DubResDownloader {
   @JvmStatic
   public DubResDownloader.Companion Companion = new DubResDownloader.Companion(null);
   @JvmStatic
   private DownLoadUtils downLoadUtils = new DownLoadUtils();
   @JvmStatic
   private int retryTimes;
   @JvmStatic
   private java.lang.String taskId = "";


   companion object Companion private constructor() {
      public final val downLoadUtils: DownLoadUtils
      private final var retryTimes: Int
      private final var taskId: String


      private fun downloadBook(
         type: Int,
         progress: ((Int) -> Unit)?,
         startUpZip: (() -> Unit)?,
         success: ((String) -> Unit)?,
         fail: ((String) -> Unit)?,
         downloadPath: String?,
         zipPath: String?,
         dirPath: String?,
         resId: String?,
         resVersion: String?,
         pwd: String?
      ) {
      }

      private fun downloadComplete(
         type: Int,
         startUpZip: (() -> Unit)?,
         success: ((String) -> Unit)?,
         fail: ((String) -> Unit)?,
         zipPath: String?,
         dirPath: String?,
         resId: String?,
         resVersion: String?,
         pwd: String?
      ) {
      }

      private fun getResPath(type: Int, dirPath: String, resId: String?, resVersion: String?): String? {
         return null;
      }

      private fun removeHadReadBookZIP(zipPath: String?, resId: String?, resVersion: String?) {
      }

      public fun canResume(): Boolean {
         return false;
      }

      public fun loadRes(
         resInput: DubResInput,
         progress: ((Int) -> Unit)?,
         startUpZip: (() -> Unit)?,
         success: ((String) -> Unit)?,
         fail: ((String) -> Unit)?,
         fReadParams: FReadParams?,
         segDubResModel: SegDubResModel?
      ) {
      }

      public fun onPause() {
      }

      public fun showVideoSrt(bookPath: String): Boolean {
         return false;
      }
   }
}
