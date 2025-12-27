package com.tpln.core.router

class TpLink {
   @JvmStatic
   public TpLink.Companion Companion = new TpLink.Companion(null);
   @JvmStatic
   public java.lang.String TP_LINK_CRASH_LIST_NAME = "崩溃日志列表页";
   @JvmStatic
   public java.lang.String TP_LINK_CRASH_LIST_PATH = "/tplink/crash/list";
   @JvmStatic
   public java.lang.String TP_LINK_MAIN_NAME = "APP跳转过渡页";
   @JvmStatic
   public java.lang.String TP_LINK_MAIN_PATH = "/tplink/transition/jump";


   companion object Companion private constructor() {
      public const val TP_LINK_CRASH_LIST_NAME: String
      public const val TP_LINK_CRASH_LIST_PATH: String
      public const val TP_LINK_MAIN_NAME: String
      public const val TP_LINK_MAIN_PATH: String

   }
}
