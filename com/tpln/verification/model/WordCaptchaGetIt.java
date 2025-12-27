package com.tpln.verification.model

class WordCaptchaGetIt(originalImageBase64: String, result: Boolean, token: String, secretKey: String, wordList: MutableList<String>?) {
   public final val originalImageBase64: String
   public final val result: Boolean
   public final val secretKey: String
   public final val token: String
   public final val wordList: MutableList<String>?

}
