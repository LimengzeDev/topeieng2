package com.tpln.deepread.utilsremote

import android.text.Spannable
import android.text.method.LinkMovementMethod
import android.view.MotionEvent
import android.widget.TextView
import java.util.Timer

class MyLinkMovementMethod : LinkMovementMethod {
   @JvmStatic
   private long CLICK_DELAY = 1500L;
   @JvmStatic
   public MyLinkMovementMethod.Companion Companion = new MyLinkMovementMethod.Companion(null);
   @JvmStatic
   private MyLinkMovementMethod sInstance;

   private final var isLongClickModule: Boolean
   private final var lastClickTime: Long
   private final var timer: Timer?


   public open fun onTouchEvent(widget: TextView, buffer: Spannable, event: MotionEvent): Boolean {
      return false;
   }

   companion object Companion private constructor() {
      private const val CLICK_DELAY: Long
      public final val instance: MyLinkMovementMethod?
         public final get() {
            return null;
         }

      private final var sInstance: MyLinkMovementMethod?

   }
}
