package com.tpln.core.utils

import com.tpln.core.utils.download.DownLoadUtils
import java.util.HashMap

class GameWebViewLoadUtil {
   @JvmStatic
   public GameWebViewLoadUtil.Companion Companion = new GameWebViewLoadUtil.Companion(null);
   @JvmStatic
   private HashMap<java.lang.String, DownLoadUtils> map = new HashMap<>();

   private final val ZIP: String


   private fun updateResourceZipEnd(listener: UpdateResourceZipListener) {
   }

   public fun updateResourceZip(zipurl: String?, moduleCode: String?, version: String?, listener: UpdateResourceZipListener) {
   }

   companion object Companion private constructor() {
      public final var map: HashMap<String, DownLoadUtils>
         internal set

   }
}
