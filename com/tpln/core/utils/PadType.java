package com.tpln.core.utils

enum class PadType {
   @JvmStatic
   I3(3.0F),
   @JvmStatic
   I4(4.0F),
   @JvmStatic
   I4IChinese(4.2F),
   @JvmStatic
   I4IEnglish(4.1F),
   @JvmStatic
   I4International(4.3F),
   @JvmStatic
   I5(5.0F),
   @JvmStatic
   I5KUBI(5.1F),
   @JvmStatic
   I5NORMAL(5.2F),
   @JvmStatic
   Other(-1.0F),
   @JvmStatic
   P80(2.0F),
   @JvmStatic
   QCH(1.0F);

   @JvmStatic
   private PadType[] $VALUES = $values();

   private final val versionNum: Float

   init {
      this.versionNum = var3;
   }

   public fun getVersionNum(): Float {
      return this.versionNum;
   }
}
