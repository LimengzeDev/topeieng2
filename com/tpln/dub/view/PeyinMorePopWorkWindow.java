package com.tpln.dub.view

import android.view.View
import android.view.Window
import android.view.View.OnClickListener
import android.widget.PopupWindow
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class PeyinMorePopWorkWindow(contentView: View, width: Int, height: Int, isMatch: Boolean) : PopupWindow, OnClickListener {
   private final var mContainer: View?
   private final var mListener: com.tpln.dub.view.PeyinMorePopWorkWindow.IPeyinMorePopWindowListener?
   private final var mTvCancelPublish: TextView?
   private final var mWindow: Window?
   public final var studentEbookID: String?
      internal set
   private final var tvDeleteVideo: TextView?


   private fun backgroundAlpha() {
   }

   private fun init(contentView: View, width: Int, height: Int, isMatch: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `init$lambda-0`(var0: PeyinMorePopWorkWindow, var1: View) {
   }

   public open fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setPeyinMorePopWindowListener(l: com.tpln.dub.view.PeyinMorePopWorkWindow.IPeyinMorePopWindowListener?) {
   }

   public fun setShowStyle(isPublish: Boolean) {
   }

   public fun showAsDropDown(anchor: View?, height1: Int) {
   }

   interface IPeyinMorePopWindowListener {
      public abstract fun select(index: Int) {
      }
   }
}
