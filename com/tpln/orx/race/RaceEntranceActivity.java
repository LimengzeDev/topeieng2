package com.tpln.orx.race

import android.content.BroadcastReceiver
import android.content.Intent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.IEtpMatchProvider
import com.tpln.webview.WebViewLandscapeActivity

@Route(name = "赛事游戏页", path = "/orx/race/entrance")
class RaceEntranceActivity : WebViewLandscapeActivity {
   @JvmStatic
   public RaceEntranceActivity.Companion Companion = new RaceEntranceActivity.Companion(null);
   @JvmStatic
   public java.lang.String JS_METHOD_REFRESH_RACE = "refreshRace";
   @JvmStatic
   public java.lang.String JS_METHOD_TO_ACHIEVEMENT = "toAchievement";
   @JvmStatic
   public java.lang.String JS_METHOD_TO_RETURN_MATH_PERSONAL = "returnMathPersonal";
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val etpMatchProvider: IEtpMatchProvider
      private final get() {
         return null;
      }

   private final var isOthers: Boolean
   private final var isReturnMathPersonal: Boolean
   private final var isToAchievement: Boolean
   private final val receiver: BroadcastReceiver


   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public override fun initView() {
   }

   protected override fun onDestroy() {
   }

   protected open fun onNewIntent(intent: Intent?) {
   }

   public override fun returnAchievement() {
   }

   companion object Companion private constructor() {
      public const val JS_METHOD_REFRESH_RACE: String
      public const val JS_METHOD_TO_ACHIEVEMENT: String
      public const val JS_METHOD_TO_RETURN_MATH_PERSONAL: String

   }
}
