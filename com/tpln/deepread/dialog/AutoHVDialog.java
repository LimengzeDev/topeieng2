package com.tpln.deepread.dialog

import android.app.Activity
import android.app.Dialog
import android.view.View
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class AutoHVDialog : android.view.View.OnClickListener {
   private final var dialog: Dialog?
   private final var listener: com.tpln.deepread.dialog.AutoHVDialog.OnClickListener?
   private final var tvAccept: TextView?
   private final var tvCancel: TextView?
   private final var tvContent: TextView?
   private final var tvTitle: TextView?


   public fun createDialog(context: Activity, content: String?, accept: String?, cancel: String?, title: String?): Dialog? {
      return null;
   }

   public fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setOnClickListener(listener: com.tpln.deepread.dialog.AutoHVDialog.OnClickListener?) {
   }

   public fun show() {
   }

   interface OnClickListener {
      public abstract fun accept() {
      }

      public abstract fun cancel() {
      }
   }
}
