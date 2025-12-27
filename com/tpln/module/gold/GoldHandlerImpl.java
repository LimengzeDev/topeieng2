package com.tpln.module.gold

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.os.Build.VERSION
import android.view.MotionEvent
import android.view.View
import android.view.ViewParent
import android.view.ViewPropertyAnimator
import android.view.View.OnTouchListener
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.ImageView
import com.tpln.core.exts.ContextKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.DateUtil
import com.tpln.module.home.view.ShimmerDrawable
import com.tpln.refactor.R.dimen
import java.util.Arrays
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class GoldHandlerImpl : GoldHandler {
   private final var currentAnimatorSet: AnimatorSet?
   private final var currentAppearAnimator: ObjectAnimator?
   private final var isHandAnimationShown: Boolean


   private fun createScaleAnimator(view: ImageView, propertyName: String, values: FloatArray): ObjectAnimator {
      var var4: ObjectAnimator = ObjectAnimator.ofFloat(var1, var2, Arrays.copyOf(var3, var3.length));
      Intrinsics.f(var4, "ofFloat(view, propertyName, *values)");
      return var4;
   }

   @JvmStatic
   fun `performAppearAnimation$lambda-1`(var0: GoldHandlerImpl, var1: Function0, var2: Boolean, var3: ImageView, var4: ImageView) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$callback");
      Intrinsics.g(var3, "$goldView");
      Intrinsics.g(var4, "$aideView");
      var0.isHandAnimationShown = true;
      var1.invoke();
      if (var2) {
         var var6: DateUtil = DateUtil.INSTANCE;
         var var5: StringBuilder = new StringBuilder();
         var5.append("switch_steal_gold_task");
         var5.append(TPSKV.INSTANCE.getStudentId());
         if (!var6.isSameDay(var5.toString())) {
            var0.performHandAnimation(var3, var4);
         }
      }
   }

   @JvmStatic
   fun `performDisappearAnimation$lambda-2`(var0: GoldHandlerImpl) {
      Intrinsics.g(var0, "this$0");
      var0.isHandAnimationShown = false;
   }

   private fun performHandAnimation(targetView: ImageView, aideView: ImageView) {
      if (this.currentAnimatorSet != null) {
         this.currentAnimatorSet.cancel();
      }

      var var5: ShimmerDrawable = new ShimmerDrawable();
      if (VERSION.SDK_INT >= 23) {
         var1.setForeground(var5);
      }

      var5.startShimmer();
      var var4: AnimatorSet = new AnimatorSet();
      var4.playTogether(
         new Animator[]{
            this.createScaleAnimator(var1, "scaleX", 1.0F, 1.1F, 1.0F),
            this.createScaleAnimator(var1, "scaleY", 1.0F, 1.1F, 1.0F),
            this.createScaleAnimator(var2, "scaleX", 1.0F, 0.5F, 1.0F),
            this.createScaleAnimator(var2, "scaleY", 1.0F, 0.5F, 1.0F)
         }
      );
      var4.setDuration(1500L);
      var4.setInterpolator(new AccelerateDecelerateInterpolator());
      var4.addListener(new AnimatorListenerAdapter(var5) {
         final ShimmerDrawable $shimmerDrawable;

         public void onAnimationEnd(@NotNull Animator var1) {
         }
      });
      this.currentAnimatorSet = var4;
      if (var4 != null) {
         var4.start();
      }
   }

   public override fun performAppearAnimation(isShow: Boolean, targetView: View, goldView: ImageView, aideView: ImageView, callback: () -> Boolean) {
      Intrinsics.g(var2, "targetView");
      Intrinsics.g(var3, "goldView");
      Intrinsics.g(var4, "aideView");
      Intrinsics.g(var5, "callback");
      var2.setAlpha(1.0F);
      var var9: ViewParent = var2.getParent();
      Objects.requireNonNull(var9, "null cannot be cast to non-null type android.view.View");
      var var10: View = var9 as View;
      var2.animate().cancel();
      var var13: ViewPropertyAnimator = var2.animate();
      var var8: Int = var10.getWidth();
      var var7: Int = var2.getWidth();
      var var11: Context = var2.getContext();
      Intrinsics.f(var11, "targetView.context");
      var var12: Int = ContextKt.getDimens(var11, dimen.dp_15);
      var var6: Int;
      if (var12 != null) {
         var6 = var12;
      } else {
         var6 = 15;
      }

      var13.x((float)(var8 - var7 - var6))
         .setDuration(200L)
         .setInterpolator(new AccelerateDecelerateInterpolator())
         .withEndAction(new b(this, var5, var1, var3, var4))
         .start();
   }

   public override fun performDisappearAnimation(targetView: View, aideView: ImageView) {
      Intrinsics.g(var1, "targetView");
      Intrinsics.g(var2, "aideView");
      var var3: ViewParent = var1.getParent();
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.view.View");
      var var4: View = var3 as View;
      var1.animate().cancel();
      var1.animate()
         .x((float)(var4.getWidth() - var1.getWidth() / 2))
         .alpha(0.7F)
         .setDuration(800L)
         .setInterpolator(new AccelerateDecelerateInterpolator())
         .withEndAction(new c(this))
         .start();
   }

   public override fun setDragListen(targetView: View, callback: (Int) -> Boolean) {
      Intrinsics.g(var1, "targetView");
      Intrinsics.g(var2, "callback");
      var1.setOnTouchListener(new GoldHandlerImpl.DraggableTouchListener(this, var2));
   }

   private inner class DraggableTouchListener(callback: (Int) -> Boolean) : OnTouchListener {
      GoldHandlerImpl this$0;

      public final val callback: (Int) -> Boolean
      private final var dX: Float
      private final var dY: Float
      private final var startTime: Long
      private final var startX: Float
      private final var startY: Float

      init {
         Intrinsics.g(var2, "callback");
         this.this$0 = var1;
         super();
         this.callback = var2;
      }

      @JvmStatic
      fun `onTouch$lambda-0`(var0: GoldHandlerImpl.DraggableTouchListener) {
         Intrinsics.g(var0, "this$0");
         var0.callback.invoke(1);
      }

      public open fun onTouch(view: View, event: MotionEvent): Boolean {
         Intrinsics.g(var1, "view");
         Intrinsics.g(var2, "event");
         var var6: Int = var2.getAction();
         if (var6 != 0) {
            if (var6 != 1) {
               if (var6 != 2) {
                  return false;
               }

               var var13: ViewParent = var1.getParent();
               Objects.requireNonNull(var13, "null cannot be cast to non-null type android.view.View");
               var var24: View = var13 as View;
               var var4: Float = var2.getRawX() + this.dX;
               var var5: Float = var2.getRawY() + this.dY;
               var var3: Float;
               if (var4 < 0.0F) {
                  var3 = 0.0F;
               } else {
                  var3 = var4;
                  if ((float)var1.getWidth() + var4 > (float)var24.getWidth()) {
                     var3 = (float)(var24.getWidth() - var1.getWidth());
                  }
               }

               if (var5 < 0.0F) {
                  var4 = 0.0F;
               } else {
                  var4 = var5;
                  if ((float)var1.getHeight() + var5 > (float)var24.getHeight()) {
                     var4 = (float)(var24.getHeight() - var1.getHeight());
                  }
               }

               var1.animate().x(var3).y(var4).setDuration(0L).start();
            } else if (System.currentTimeMillis() - this.startTime >= 200L
               || !(Math.abs(var2.getRawX() - this.startX) < 10.0F)
               || !(Math.abs(var2.getRawY() - this.startY) < 10.0F)) {
               var var16: ViewParent = var1.getParent();
               Objects.requireNonNull(var16, "null cannot be cast to non-null type android.view.View");
               var var25: View = var16 as View;
               var1.setAlpha(1.0F);
               var1.animate().cancel();
               var var17: ViewPropertyAnimator = var1.animate();
               var var7: Int = var25.getWidth();
               var var8: Int = var1.getWidth();
               var var14: Context = var1.getContext();
               Intrinsics.f(var14, "view.context");
               var var15: Int = ContextKt.getDimens(var14, dimen.dp_15);
               if (var15 != null) {
                  var6 = var15;
               } else {
                  var6 = 15;
               }

               var17.x((float)(var7 - var8 - var6))
                  .setDuration(500L)
                  .setInterpolator(new AccelerateDecelerateInterpolator())
                  .withEndAction(new a(this))
                  .start();
            } else if (!GoldHandlerImpl.access$isHandAnimationShown$p(this.this$0)) {
               this.callback.invoke(2);
            } else {
               this.callback.invoke(3);
            }
         } else {
            this.dX = var1.getX() - var2.getRawX();
            this.dY = var1.getY() - var2.getRawY();
            this.startX = var2.getRawX();
            this.startY = var2.getRawY();
            this.startTime = System.currentTimeMillis();
         }

         return true;
      }
   }
}
