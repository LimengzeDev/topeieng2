package com.google.android.material.transition.platform;

import android.animation.TimeInterpolator;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.google.android.material.R.attr;
import com.google.android.material.animation.AnimationUtils;

@RequiresApi(21)
public final class MaterialFade extends MaterialVisibility<FadeProvider> {
   private static final float DEFAULT_FADE_END_THRESHOLD_ENTER = 0.3F;
   private static final float DEFAULT_START_SCALE = 0.8F;
   @AttrRes
   private static final int DEFAULT_THEMED_EASING_ATTR = attr.motionEasingLinear;
   @AttrRes
   private static final int DEFAULT_THEMED_INCOMING_DURATION_ATTR = attr.motionDurationShort2;
   @AttrRes
   private static final int DEFAULT_THEMED_OUTGOING_DURATION_ATTR = attr.motionDurationShort1;

   public MaterialFade() {
      super(createPrimaryAnimatorProvider(), createSecondaryAnimatorProvider());
   }

   private static FadeProvider createPrimaryAnimatorProvider() {
      FadeProvider var0 = new FadeProvider();
      var0.setIncomingEndThreshold(0.3F);
      return var0;
   }

   private static VisibilityAnimatorProvider createSecondaryAnimatorProvider() {
      ScaleProvider var0 = new ScaleProvider();
      var0.setScaleOnDisappear(false);
      var0.setIncomingStartScale(0.8F);
      return var0;
   }

   @NonNull
   @Override
   TimeInterpolator getDefaultEasingInterpolator(boolean var1) {
      return AnimationUtils.LINEAR_INTERPOLATOR;
   }

   @AttrRes
   @Override
   int getDurationThemeAttrResId(boolean var1) {
      int var2;
      if (var1) {
         var2 = DEFAULT_THEMED_INCOMING_DURATION_ATTR;
      } else {
         var2 = DEFAULT_THEMED_OUTGOING_DURATION_ATTR;
      }

      return var2;
   }

   @AttrRes
   @Override
   int getEasingThemeAttrResId(boolean var1) {
      return DEFAULT_THEMED_EASING_ATTR;
   }
}
