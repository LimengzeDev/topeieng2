package com.tpln.core.router

class XsEngine {
   @JvmStatic
   public XsEngine.Companion Companion = new XsEngine.Companion(null);
   @JvmStatic
   public java.lang.String engine = "/tpengine/engine";
   @JvmStatic
   private java.lang.String engine_root = "/tpengine/";
   @JvmStatic
   public java.lang.String engine_test_activity = "/tpengine/xsengine_test_activity";
   @JvmStatic
   public java.lang.String speechEngine = "/tpengine/speechEngine";


   companion object Companion private constructor() {
      public const val engine: String
      private const val engine_root: String
      public const val engine_test_activity: String
      public const val speechEngine: String

   }
}
