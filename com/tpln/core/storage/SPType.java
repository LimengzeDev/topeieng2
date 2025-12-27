package com.tpln.core.storage

enum class SPType {
   @JvmStatic
   CN_DEFAULT("CN_DEFAULT", 0),
   @JvmStatic
   DESKTOP("desktop", 2),
   @JvmStatic
   EM_DEFAULT("EM_DEFAULT", 0),
   @JvmStatic
   EM_LOGIN("EM_LOGIN", 2),
   @JvmStatic
   SP_TYPE_DEVICE("SP_TYPE_DEVICE", 0),
   @JvmStatic
   SP_TYPE_USER("SP_TYPE_USER", 2);

   @JvmStatic
   private SPType[] $VALUES = $values();

   public final var key: String
      internal set
   public final var mode: Int
      internal set

   init {
      this.key = var3;
      this.mode = var4;
   }
}
