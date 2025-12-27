package com.tpln.dub.utils

object NoFastClickUtils private constructor() {
   @JvmStatic
   public NoFastClickUtils INSTANCE = new NoFastClickUtils();

   private const val MIN_CLICK_DELAY_TIME: Int = 1000
   private final var lastClickTime: Long = 0L
   private const val spaceTime: Int = 1000


   public fun isFastClick(): Boolean {
      return false;
   }

   public fun isNoFastClick(): Boolean {
      return false;
   }
}
