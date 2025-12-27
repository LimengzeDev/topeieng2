package com.tpln.core.utils.logrecord

import java.util.zip.ZipOutputStream

object LogZipUtils private constructor() {
   @JvmStatic
   public LogZipUtils INSTANCE = new LogZipUtils();

   private const val BUFFER_SIZE: Int = 4096


   @Throws(java/io/IOException::class)
   private fun addFileToZip(path: String, srcFile: String, zip: ZipOutputStream) {
   }

   @Throws(java/io/IOException::class)
   private fun addFolderToZip(path: String, srcFolder: String, zip: ZipOutputStream) {
   }

   @Throws(java/io/IOException::class)
   public fun unzipFile(zipFilePath: String?, destDirectory: String) {
   }

   @Throws(java/io/IOException::class)
   public fun zipFolder(srcFolder: String, destZipFile: String?) {
   }
}
