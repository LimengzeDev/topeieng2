package com.tpln.verification.model

class CaptchaGetIt(originalImageBase64: String, point: Point, jigsawImageBase64: String, token: String, result: Boolean, opAdmin: Boolean, secretKey: String) {
   public final val jigsawImageBase64: String
   public final val opAdmin: Boolean
   public final val originalImageBase64: String
   public final val point: Point
   public final val result: Boolean
   public final val secretKey: String
   public final val token: String

}
