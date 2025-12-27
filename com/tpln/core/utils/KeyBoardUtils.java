package com.tpln.core.utils

import android.view.View
import android.widget.EditText

object KeyBoardUtils private constructor() {
   @JvmStatic
   public KeyBoardUtils INSTANCE = new KeyBoardUtils();


   public fun closeKeyboard(view: View) {
   }

   public fun editTextAble(view: View, editable: Boolean) {
   }

   public fun forceToUseSougouInput() {
   }

   public fun isOpen(mEditText: EditText): Boolean {
      return false;
   }

   public fun openKeyboard(view: View) {
   }
}
