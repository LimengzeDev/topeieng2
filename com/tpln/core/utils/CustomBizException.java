package com.tpln.core.utils

open class CustomBizException(message: String?) : Exception {
   private final var customMessage: String?
   public open val message: String?
      public open get() {
         return this.customMessage;
      }


   open fun CustomBizException() {
      this(null, 1, null);
   }

   init {
      this.customMessage = var1;
   }

   public fun setMessage(message: String?) {
      this.customMessage = var1;
   }
}
