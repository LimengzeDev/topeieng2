package com.tpln.core.router

class TpPlugin {
   @JvmStatic
   public TpPlugin.Companion Companion = new TpPlugin.Companion(null);
   @JvmStatic
   public java.lang.String PLUGIN_PROVIDER_NAME = "插件跳转provider";
   @JvmStatic
   public java.lang.String PLUGIN_PROVIDER_PATH = "/plugin/main/provider";


   companion object Companion private constructor() {
      public const val PLUGIN_PROVIDER_NAME: String
      public const val PLUGIN_PROVIDER_PATH: String

   }
}
