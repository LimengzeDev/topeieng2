package com.tpln.module.devLog.xsengine

import com.tpln.network.entity.Result

object OSSUploadManager private constructor() {
   @JvmStatic
   public OSSUploadManager INSTANCE = new OSSUploadManager();

   public final val logRepository: LogRepository = new LogRepository()


   private suspend fun auth(): Result<UploadAuthBean> {
      return null;
   }

   private suspend fun putOssFile(data: UploadAuthBean, filePath: String, process: ((String) -> Unit)?): Result<UploadFileBean> {
      return null;
   }

   public fun doUploadBookLogs(success: ((UploadFileBean) -> Unit)?, error: ((String) -> Unit)?, process: ((String) -> Unit)?) {
   }

   public fun doUploadJarLogs(success: ((UploadFileBean) -> Unit)?, error: ((String) -> Unit)?, process: ((String) -> Unit)?) {
   }

   public fun doUploadLogs(success: ((UploadFileBean) -> Unit)?, error: ((String) -> Unit)?, process: ((String) -> Unit)?) {
   }
}
