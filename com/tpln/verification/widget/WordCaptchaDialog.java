package com.tpln.verification.widget

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class WordCaptchaDialog : Dialog {
   private final var baseImageBase64: String
   private final var handler: Handler?
   private final var key: String
   private final var mContext: Context?
   public final var mOnResultsListener: com.tpln.verification.widget.WordCaptchaDialog.OnResultsListener?
      internal set
   private final var mTitle: String?



   private fun checkCaptcha(pointListStr: String) {
   }

   private fun loadCaptcha() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onCreate$lambda-1`(var0: WordCaptchaDialog, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `onCreate$lambda-2`(var0: WordCaptchaDialog, var1: View) {
   }

   public fun initEvent() {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   public fun refresh() {
   }

   public fun runUIDelayed(run: Runnable, de: Int) {
   }

   public fun setOnResultsListener(mOnResultsListener: com.tpln.verification.widget.WordCaptchaDialog.OnResultsListener) {
   }

   public fun setTitle(title: String) {
   }

   interface OnResultsListener {
      public abstract fun onResultsClick(result: String) {
      }
   }
}
