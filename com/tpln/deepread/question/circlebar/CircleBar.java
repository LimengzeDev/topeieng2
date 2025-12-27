package com.tpln.deepread.question.circlebar

import android.app.Application
import android.content.Context
import android.content.res.Resources
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import android.view.animation.Animation
import android.view.animation.Transformation
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.ScreenUtils
import com.tpln.deepread.R
import kotlin.jvm.internal.Intrinsics

class CircleBar(context: Context, attrs: AttributeSet) : View {
   @JvmStatic
   public CircleBar.Companion Companion = new CircleBar.Companion(null);
   @JvmStatic
   private int TEXT_PADDING;
   @JvmStatic
   private int TEXT_PERCENT_LEFT_PADDING;
   @JvmStatic
   private int TEXT_PERCENT_SIZE = ScreenUtils.dp2px(30.0F);
   @JvmStatic
   private int TEXT_PERCENT_TOP_PADDING;
   @JvmStatic
   private int TEXT_SIZE;
   @JvmStatic
   private int TEXT_TITLE_PADDING;

   private final var anim: com.tpln.deepread.question.circlebar.CircleBar.CircleBarAnim?
   private final var barWidth: Float
   private final var bgColor: Int
   private final var bgPaint: Paint?
   private final var circleBarListener: OnCircleBarListener?
   private final var colorPickGradient: ColorPickGradient?
   private final var curProgress: Float
   private final var defaultSize: Int
   private final var divider: Int
   private final var duration: Int
   private final var mRectF: RectF?
   private final var maxNum: Float
   private final var onAnimationListener: com.tpln.deepread.question.circlebar.CircleBar.OnAnimationListener?
   private final var paintBg: Paint?
   private final var paintText: Paint?
   private final var progressColor: Int
   private final var progressNum: Float
   private final var progressPaint: Paint?
   private final var progressSweepAngle: Float
   private final var radius: Int
   private final var startAngle: Float
   private final var sweepAngle: Float
   private final var title: String?
   private final var titleSize: Int

   @JvmStatic
   fun {
      var var1: Application = AppManagerKt.getApplication();
      Intrinsics.d(var1);
      TEXT_SIZE = var1.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.dp_64);
      var1 = AppManagerKt.getApplication();
      Intrinsics.d(var1);
      var var3: Resources = var1.getApplicationContext().getResources();
      var var0: Int = R.dimen.dp_10;
      TEXT_TITLE_PADDING = var3.getDimensionPixelSize(R.dimen.dp_10);
      var1 = AppManagerKt.getApplication();
      Intrinsics.d(var1);
      TEXT_PADDING = var1.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.dp_20);
      var1 = AppManagerKt.getApplication();
      Intrinsics.d(var1);
      TEXT_PERCENT_TOP_PADDING = var1.getApplicationContext().getResources().getDimensionPixelSize(var0);
      var1 = AppManagerKt.getApplication();
      Intrinsics.d(var1);
      TEXT_PERCENT_LEFT_PADDING = var1.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.dp_24);
   }


   private fun init(context: Context, attrs: AttributeSet) {
   }

   private fun measureSize(defaultSize: Int, measureSpec: Int): Int {
      return 0;
   }

   private fun setColorByProgress(progressNum: Float) {
   }

   protected open fun onDraw(canvas: Canvas) {
   }

   protected open fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
   }

   public fun setDuration(time: Int): CircleBar {
      return null;
   }

   public fun setMaxNum(maxNum: Float): CircleBar {
      return null;
   }

   public fun setOnAnimationListener(onAnimationListener: com.tpln.deepread.question.circlebar.CircleBar.OnAnimationListener?) {
   }

   public fun setOnCircleBarListener(circleBarListener: OnCircleBarListener?) {
   }

   public fun start(progressNum: Float) {
   }

   inner class CircleBarAnim : Animation {
      CircleBar this$0;


      protected open fun applyTransformation(interpolatedTime: Float, t: Transformation) {
      }
   }

   companion object Companion private constructor() {
      private final val TEXT_PADDING: Int
      private final val TEXT_PERCENT_LEFT_PADDING: Int
      private final val TEXT_PERCENT_SIZE: Int
      private final val TEXT_PERCENT_TOP_PADDING: Int
      private final val TEXT_SIZE: Int
      private final val TEXT_TITLE_PADDING: Int

   }

   interface OnAnimationListener {
      public abstract fun howTiChangeProgressColor(paint: Paint?, interpolatedTime: Float, updateNum: Float, maxNum: Float) {
      }

      public abstract fun howToChangeText(interpolatedTime: Float, updateNum: Float, maxNum: Float): String? {
      }
   }
}
