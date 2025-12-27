package com.tpln.verification.model

class CaptchaCheckIt(captchaType: String, token: String, result: Boolean, opAdmin: Boolean) {
   public final val captchaType: String
   public final val opAdmin: Boolean
   public final val result: Boolean
   public final val token: String

}
