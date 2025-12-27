package com.tpln.core.broadcast

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class ApplicationCloseBroadcast : BroadcastReceiver {
   @JvmStatic
   private java.lang.String ACTION_NAME = "Broadcast_close_application";
   @JvmStatic
   public ApplicationCloseBroadcast.Companion Companion = new ApplicationCloseBroadcast.Companion(null);


   public open fun onReceive(context: Context?, intent: Intent?) {
   }

   companion object Companion private constructor() {
      public final val ACTION_NAME: String


      public fun registerDesktopBraodcast() {
      }
   }
}
