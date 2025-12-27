package com.tpln.dub.video.view

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Context
import android.content.DialogInterface
import android.text.InputFilter
import android.text.Spanned
import android.view.View
import android.view.View.OnClickListener
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class ReportIpeiyinDialog : OnClickListener {
   private final var etReport: EditText?
   private final lateinit var ivReport: ImageView
   private final var listener: com.tpln.dub.video.view.ReportIpeiyinDialog.onClickListener?
   private final var mcontext: Context?
   private final var reportDialog: Dialog?
   private final var tvReport: TextView?
   private final var tvReportNum: TextView?


   @JvmStatic
   fun `createDialog$lambda-1`(var0: ReportIpeiyinDialog, var1: DialogInterface) {
   }

   @SuppressLint(["InflateParams"])
   public fun createDialog(context: Context): Dialog {
      return null;
   }

   public fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setOnClickListener(listener: com.tpln.dub.video.view.ReportIpeiyinDialog.onClickListener?) {
   }

   public fun show() {
   }

   private inner class LengthFilter(mMax: Int) : InputFilter {
      ReportIpeiyinDialog this$0;

      private final val mMax: Int


      public open fun filter(source: CharSequence, start: Int, end: Int, dest: Spanned, dstart: Int, dend: Int): CharSequence {
         return null;
      }
   }

   interface onClickListener {
      public abstract fun report(content: String?) {
      }
   }
}
