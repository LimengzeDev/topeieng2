package com.tpln.core.utils.function

private enum class IChineseAgeStage {
   @JvmStatic
   CHILD("201"),
   @JvmStatic
   CN_LIVE("206"),
   @JvmStatic
   CN_PROMOTION("209"),
   @JvmStatic
   HIGH_SCHOOL("204"),
   @JvmStatic
   MIDDLE_SCHOOL("203"),
   @JvmStatic
   PAY_BOOK("205"),
   @JvmStatic
   POPULAR("2"),
   @JvmStatic
   PRIMARY_SCHOOL("202"),
   @JvmStatic
   TEXTWINS_MIDDLE("208"),
   @JvmStatic
   TEXTWINS_PRIMARY("207");

   @JvmStatic
   private IChineseAgeStage[] $VALUES = $values();

   public final val stage: String

   init {
      this.stage = var3;
   }

   public fun getAgeStage(): String {
      return this.stage;
   }
}
