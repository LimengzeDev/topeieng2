package com.tpln.dub.match.utils

object NumberUtilsKt private constructor() {
   @JvmStatic
   public NumberUtilsKt INSTANCE = new NumberUtilsKt();
   @JvmStatic
   private java.lang.String[] sectionUnit = new java.lang.String[]{"", "万", "亿", "万亿"};
   @JvmStatic
   private java.lang.String[] valToChn = new java.lang.String[]{"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};

   public final var sectionUnit: Array<String>
      internal set
   public final var valToChn: Array<String>
      internal set


   private fun sectionToChniese(section: Int, isFirstSection: Boolean): String {
      return null;
   }

   public fun numToChinese(num: Int): String {
      return null;
   }
}
