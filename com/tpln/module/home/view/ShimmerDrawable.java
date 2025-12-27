package com.tpln.module.home.view

import android.animation.ValueAnimator
import android.graphics.Canvas
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Path.Direction
import android.graphics.Shader.TileMode
import android.graphics.drawable.Drawable
import java.util.Objects
import kotlin.jvm.internal.Intrinsics

class ShimmerDrawable : Drawable {
   private final var linearGradient: LinearGradient?
   private final val paint: Paint = new Paint()
   private final val path: Path = new Path()
   private final var translateX: Float
   private final var translateY: Float
   private final val valueAnimator: ValueAnimator


   private fun clearShimmerEffect() {
      this.linearGradient = null;
      this.paint.setShader(null);
      this.invalidateSelf();
   }

   private fun initializeShimmerEffect() {
      var var6: LinearGradient = new LinearGradient(
         (float)this.getBounds().width(),
         (float)this.getBounds().height(),
         -((float)this.getBounds().width()),
         -((float)this.getBounds().height()),
         new int[]{16777215, -1, 16777215},
         new float[]{0.25F, 0.5F, 0.75F},
         TileMode.CLAMP
      );
      this.linearGradient = var6;
      this.paint.setShader(var6);
      this.invalidateSelf();
   }

   @JvmStatic
   fun `valueAnimator$lambda-1$lambda-0`(var0: ShimmerDrawable, var1: ValueAnimator) {
      Intrinsics.g(var0, "this$0");
      var var3: Any = var1.getAnimatedValue();
      Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Float");
      var var2: Float = var3 as java.lang.Float
         * (float)Math.sqrt((double)(var0.getBounds().width() * var0.getBounds().width() + var0.getBounds().height() * var0.getBounds().height()));
      var0.translateX = var2;
      var0.translateY = var2;
      var0.invalidateSelf();
   }

   public open fun draw(canvas: Canvas) {
      Intrinsics.g(var1, "canvas");
      if (this.linearGradient != null) {
         var var9: LinearGradient = new LinearGradient(
            (float)this.getBounds().width(),
            (float)this.getBounds().height(),
            (float)this.getBounds().width() - this.translateX,
            (float)this.getBounds().height() - this.translateY,
            new int[]{16777215, -1, 16777215},
            new float[]{0.25F, 0.5F, 0.75F},
            TileMode.CLAMP
         );
         this.linearGradient = var9;
         this.paint.setShader(var9);
         this.path.reset();
         this.path.addCircle((float)this.getBounds().centerX(), (float)this.getBounds().centerY(), (float)this.getBounds().width() / 2.0F, Direction.CW);
         var1.save();
         var1.clipPath(this.path);
         var1.drawRect(this.getBounds(), this.paint);
         var1.restore();
      }
   }

   public open fun getAlpha(): Int {
      return this.paint.getAlpha();
   }

   public open fun getOpacity(): Int {
      return -3;
   }

   public open fun setAlpha(alpha: Int) {
      this.paint.setAlpha(var1);
   }

   public open fun setColorFilter(colorFilter: ColorFilter?) {
      this.paint.setColorFilter(var1);
   }

   public fun startShimmer() {
      this.valueAnimator.start();
   }

   public fun stopShimmer() {
      this.valueAnimator.cancel();
   }
}
