package com.google.android.material.transition;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Shader.TileMode;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.PathParser;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.transition.PathMotion;
import androidx.transition.PatternPathMotion;
import androidx.transition.Transition;
import androidx.transition.TransitionSet;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerSize;
import com.google.android.material.shape.RelativeCornerSize;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearanceModel.CornerSizeUnaryOperator;

class TransitionUtils {
   private static final String EASING_TYPE_CUBIC_BEZIER = "cubic-bezier";
   private static final String EASING_TYPE_FORMAT_END = ")";
   private static final String EASING_TYPE_FORMAT_START = "(";
   private static final String EASING_TYPE_PATH = "path";
   @AttrRes
   static final int NO_ATTR_RES_ID = 0;
   static final int NO_DURATION = -1;
   private static final int PATH_TYPE_ARC = 1;
   private static final int PATH_TYPE_LINEAR = 0;
   private static final RectF transformAlphaRectF = new RectF();

   private TransitionUtils() {
   }

   static float calculateArea(@NonNull RectF var0) {
      return var0.width() * var0.height();
   }

   static ShapeAppearanceModel convertToRelativeCornerSizes(ShapeAppearanceModel var0, RectF var1) {
      return var0.withTransformedCornerSizes(new CornerSizeUnaryOperator(var1) {
         final RectF val$bounds;

         {
            this.val$bounds = var1;
         }

         @NonNull
         public CornerSize apply(@NonNull CornerSize var1) {
            if (!(var1 instanceof RelativeCornerSize)) {
               var1 = new RelativeCornerSize(var1.getCornerSize(this.val$bounds) / this.val$bounds.height());
            }

            return (CornerSize)var1;
         }
      });
   }

   static Shader createColorShader(@ColorInt int var0) {
      return new LinearGradient(0.0F, 0.0F, 0.0F, 0.0F, var0, var0, TileMode.CLAMP);
   }

   @NonNull
   static <T> T defaultIfNull(@Nullable T var0, @NonNull T var1) {
      if (var0 == null) {
         var0 = var1;
      }

      return (T)var0;
   }

   static View findAncestorById(View var0, @IdRes int var1) {
      String var2 = var0.getResources().getResourceName(var1);

      while (var0 != null) {
         if (var0.getId() == var1) {
            return var0;
         }

         ViewParent var3 = var0.getParent();
         if (!(var3 instanceof View)) {
            break;
         }

         var0 = (View)var3;
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(" is not a valid ancestor");
      throw new IllegalArgumentException(var4.toString());
   }

   static View findDescendantOrAncestorById(View var0, @IdRes int var1) {
      View var2 = var0.findViewById(var1);
      return var2 != null ? var2 : findAncestorById(var0, var1);
   }

   private static float getControlPoint(String[] var0, int var1) {
      float var2 = Float.parseFloat(var0[var1]);
      if (!(var2 < 0.0F) && !(var2 > 1.0F)) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Motion easing control point value must be between 0 and 1; instead got: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private static String getEasingContent(String var0, String var1) {
      return var0.substring(var1.length() + 1, var0.length() - 1);
   }

   static RectF getLocationOnScreen(View var0) {
      int[] var5 = new int[2];
      var0.getLocationOnScreen(var5);
      int var2 = var5[0];
      int var1 = var5[1];
      int var3 = var0.getWidth();
      int var4 = var0.getHeight();
      return new RectF((float)var2, (float)var1, (float)(var3 + var2), (float)(var4 + var1));
   }

   static RectF getRelativeBounds(View var0) {
      return new RectF((float)var0.getLeft(), (float)var0.getTop(), (float)var0.getRight(), (float)var0.getBottom());
   }

   static Rect getRelativeBoundsRect(View var0) {
      return new Rect(var0.getLeft(), var0.getTop(), var0.getRight(), var0.getBottom());
   }

   private static boolean isEasingType(String var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("(");
      boolean var2;
      if (var0.startsWith(var3.toString()) && var0.endsWith(")")) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isShapeAppearanceSignificant(ShapeAppearanceModel var0, RectF var1) {
      boolean var2;
      if (var0.getTopLeftCornerSize().getCornerSize(var1) == 0.0F
         && var0.getTopRightCornerSize().getCornerSize(var1) == 0.0F
         && var0.getBottomRightCornerSize().getCornerSize(var1) == 0.0F
         && var0.getBottomLeftCornerSize().getCornerSize(var1) == 0.0F) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + var2 * (var1 - var0);
   }

   static float lerp(
      float var0,
      float var1,
      @FloatRange(from = 0.0,to = 1.0) float var2,
      @FloatRange(from = 0.0,to = 1.0) float var3,
      @FloatRange(from = 0.0,to = 1.0) float var4
   ) {
      return lerp(var0, var1, var2, var3, var4, false);
   }

   static float lerp(
      float var0,
      float var1,
      @FloatRange(from = 0.0,to = 1.0) float var2,
      @FloatRange(from = 0.0,to = 1.0) float var3,
      @FloatRange(from = 0.0) float var4,
      boolean var5
   ) {
      if (!var5 || !(var4 < 0.0F) && !(var4 > 1.0F)) {
         if (var4 < var2) {
            return var0;
         } else {
            return var4 > var3 ? var1 : lerp(var0, var1, (var4 - var2) / (var3 - var2));
         }
      } else {
         return lerp(var0, var1, var4);
      }
   }

   static int lerp(
      int var0, int var1, @FloatRange(from = 0.0,to = 1.0) float var2, @FloatRange(from = 0.0,to = 1.0) float var3, @FloatRange(from = 0.0,to = 1.0) float var4
   ) {
      if (var4 < var2) {
         return var0;
      } else {
         return var4 > var3 ? var1 : (int)lerp((float)var0, (float)var1, (var4 - var2) / (var3 - var2));
      }
   }

   static ShapeAppearanceModel lerp(
      ShapeAppearanceModel var0,
      ShapeAppearanceModel var1,
      RectF var2,
      RectF var3,
      @FloatRange(from = 0.0,to = 1.0) float var4,
      @FloatRange(from = 0.0,to = 1.0) float var5,
      @FloatRange(from = 0.0,to = 1.0) float var6
   ) {
      if (var6 < var4) {
         return var0;
      } else {
         return var6 > var5
            ? var1
            : transformCornerSizes(
               var0,
               var1,
               var2,
               new TransitionUtils.CornerSizeBinaryOperator(var2, var3, var4, var5, var6) {
                  final RectF val$endBounds;
                  final float val$endFraction;
                  final float val$fraction;
                  final RectF val$startBounds;
                  final float val$startFraction;

                  {
                     this.val$startBounds = var1;
                     this.val$endBounds = var2;
                     this.val$startFraction = var3;
                     this.val$endFraction = var4;
                     this.val$fraction = var5;
                  }

                  @NonNull
                  @Override
                  public CornerSize apply(@NonNull CornerSize var1, @NonNull CornerSize var2) {
                     return new AbsoluteCornerSize(
                        TransitionUtils.lerp(
                           var1.getCornerSize(this.val$startBounds),
                           var2.getCornerSize(this.val$endBounds),
                           this.val$startFraction,
                           this.val$endFraction,
                           this.val$fraction
                        )
                     );
                  }
               }
            );
      }
   }

   static void maybeAddTransition(TransitionSet var0, @Nullable Transition var1) {
      if (var1 != null) {
         var0.f(var1);
      }
   }

   static boolean maybeApplyThemeDuration(Transition var0, Context var1, @AttrRes int var2) {
      if (var2 != 0 && var0.getDuration() == -1L) {
         var2 = MaterialAttributes.resolveInteger(var1, var2, -1);
         if (var2 != -1) {
            var0.setDuration((long)var2);
            return true;
         }
      }

      return false;
   }

   static boolean maybeApplyThemeInterpolator(Transition var0, Context var1, @AttrRes int var2, TimeInterpolator var3) {
      if (var2 != 0 && var0.getInterpolator() == null) {
         var0.setInterpolator(resolveThemeInterpolator(var1, var2, var3));
         return true;
      } else {
         return false;
      }
   }

   static boolean maybeApplyThemePath(Transition var0, Context var1, @AttrRes int var2) {
      if (var2 != 0) {
         PathMotion var3 = resolveThemePath(var1, var2);
         if (var3 != null) {
            var0.setPathMotion(var3);
            return true;
         }
      }

      return false;
   }

   static void maybeRemoveTransition(TransitionSet var0, @Nullable Transition var1) {
      if (var1 != null) {
         var0.o(var1);
      }
   }

   static TimeInterpolator resolveThemeInterpolator(Context var0, @AttrRes int var1, @NonNull TimeInterpolator var2) {
      TypedValue var3 = new TypedValue();
      if (var0.getTheme().resolveAttribute(var1, var3, true)) {
         if (var3.type == 3) {
            String var4 = String.valueOf(var3.string);
            if (isEasingType(var4, "cubic-bezier")) {
               String[] var7 = getEasingContent(var4, "cubic-bezier").split(",");
               if (var7.length == 4) {
                  return PathInterpolatorCompat.a(getControlPoint(var7, 0), getControlPoint(var7, 1), getControlPoint(var7, 2), getControlPoint(var7, 3));
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
                  var5.append(var7.length);
                  throw new IllegalArgumentException(var5.toString());
               }
            } else if (isEasingType(var4, "path")) {
               return PathInterpolatorCompat.b(PathParser.e(getEasingContent(var4, "path")));
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Invalid motion easing type: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be a string");
         }
      } else {
         return var2;
      }
   }

   @Nullable
   static PathMotion resolveThemePath(Context var0, @AttrRes int var1) {
      TypedValue var2 = new TypedValue();
      if (var0.getTheme().resolveAttribute(var1, var2, true)) {
         var1 = var2.type;
         if (var1 == 16) {
            var1 = var2.data;
            if (var1 == 0) {
               return null;
            } else if (var1 == 1) {
               return new MaterialArcMotion();
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Invalid motion path type: ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }
         } else if (var1 == 3) {
            return new PatternPathMotion(PathParser.e(String.valueOf(var2.string)));
         } else {
            throw new IllegalArgumentException("Motion path theme attribute must either be an enum value or path data string");
         }
      } else {
         return null;
      }
   }

   private static int saveLayerAlphaCompat(Canvas var0, Rect var1, int var2) {
      RectF var3 = transformAlphaRectF;
      var3.set(var1);
      return VERSION.SDK_INT >= 21 ? var0.saveLayerAlpha(var3, var2) : var0.saveLayerAlpha(var3.left, var3.top, var3.right, var3.bottom, var2, 31);
   }

   static void transform(Canvas var0, Rect var1, float var2, float var3, float var4, int var5, TransitionUtils.CanvasOperation var6) {
      if (var5 > 0) {
         int var7 = var0.save();
         var0.translate(var2, var3);
         var0.scale(var4, var4);
         if (var5 < 255) {
            saveLayerAlphaCompat(var0, var1, var5);
         }

         var6.run(var0);
         var0.restoreToCount(var7);
      }
   }

   static ShapeAppearanceModel transformCornerSizes(
      ShapeAppearanceModel var0, ShapeAppearanceModel var1, RectF var2, TransitionUtils.CornerSizeBinaryOperator var3
   ) {
      ShapeAppearanceModel var4;
      if (isShapeAppearanceSignificant(var0, var2)) {
         var4 = var0;
      } else {
         var4 = var1;
      }

      return var4.toBuilder()
         .setTopLeftCornerSize(var3.apply(var0.getTopLeftCornerSize(), var1.getTopLeftCornerSize()))
         .setTopRightCornerSize(var3.apply(var0.getTopRightCornerSize(), var1.getTopRightCornerSize()))
         .setBottomLeftCornerSize(var3.apply(var0.getBottomLeftCornerSize(), var1.getBottomLeftCornerSize()))
         .setBottomRightCornerSize(var3.apply(var0.getBottomRightCornerSize(), var1.getBottomRightCornerSize()))
         .build();
   }

   interface CanvasOperation {
      void run(Canvas var1);
   }

   interface CornerSizeBinaryOperator {
      @NonNull
      CornerSize apply(@NonNull CornerSize var1, @NonNull CornerSize var2);
   }
}
