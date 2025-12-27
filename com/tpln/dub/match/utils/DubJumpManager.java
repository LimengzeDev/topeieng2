package com.tpln.dub.match.utils

import android.app.Activity
import androidx.fragment.app.Fragment
import com.tpln.core.router.provider.DubProvider
import com.tpln.dub.match.bean.GameModel

class DubJumpManager {
   @JvmStatic
   public DubJumpManager.Companion Companion = new DubJumpManager.Companion(null);
   @JvmStatic
   private Lazy<DubProvider> dubProvider$delegate = LazyKt.b(<unrepresentable>.INSTANCE);


   companion object Companion private constructor() {
      private final val dubProvider: DubProvider?
         private final get() {
            return null;
         }



      private fun getCacheRaceInfo(): GameModel? {
         return null;
      }

      public fun continueMatchDub(activity: Activity) {
      }

      public fun isFromMath(activity: Activity): Boolean {
         return false;
      }

      public fun isFromMath(fragemnt: Fragment): Boolean {
         return false;
      }

      public fun matchJumpBook(activity: Activity) {
      }

      public fun mathJumpVideo(activity: Activity) {
      }

      public fun openETPGame(activity: Activity, gameModel: GameModel) {
      }

      public fun toAchievement(activity: Activity, isOthers: Boolean?) {
      }

      public fun toMathPersonal(activity: Activity) {
      }
   }
}
