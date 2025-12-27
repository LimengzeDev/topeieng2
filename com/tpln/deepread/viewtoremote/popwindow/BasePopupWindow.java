package com.tpln.deepread.viewtoremote.popwindow

import android.content.Context

abstract class BasePopupWindow : PopupWindowEx {
   protected final var mOnMorePopupClickListener: com.tpln.deepread.viewtoremote.popwindow.BasePopupWindow.OnMorePopupClickListener?
      internal set
   public open val windowHeight: Int
      public open get() {
         return -1;
      }

   public open val windowWidth: Int
      public open get() {
         return -1;
      }


   open fun BasePopupWindow(var1: Context) {
   }

   public fun setOnPopupClickListener(listener: com.tpln.deepread.viewtoremote.popwindow.BasePopupWindow.OnMorePopupClickListener?) {
   }

   interface OnMorePopupClickListener {
      public abstract fun onPopupClick(event: com.tpln.deepread.viewtoremote.popwindow.BasePopupWindow.TMorePopupClickEvent?, `object`: Any?) {
      }
   }

   enum class TMorePopupClickEvent {
      @JvmStatic
      btnfour,
      @JvmStatic
      btnone,
      @JvmStatic
      btnthree,
      @JvmStatic
      btntwo;
      @JvmStatic
      private BasePopupWindow.TMorePopupClickEvent[] $VALUES = $values();

   }
}
