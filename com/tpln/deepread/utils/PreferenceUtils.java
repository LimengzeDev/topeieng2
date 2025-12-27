package com.tpln.deepread.utils

import android.content.Context

class PreferenceUtils {
   @JvmStatic
   public PreferenceUtils.Companion Companion = new PreferenceUtils.Companion(null);


   companion object Companion private constructor() {
      public fun getPrefString(context: Context?, id: String, value: String?): String {
         return null;
      }

      public fun setPrefString(context: Context?, key: String?, value: String?) {
      }
   }
}
