package com.tpln.dub.seg.util

import com.tpln.dub.seg.mode.FReadParams

class DubNotificationManager {
   @JvmStatic
   public DubNotificationManager.Companion Companion = new DubNotificationManager.Companion(null);


   companion object Companion private constructor() {
      public fun notifyAllPartFinish() {
      }

      public fun notifyCheckFailFinish() {
      }

      public fun notifyExit(fReadParams: FReadParams?) {
      }

      public fun notifyPartFinish(partNo: Int?) {
      }
   }
}
