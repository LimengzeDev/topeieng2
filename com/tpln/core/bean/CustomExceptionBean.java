package com.tpln.core.bean

data class CustomExceptionBean(errorCode: String, errorMessage: String, additionalInfo: String?) {
   public final val additionalInfo: String?
   public final var deviceTypeName: String
      internal set
   public final val errorCode: String
   public final val errorMessage: String
   public final var imei: String
      internal set
   public final var timestamp: Long
      internal set
   public final var userId: String
      internal set


   public operator fun component1(): String {
      return null;
   }

   public operator fun component2(): String {
      return null;
   }

   public operator fun component3(): String? {
      return null;
   }

   public fun copy(errorCode: String, errorMessage: String, additionalInfo: String?): CustomExceptionBean {
      return null;
   }

   public override operator fun equals(other: Any?): Boolean {
      return false;
   }

   public override fun hashCode(): Int {
      return 0;
   }

   public override fun toString(): String {
      return null;
   }
}
