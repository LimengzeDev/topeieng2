package com.tpln.core.utils

import android.widget.EditText

class SystemMenuHelper {
   @JvmStatic
   public SystemMenuHelper.Companion Companion = new SystemMenuHelper.Companion(null);
   @JvmStatic
   public int ID_COPY = 16908321;
   @JvmStatic
   public int ID_CUT = 16908320;
   @JvmStatic
   public int ID_PASTE = 16908322;
   @JvmStatic
   public int ID_SHARE = 16908341;


   companion object Companion private constructor() {
      public const val ID_COPY: Int
      public const val ID_CUT: Int
      public const val ID_PASTE: Int
      public const val ID_SHARE: Int


      public fun disableSystemMenu(editText: EditText?, displayAllSystemMenu: Boolean, ids: IntArray) {
      }

      public fun disableSystemMenuCopy(editText: EditText?) {
      }
   }
}
