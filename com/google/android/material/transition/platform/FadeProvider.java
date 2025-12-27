package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public final class FadeProvider implements VisibilityAnimatorProvider {
   private float incomingEndThreshold = 1.0F;

   private static Animator createFadeAnimator(
      View var0, float var1, float var2, @FloatRange(from = 0.0,to = 1.0) float var3, @FloatRange(from = 0.0,to = 1.0) float var4, float var5
   ) {
      ValueAnimator var6 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
      var6.addUpdateListener(new AnimatorUpdateListener(var0, var1, var2, var3, var4) {
         final float val$endFraction;
         final float val$endValue;
         final float val$startFraction;
         final float val$startValue;
         final View val$view;

         {
            this.val$view = var1;
            this.val$startValue = var2;
            this.val$endValue = var3;
            this.val$startFraction = var4;
            this.val$endFraction = var5;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.val$view.setAlpha(TransitionUtils.lerp(this.val$startValue, this.val$endValue, this.val$startFraction, this.val$endFraction, var2));
         }
      });
      var6.addListener(new AnimatorListenerAdapter(var0, var5) {
         final float val$originalAlpha;
         final View val$view;

         {
            this.val$view = var1;
            this.val$originalAlpha = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.val$view.setAlpha(this.val$originalAlpha);
         }
      });
      return var6;
   }

   @Nullable
   public Animator createAppear(@NonNull ViewGroup var1, @NonNull View var2) {
      float var3;
      if (var2.getAlpha() == 0.0F) {
         var3 = 1.0F;
      } else {
         var3 = var2.getAlpha();
      }

      return createFadeAnimator(var2, 0.0F, var3, 0.0F, this.incomingEndThreshold, var3);
   }

   @Nullable
   public Animator createDisappear(@NonNull ViewGroup var1, @NonNull View var2) {
      float var3;
      if (var2.getAlpha() == 0.0F) {
         var3 = 1.0F;
      } else {
         var3 = var2.getAlpha();
      }

      return createFadeAnimator(var2, var3, 0.0F, 0.0F, 1.0F, var3);
   }

   public float getIncomingEndThreshold() {
      return this.incomingEndThreshold;
   }

   public void setIncomingEndThreshold(float var1) {
      this.incomingEndThreshold = var1;
   }
}
