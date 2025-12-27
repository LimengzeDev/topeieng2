package com.tpln.dub.view

import android.view.View
import android.view.Window
import android.view.View.OnClickListener
import android.widget.PopupWindow
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented

class PeyinMorePopFavoriteWindow(contentView: View, width: Int, height: Int) : PopupWindow, OnClickListener {
   private final var mContainer: View?
   private final var mListener: com.tpln.dub.view.PeyinMorePopFavoriteWindow.IPeyinMorePopWindowListener?
   private final var mWindow: Window?
   public final var studentEbookID: String?
      internal set


   private fun backgroundAlpha() {
   }

   private fun init(contentView: View, width: Int, height: Int) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `init$lambda-0`(var0: PeyinMorePopFavoriteWindow, var1: View) {
   }

   public open fun dismiss() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public fun setPeyinMorePopWindowListener(l: com.tpln.dub.view.PeyinMorePopFavoriteWindow.IPeyinMorePopWindowListener?) {
   }

   public fun showAsDropDown(anchor: View?, height1: Int) {
   }

   interface IPeyinMorePopWindowListener {
      public abstract fun select(position: Int) {
      }
   }
}
