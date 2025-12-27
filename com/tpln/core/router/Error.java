package com.tpln.core.router

class Error {
   @JvmStatic
   public Error.Companion Companion = new Error.Companion(null);
   @JvmStatic
   public java.lang.String ERROR_HELP_PATH = "/error/help/activity";
   @JvmStatic
   public java.lang.String ERROR_HELP_PATH_DESC = "帮助";
   @JvmStatic
   public java.lang.String ERROR_PATH = "/error/activity";
   @JvmStatic
   public java.lang.String ERROR_PATH_DESC = "纠错页面";
   @JvmStatic
   public java.lang.String ERROR_PATH_NEW = "/error/activity_error_new";


   companion object Companion private constructor() {
      public const val ERROR_HELP_PATH: String
      public const val ERROR_HELP_PATH_DESC: String
      public const val ERROR_PATH: String
      public const val ERROR_PATH_DESC: String
      public const val ERROR_PATH_NEW: String

   }
}
