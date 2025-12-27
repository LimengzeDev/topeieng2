package com.google.android.material.transition.platform;

import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator;

final class TransitionUtils$1 implements CornerSizeUnaryOperator {
   final RectF val$bounds;

   TransitionUtils$1(RectF var1) {
      this.val$bounds = var1;
   }

   @NonNull
   public CornerSize apply(@NonNull CornerSize var1) {
      if (!(var1 instanceof RelativeCornerSize)) {
         var1 = new RelativeCornerSize(var1.getCornerSize(this.val$bounds) / this.val$bounds.height());
      }

      return (CornerSize)var1;
   }
}
