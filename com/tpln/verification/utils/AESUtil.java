package com.tpln.verification.utils

object AESUtil private constructor() {
   @JvmStatic
   public AESUtil INSTANCE = new AESUtil();

   private final val ALGORITHM: String = "AES"
   private final val ALGORITHMSTR: String = "AES/ECB/PKCS7Padding"


   @Throws(java/lang/Exception::class)
   private fun encrypt(encryptKey: String, content: String): ByteArray {
      return null;
   }

   public fun encode(content: String, key: String): String {
      return null;
   }
}
