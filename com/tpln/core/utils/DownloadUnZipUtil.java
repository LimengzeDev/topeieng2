package com.tpln.core.utils

import com.tpln.core.utils.download.DownLoadUtils

class DownloadUnZipUtil {
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_ERROR = "1003";
   @JvmStatic
   public java.lang.String CODE_DOWNLOAD_EXCEPTION = "1004";
   @JvmStatic
   public java.lang.String CODE_PARSE_JSON_ERROR = "1001";
   @JvmStatic
   public DownloadUnZipUtil.Companion Companion = new DownloadUnZipUtil.Companion(null);
   @JvmStatic
   private Lazy<DownLoadUtils> downLoadUtils$delegate = LazyKt.b(<unrepresentable>.INSTANCE);


   public fun downloadUnZipToString(zipUrl: String, zipPsw: String, downPath: String, jsonName: String, success: (String) -> Unit, error: (String) -> Unit) {
   }

   companion object Companion private constructor() {
      public const val CODE_DOWNLOAD_ERROR: String
      public const val CODE_DOWNLOAD_EXCEPTION: String
      public const val CODE_PARSE_JSON_ERROR: String
      public final val downLoadUtils: DownLoadUtils
         public final get() {
            return null;
         }


   }
}
