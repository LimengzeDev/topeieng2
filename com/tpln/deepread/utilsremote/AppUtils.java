package com.tpln.deepread.utilsremote

class AppUtils {
   @JvmStatic
   public AppUtils.Companion Companion = new AppUtils.Companion(null);
   @JvmStatic
   private java.lang.String TIME_TYPE;
   @JvmStatic
   private java.lang.String TIME_TYPE1 = "yyyy-MM-dd";
   @JvmStatic
   private java.lang.String TIME_TYPE2 = "yyyy-MM-dd HH:mm:ss";
   @JvmStatic
   private java.lang.String TIME_TYPE3 = "yyyy-MM";
   @JvmStatic
   private java.lang.String TIME_TYPE_TRANSFORMATION1 = "dd-MM-yyyy";
   @JvmStatic
   private java.lang.String TIME_TYPE_TRANSFORMATION2 = "dd-MM-yyyy HH:mm:ss";
   @JvmStatic
   private java.lang.String TIME_TYPE_TRANSFORMATION3 = "MM-yyyy";
   @JvmStatic
   private int TYPE_YM = 3;
   @JvmStatic
   private int TYPE_YMD = 1;
   @JvmStatic
   private int TYPE_YMD_HMS = 2;


   companion object Companion private constructor() {
      private final val TIME_TYPE: String?
      private final val TIME_TYPE1: String
      private final val TIME_TYPE2: String
      private final val TIME_TYPE3: String
      private final val TIME_TYPE_TRANSFORMATION1: String
      private final val TIME_TYPE_TRANSFORMATION2: String
      private final val TIME_TYPE_TRANSFORMATION3: String
      public final var TYPE_YM: Int
         internal set
      public final var TYPE_YMD: Int
         internal set
      public final var TYPE_YMD_HMS: Int
         internal set


      public fun getSystemTime(): Long {
         return 0L;
      }
   }
}
