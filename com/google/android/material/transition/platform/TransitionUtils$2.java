package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.transition.platform.TransitionUtils.CornerSizeBinaryOperator;

final class TransitionUtils$2 implements CornerSizeBinaryOperator {
   final RectF val$endBounds;
   final float val$endFraction;
   final float val$fraction;
   final RectF val$startBounds;
   final float val$startFraction;

   TransitionUtils$2(RectF var1, RectF var2, float var3, float var4, float var5) {
      this.val$startBounds = var1;
      this.val$endBounds = var2;
      this.val$startFraction = var3;
      this.val$endFraction = var4;
      this.val$fraction = var5;
   }

   @NonNull
   public CornerSize apply(@NonNull CornerSize var1, @NonNull CornerSize var2) {
      return new AbsoluteCornerSize(
         TransitionUtils.lerp(
            var1.getCornerSize(this.val$startBounds), var2.getCornerSize(this.val$endBounds), this.val$startFraction, this.val$endFraction, this.val$fraction
         )
      );
   }
}
