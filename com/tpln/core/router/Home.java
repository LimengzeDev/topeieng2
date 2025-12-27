package com.tpln.core.router

class Home {
   @JvmStatic
   public Home.Companion Companion = new Home.Companion(null);
   @JvmStatic
   public java.lang.String home_activity = "/tphome/home_activity";
   @JvmStatic
   public java.lang.String landscape2 = "/tphome/landscape2";


   companion object Companion private constructor() {
      public const val home_activity: String
      public const val landscape2: String

   }
}
