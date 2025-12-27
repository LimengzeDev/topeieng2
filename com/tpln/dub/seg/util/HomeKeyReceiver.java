package com.tpln.dub.seg.util

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class HomeKeyReceiver : BroadcastReceiver {
   private final var listener: com.tpln.dub.seg.util.HomeKeyReceiver.HomeKeyListener?


   public open fun onReceive(context: Context?, intent: Intent?) {
   }

   public fun setHomeKeyListener(listener: com.tpln.dub.seg.util.HomeKeyReceiver.HomeKeyListener) {
   }

   interface HomeKeyListener {
      public abstract fun onHomeKeyPressed() {
      }
   }
}
