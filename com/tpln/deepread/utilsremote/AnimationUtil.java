package com.tpln.deepread.utilsremote

import android.view.animation.TranslateAnimation
import kotlin.jvm.internal.Intrinsics

object AnimationUtil private constructor() {
   @JvmStatic
   public AnimationUtil INSTANCE = new AnimationUtil();

   private final val TAG: String

   @JvmStatic
   fun {
      var var0: java.lang.String = AnimationUtil.class.getSimpleName();
      Intrinsics.f(var0, "AnimationUtil::class.java.simpleName");
      TAG = var0;
   }


   public fun moveToViewBottom(toYValue: Float, durationMillis: Long): TranslateAnimation {
      return null;
   }

   public fun moveToViewLocation(fromYValue: Float, durationMillis: Long): TranslateAnimation {
      return null;
   }
}
