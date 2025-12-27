package com.tpln.deepread.utils

import android.content.SharedPreferences
import android.content.SharedPreferences.Editor
import com.tpln.deepread.utilsremote.SPType

class SharedPreferencesHelper {
   @JvmStatic
   public SharedPreferencesHelper.Companion Companion = new SharedPreferencesHelper.Companion(null);


   companion object Companion private constructor() {
      private fun getCheckWordDay(): String? {
         return null;
      }

      public fun delReadPass() {
      }

      public fun delReadSpokenPass() {
      }

      public fun getCheckWord(needCheckDay: Boolean): String {
         return null;
      }

      public fun getEditor(SPType: SPType?): Editor? {
         return null;
      }

      public fun getIsPlayNotifycation(): Boolean {
         return false;
      }

      public fun getLoginName(): String {
         return null;
      }

      public fun getReadPass(): String {
         return null;
      }

      public fun getReleaseChannel(): String {
         return null;
      }

      public fun getSharedPreferences(spType: SPType): SharedPreferences? {
         return null;
      }

      public fun getUserId(): String {
         return null;
      }

      public fun saveCheckWord(word_name: String?) {
      }

      public fun setReadPass(str: String) {
      }

      public fun setUserId(uid: String) {
      }
   }
}
