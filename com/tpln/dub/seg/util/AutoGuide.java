package com.tpln.dub.seg.util

import android.content.Context
import android.os.Handler
import android.view.View
import com.tpln.dub.seg.view.GuidePopup
import kotlin.jvm.functions.Function0

class AutoGuide {
   private final var autoPlayRunnable: Runnable?
   private final var curShowPosition: Int
   private final var guidePopup: GuidePopup?
   private final var guidePopupRunnable: Runnable?
   public final var isEnable: Boolean
      internal set
   private final var mHandler: Handler?


   @JvmStatic
   fun `autoShowRecordingDialog$lambda-2`(var0: AutoGuide, var1: Context, var2: View, var3: Function0) {
   }

   private fun cancelAutoPlayVideo() {
   }

   private fun cancelAutoShowRecordingDialog() {
   }

   @JvmStatic
   fun `showRecordingDialog$lambda-5`(var0: AutoGuide) {
   }

   public fun autoPlayVideo(playBack: (() -> Unit)?) {
   }

   public fun autoShowRecordingDialog(context: Context, view: View, showPosition: Int, showBack: () -> Unit) {
   }

   public fun cancelAutoAll() {
   }

   public fun init(handler: Handler) {
   }

   public fun resetShowPosition() {
   }

   public fun showRecordingDialog(context: Context, view: View) {
   }
}
