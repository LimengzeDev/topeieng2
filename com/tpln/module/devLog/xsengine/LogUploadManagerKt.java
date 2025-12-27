package com.tpln.module.devLog.xsengine

import com.tpln.upload.oss.AliyunOssUploadHelper
import com.tpln.upload.oss.AliyunOssUploadHelper.onResultListener

public final val LogBookLogPath: String
   public final get() {
      return null;
   }

public final var LogBookLogZipTemp: String
   internal set
public final var LogFilePath: String
   internal set
public final var LogJarFilePath: String
   internal set

@JvmSynthetic
fun `access$upLoadLogFile`(var0: AliyunOssUploadHelper, var1: java.lang.String, var2: java.lang.String, var3: java.lang.String, var4: onResultListener) {
}

private fun AliyunOssUploadHelper.upLoadLogFile(bucketName: String?, userID: String, uploadFilePath: String?, listener: onResultListener?) {
}

