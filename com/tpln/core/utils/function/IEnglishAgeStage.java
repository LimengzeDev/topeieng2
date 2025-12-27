package com.tpln.core.utils.function

private enum class IEnglishAgeStage {
   @JvmStatic
   CHILD("101"),
   @JvmStatic
   HIGH_SCHOOL("104"),
   @JvmStatic
   MIDDLE_SCHOOL("103"),
   @JvmStatic
   POPULAR("1"),
   @JvmStatic
   PRIMARY_SCHOOL("102");

   @JvmStatic
   private IEnglishAgeStage[] $VALUES = $values();

   public final val stage: String

   init {
      this.stage = var3;
   }

   public fun getAgeStage(): String {
      return this.stage;
   }
}
