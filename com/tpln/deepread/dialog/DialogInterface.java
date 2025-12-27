package com.tpln.deepread.dialog

import android.content.Context

interface DialogInterface {
   public abstract fun create(context: Context): DialogInterface? {
   }

   public abstract fun dismiss(): DialogInterface? {
   }

   public abstract fun setAccpet(accpet: String?, listener: com.tpln.deepread.dialog.DialogInterface.onDialogAccpetClickListener<String>?): DialogInterface? {
   }

   public abstract fun setCancel(cancel: String?, listener: com.tpln.deepread.dialog.DialogInterface.onDialogCancelClickListener<String>?): DialogInterface? {
   }

   public abstract fun setContent(content: String?): DialogInterface? {
   }

   public abstract fun setObj(obj: Any?): DialogInterface? {
   }

   public abstract fun setTitle(title: String): DialogInterface? {
   }

   public abstract fun show(): DialogInterface? {
   }

   interface onDialogAccpetClickListener<T> {
      public abstract fun accpet(t: Any?, dialog: DialogInterface?) {
      }
   }

   interface onDialogCancelClickListener<T> {
      public abstract fun cancel(t: Any?, dialog: DialogInterface?) {
      }
   }
}
