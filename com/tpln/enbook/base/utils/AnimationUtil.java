package com.tpln.enbook.base.utils;

import android.view.animation.TranslateAnimation;

public class AnimationUtil {
   private static final String TAG = "AnimationUtil";

   public static TranslateAnimation moveToViewBottom(float var0, long var1) {
      TranslateAnimation var3 = new TranslateAnimation(1, 0.0F, 1, 0.0F, 1, 0.0F, 1, var0);
      var3.setDuration(var1);
      return var3;
   }

   public static TranslateAnimation moveToViewLocation(float var0, long var1) {
      TranslateAnimation var3 = new TranslateAnimation(1, 0.0F, 1, 0.0F, 1, var0, 1, 0.0F);
      var3.setDuration(var1);
      return var3;
   }
}
