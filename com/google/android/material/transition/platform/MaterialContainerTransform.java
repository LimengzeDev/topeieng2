package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Region.Op;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.transition.ArcMotion;
import android.transition.PathMotion;
import android.transition.Transition;
import android.transition.TransitionValues;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.attr;
import com.google.android.material.R.id;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import com.google.android.material.transition.platform.TransitionUtils.CanvasOperation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public final class MaterialContainerTransform extends Transition {
   private static final MaterialContainerTransform.ProgressThresholdsGroup DEFAULT_ENTER_THRESHOLDS = new MaterialContainerTransform.ProgressThresholdsGroup(
      new MaterialContainerTransform.ProgressThresholds(0.0F, 0.25F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 1.0F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 1.0F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 0.75F)
   );
   private static final MaterialContainerTransform.ProgressThresholdsGroup DEFAULT_ENTER_THRESHOLDS_ARC = new MaterialContainerTransform.ProgressThresholdsGroup(
      new MaterialContainerTransform.ProgressThresholds(0.1F, 0.4F),
      new MaterialContainerTransform.ProgressThresholds(0.1F, 1.0F),
      new MaterialContainerTransform.ProgressThresholds(0.1F, 1.0F),
      new MaterialContainerTransform.ProgressThresholds(0.1F, 0.9F)
   );
   private static final MaterialContainerTransform.ProgressThresholdsGroup DEFAULT_RETURN_THRESHOLDS = new MaterialContainerTransform.ProgressThresholdsGroup(
      new MaterialContainerTransform.ProgressThresholds(0.6F, 0.9F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 1.0F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 0.9F),
      new MaterialContainerTransform.ProgressThresholds(0.3F, 0.9F)
   );
   private static final MaterialContainerTransform.ProgressThresholdsGroup DEFAULT_RETURN_THRESHOLDS_ARC = new MaterialContainerTransform.ProgressThresholdsGroup(
      new MaterialContainerTransform.ProgressThresholds(0.6F, 0.9F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 0.9F),
      new MaterialContainerTransform.ProgressThresholds(0.0F, 0.9F),
      new MaterialContainerTransform.ProgressThresholds(0.2F, 0.9F)
   );
   private static final float ELEVATION_NOT_SET = -1.0F;
   public static final int FADE_MODE_CROSS = 2;
   public static final int FADE_MODE_IN = 0;
   public static final int FADE_MODE_OUT = 1;
   public static final int FADE_MODE_THROUGH = 3;
   public static final int FIT_MODE_AUTO = 0;
   public static final int FIT_MODE_HEIGHT = 2;
   public static final int FIT_MODE_WIDTH = 1;
   private static final String PROP_BOUNDS = "materialContainerTransition:bounds";
   private static final String PROP_SHAPE_APPEARANCE = "materialContainerTransition:shapeAppearance";
   private static final String TAG = MaterialContainerTransform.class.getSimpleName();
   public static final int TRANSITION_DIRECTION_AUTO = 0;
   public static final int TRANSITION_DIRECTION_ENTER = 1;
   public static final int TRANSITION_DIRECTION_RETURN = 2;
   private static final String[] TRANSITION_PROPS = new String[]{"materialContainerTransition:bounds", "materialContainerTransition:shapeAppearance"};
   private boolean appliedThemeValues;
   @ColorInt
   private int containerColor;
   private boolean drawDebugEnabled;
   @IdRes
   private int drawingViewId;
   private boolean elevationShadowEnabled;
   @ColorInt
   private int endContainerColor;
   private float endElevation;
   @Nullable
   private ShapeAppearanceModel endShapeAppearanceModel;
   @Nullable
   private View endView;
   @IdRes
   private int endViewId;
   private int fadeMode;
   @Nullable
   private MaterialContainerTransform.ProgressThresholds fadeProgressThresholds;
   private int fitMode;
   private boolean holdAtEndEnabled;
   private boolean pathMotionCustom;
   @Nullable
   private MaterialContainerTransform.ProgressThresholds scaleMaskProgressThresholds;
   @Nullable
   private MaterialContainerTransform.ProgressThresholds scaleProgressThresholds;
   @ColorInt
   private int scrimColor;
   @Nullable
   private MaterialContainerTransform.ProgressThresholds shapeMaskProgressThresholds;
   @ColorInt
   private int startContainerColor;
   private float startElevation;
   @Nullable
   private ShapeAppearanceModel startShapeAppearanceModel;
   @Nullable
   private View startView;
   @IdRes
   private int startViewId;
   private int transitionDirection;

   public MaterialContainerTransform() {
      boolean var1 = false;
      this.drawDebugEnabled = false;
      this.holdAtEndEnabled = false;
      this.pathMotionCustom = false;
      this.appliedThemeValues = false;
      this.drawingViewId = 16908290;
      this.startViewId = -1;
      this.endViewId = -1;
      this.containerColor = 0;
      this.startContainerColor = 0;
      this.endContainerColor = 0;
      this.scrimColor = 1375731712;
      this.transitionDirection = 0;
      this.fadeMode = 0;
      this.fitMode = 0;
      if (VERSION.SDK_INT >= 28) {
         var1 = true;
      }

      this.elevationShadowEnabled = var1;
      this.startElevation = -1.0F;
      this.endElevation = -1.0F;
   }

   public MaterialContainerTransform(@NonNull Context var1, boolean var2) {
      boolean var3 = false;
      this.drawDebugEnabled = false;
      this.holdAtEndEnabled = false;
      this.pathMotionCustom = false;
      this.appliedThemeValues = false;
      this.drawingViewId = 16908290;
      this.startViewId = -1;
      this.endViewId = -1;
      this.containerColor = 0;
      this.startContainerColor = 0;
      this.endContainerColor = 0;
      this.scrimColor = 1375731712;
      this.transitionDirection = 0;
      this.fadeMode = 0;
      this.fitMode = 0;
      if (VERSION.SDK_INT >= 28) {
         var3 = true;
      }

      this.elevationShadowEnabled = var3;
      this.startElevation = -1.0F;
      this.endElevation = -1.0F;
      this.maybeApplyThemeValues(var1, var2);
      this.appliedThemeValues = true;
   }

   private MaterialContainerTransform.ProgressThresholdsGroup buildThresholdsGroup(boolean var1) {
      PathMotion var2 = this.getPathMotion();
      return !(var2 instanceof ArcMotion) && !(var2 instanceof MaterialArcMotion)
         ? this.getThresholdsOrDefault(var1, DEFAULT_ENTER_THRESHOLDS, DEFAULT_RETURN_THRESHOLDS)
         : this.getThresholdsOrDefault(var1, DEFAULT_ENTER_THRESHOLDS_ARC, DEFAULT_RETURN_THRESHOLDS_ARC);
   }

   private static RectF calculateDrawableBounds(View var0, @Nullable View var1, float var2, float var3) {
      if (var1 != null) {
         RectF var4 = TransitionUtils.getLocationOnScreen(var1);
         var4.offset(var2, var3);
         return var4;
      } else {
         return new RectF(0.0F, 0.0F, (float)var0.getWidth(), (float)var0.getHeight());
      }
   }

   private static ShapeAppearanceModel captureShapeAppearance(@NonNull View var0, @NonNull RectF var1, @Nullable ShapeAppearanceModel var2) {
      return TransitionUtils.convertToRelativeCornerSizes(getShapeAppearance(var0, var2), var1);
   }

   private static void captureValues(@NonNull TransitionValues var0, @Nullable View var1, @IdRes int var2, @Nullable ShapeAppearanceModel var3) {
      if (var2 != -1) {
         var0.view = TransitionUtils.findDescendantOrAncestorById(var0.view, var2);
      } else if (var1 != null) {
         var0.view = var1;
      } else {
         var1 = var0.view;
         var2 = id.mtrl_motion_snapshot_view;
         if (var1.getTag(var2) instanceof View) {
            var1 = (View)var0.view.getTag(var2);
            var0.view.setTag(var2, null);
            var0.view = var1;
         }
      }

      View var4 = var0.view;
      if (ViewCompat.X(var4) || var4.getWidth() != 0 || var4.getHeight() != 0) {
         RectF var7;
         if (var4.getParent() == null) {
            var7 = TransitionUtils.getRelativeBounds(var4);
         } else {
            var7 = TransitionUtils.getLocationOnScreen(var4);
         }

         var0.values.put("materialContainerTransition:bounds", var7);
         var0.values.put("materialContainerTransition:shapeAppearance", captureShapeAppearance(var4, var7, var3));
      }
   }

   private static float getElevationOrDefault(float var0, View var1) {
      if (var0 == -1.0F) {
         var0 = ViewCompat.w(var1);
      }

      return var0;
   }

   private static ShapeAppearanceModel getShapeAppearance(@NonNull View var0, @Nullable ShapeAppearanceModel var1) {
      if (var1 != null) {
         return var1;
      } else {
         int var2 = id.mtrl_motion_snapshot_view;
         if (var0.getTag(var2) instanceof ShapeAppearanceModel) {
            return (ShapeAppearanceModel)var0.getTag(var2);
         } else {
            Context var3 = var0.getContext();
            var2 = getTransitionShapeAppearanceResId(var3);
            if (var2 != -1) {
               return ShapeAppearanceModel.builder(var3, var2, 0).build();
            } else {
               return var0 instanceof Shapeable ? ((Shapeable)var0).getShapeAppearanceModel() : ShapeAppearanceModel.builder().build();
            }
         }
      }
   }

   private MaterialContainerTransform.ProgressThresholdsGroup getThresholdsOrDefault(
      boolean var1, MaterialContainerTransform.ProgressThresholdsGroup var2, MaterialContainerTransform.ProgressThresholdsGroup var3
   ) {
      if (!var1) {
         var2 = var3;
      }

      return new MaterialContainerTransform.ProgressThresholdsGroup(
         (MaterialContainerTransform.ProgressThresholds)TransitionUtils.defaultIfNull(this.fadeProgressThresholds, var2.fade),
         (MaterialContainerTransform.ProgressThresholds)TransitionUtils.defaultIfNull(this.scaleProgressThresholds, var2.scale),
         (MaterialContainerTransform.ProgressThresholds)TransitionUtils.defaultIfNull(this.scaleMaskProgressThresholds, var2.scaleMask),
         (MaterialContainerTransform.ProgressThresholds)TransitionUtils.defaultIfNull(this.shapeMaskProgressThresholds, var2.shapeMask)
      );
   }

   @StyleRes
   private static int getTransitionShapeAppearanceResId(Context var0) {
      TypedArray var2 = var0.obtainStyledAttributes(new int[]{attr.transitionShapeAppearance});
      int var1 = var2.getResourceId(0, -1);
      var2.recycle();
      return var1;
   }

   private boolean isEntering(@NonNull RectF var1, @NonNull RectF var2) {
      int var3 = this.transitionDirection;
      boolean var4 = false;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               return false;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Invalid transition direction: ");
               var5.append(this.transitionDirection);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            return true;
         }
      } else {
         if (TransitionUtils.calculateArea(var2) > TransitionUtils.calculateArea(var1)) {
            var4 = true;
         }

         return var4;
      }
   }

   private void maybeApplyThemeValues(Context var1, boolean var2) {
      TransitionUtils.maybeApplyThemeInterpolator(this, var1, attr.motionEasingStandard, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
      int var3;
      if (var2) {
         var3 = attr.motionDurationLong1;
      } else {
         var3 = attr.motionDurationMedium2;
      }

      TransitionUtils.maybeApplyThemeDuration(this, var1, var3);
      if (!this.pathMotionCustom) {
         TransitionUtils.maybeApplyThemePath(this, var1, attr.motionPath);
      }
   }

   public void captureEndValues(@NonNull TransitionValues var1) {
      captureValues(var1, this.endView, this.endViewId, this.endShapeAppearanceModel);
   }

   public void captureStartValues(@NonNull TransitionValues var1) {
      captureValues(var1, this.startView, this.startViewId, this.startShapeAppearanceModel);
   }

   @Nullable
   public Animator createAnimator(@NonNull ViewGroup var1, @Nullable TransitionValues var2, @Nullable TransitionValues var3) {
      if (var2 != null && var3 != null) {
         RectF var12 = (RectF)var2.values.get("materialContainerTransition:bounds");
         ShapeAppearanceModel var10 = (ShapeAppearanceModel)var2.values.get("materialContainerTransition:shapeAppearance");
         if (var12 != null && var10 != null) {
            RectF var9 = (RectF)var3.values.get("materialContainerTransition:bounds");
            ShapeAppearanceModel var11 = (ShapeAppearanceModel)var3.values.get("materialContainerTransition:shapeAppearance");
            if (var9 != null && var11 != null) {
               View var7 = var2.view;
               View var8 = var3.view;
               View var14;
               if (var8.getParent() != null) {
                  var14 = var8;
               } else {
                  var14 = var7;
               }

               View var16;
               View var17;
               if (this.drawingViewId == var14.getId()) {
                  var16 = (View)var14.getParent();
                  var17 = var14;
               } else {
                  var16 = TransitionUtils.findAncestorById(var14, this.drawingViewId);
                  var17 = null;
               }

               RectF var13 = TransitionUtils.getLocationOnScreen(var16);
               float var5 = -var13.left;
               float var4 = -var13.top;
               RectF var18 = calculateDrawableBounds(var16, var17, var5, var4);
               var12.offset(var5, var4);
               var9.offset(var5, var4);
               boolean var6 = this.isEntering(var12, var9);
               if (!this.appliedThemeValues) {
                  this.maybeApplyThemeValues(var14.getContext(), var6);
               }

               MaterialContainerTransform.TransitionDrawable var15 = new MaterialContainerTransform.TransitionDrawable(
                  this.getPathMotion(),
                  var7,
                  var12,
                  var10,
                  getElevationOrDefault(this.startElevation, var7),
                  var8,
                  var9,
                  var11,
                  getElevationOrDefault(this.endElevation, var8),
                  this.containerColor,
                  this.startContainerColor,
                  this.endContainerColor,
                  this.scrimColor,
                  var6,
                  this.elevationShadowEnabled,
                  FadeModeEvaluators.get(this.fadeMode, var6),
                  FitModeEvaluators.get(this.fitMode, var6, var12, var9),
                  this.buildThresholdsGroup(var6),
                  this.drawDebugEnabled
               );
               var15.setBounds(Math.round(var18.left), Math.round(var18.top), Math.round(var18.right), Math.round(var18.bottom));
               ValueAnimator var19 = ValueAnimator.ofFloat(new float[]{0.0F, 1.0F});
               var19.addUpdateListener(new AnimatorUpdateListener(this, var15) {
                  final MaterialContainerTransform this$0;
                  final MaterialContainerTransform.TransitionDrawable val$transitionDrawable;

                  {
                     this.this$0 = var1;
                     this.val$transitionDrawable = var2;
                  }

                  public void onAnimationUpdate(ValueAnimator var1) {
                     this.val$transitionDrawable.setProgress(var1.getAnimatedFraction());
                  }
               });
               this.addListener(new TransitionListenerAdapter(this, var16, var15, var7, var8) {
                  final MaterialContainerTransform this$0;
                  final View val$drawingView;
                  final View val$endView;
                  final View val$startView;
                  final MaterialContainerTransform.TransitionDrawable val$transitionDrawable;

                  {
                     this.this$0 = var1;
                     this.val$drawingView = var2;
                     this.val$transitionDrawable = var3;
                     this.val$startView = var4;
                     this.val$endView = var5;
                  }

                  @Override
                  public void onTransitionEnd(@NonNull Transition var1) {
                     this.this$0.removeListener(this);
                     if (!this.this$0.holdAtEndEnabled) {
                        this.val$startView.setAlpha(1.0F);
                        this.val$endView.setAlpha(1.0F);
                        ViewUtils.getOverlay(this.val$drawingView).remove(this.val$transitionDrawable);
                     }
                  }

                  @Override
                  public void onTransitionStart(@NonNull Transition var1) {
                     ViewUtils.getOverlay(this.val$drawingView).add(this.val$transitionDrawable);
                     this.val$startView.setAlpha(0.0F);
                     this.val$endView.setAlpha(0.0F);
                  }
               });
               return var19;
            }

            Log.w(TAG, "Skipping due to null end bounds. Ensure end view is laid out and measured.");
            return null;
         }

         Log.w(TAG, "Skipping due to null start bounds. Ensure start view is laid out and measured.");
      }

      return null;
   }

   @ColorInt
   public int getContainerColor() {
      return this.containerColor;
   }

   @IdRes
   public int getDrawingViewId() {
      return this.drawingViewId;
   }

   @ColorInt
   public int getEndContainerColor() {
      return this.endContainerColor;
   }

   public float getEndElevation() {
      return this.endElevation;
   }

   @Nullable
   public ShapeAppearanceModel getEndShapeAppearanceModel() {
      return this.endShapeAppearanceModel;
   }

   @Nullable
   public View getEndView() {
      return this.endView;
   }

   @IdRes
   public int getEndViewId() {
      return this.endViewId;
   }

   public int getFadeMode() {
      return this.fadeMode;
   }

   @Nullable
   public MaterialContainerTransform.ProgressThresholds getFadeProgressThresholds() {
      return this.fadeProgressThresholds;
   }

   public int getFitMode() {
      return this.fitMode;
   }

   @Nullable
   public MaterialContainerTransform.ProgressThresholds getScaleMaskProgressThresholds() {
      return this.scaleMaskProgressThresholds;
   }

   @Nullable
   public MaterialContainerTransform.ProgressThresholds getScaleProgressThresholds() {
      return this.scaleProgressThresholds;
   }

   @ColorInt
   public int getScrimColor() {
      return this.scrimColor;
   }

   @Nullable
   public MaterialContainerTransform.ProgressThresholds getShapeMaskProgressThresholds() {
      return this.shapeMaskProgressThresholds;
   }

   @ColorInt
   public int getStartContainerColor() {
      return this.startContainerColor;
   }

   public float getStartElevation() {
      return this.startElevation;
   }

   @Nullable
   public ShapeAppearanceModel getStartShapeAppearanceModel() {
      return this.startShapeAppearanceModel;
   }

   @Nullable
   public View getStartView() {
      return this.startView;
   }

   @IdRes
   public int getStartViewId() {
      return this.startViewId;
   }

   public int getTransitionDirection() {
      return this.transitionDirection;
   }

   @Nullable
   public String[] getTransitionProperties() {
      return TRANSITION_PROPS;
   }

   public boolean isDrawDebugEnabled() {
      return this.drawDebugEnabled;
   }

   public boolean isElevationShadowEnabled() {
      return this.elevationShadowEnabled;
   }

   public boolean isHoldAtEndEnabled() {
      return this.holdAtEndEnabled;
   }

   public void setAllContainerColors(@ColorInt int var1) {
      this.containerColor = var1;
      this.startContainerColor = var1;
      this.endContainerColor = var1;
   }

   public void setContainerColor(@ColorInt int var1) {
      this.containerColor = var1;
   }

   public void setDrawDebugEnabled(boolean var1) {
      this.drawDebugEnabled = var1;
   }

   public void setDrawingViewId(@IdRes int var1) {
      this.drawingViewId = var1;
   }

   public void setElevationShadowEnabled(boolean var1) {
      this.elevationShadowEnabled = var1;
   }

   public void setEndContainerColor(@ColorInt int var1) {
      this.endContainerColor = var1;
   }

   public void setEndElevation(float var1) {
      this.endElevation = var1;
   }

   public void setEndShapeAppearanceModel(@Nullable ShapeAppearanceModel var1) {
      this.endShapeAppearanceModel = var1;
   }

   public void setEndView(@Nullable View var1) {
      this.endView = var1;
   }

   public void setEndViewId(@IdRes int var1) {
      this.endViewId = var1;
   }

   public void setFadeMode(int var1) {
      this.fadeMode = var1;
   }

   public void setFadeProgressThresholds(@Nullable MaterialContainerTransform.ProgressThresholds var1) {
      this.fadeProgressThresholds = var1;
   }

   public void setFitMode(int var1) {
      this.fitMode = var1;
   }

   public void setHoldAtEndEnabled(boolean var1) {
      this.holdAtEndEnabled = var1;
   }

   public void setPathMotion(@Nullable PathMotion var1) {
      super.setPathMotion(var1);
      this.pathMotionCustom = true;
   }

   public void setScaleMaskProgressThresholds(@Nullable MaterialContainerTransform.ProgressThresholds var1) {
      this.scaleMaskProgressThresholds = var1;
   }

   public void setScaleProgressThresholds(@Nullable MaterialContainerTransform.ProgressThresholds var1) {
      this.scaleProgressThresholds = var1;
   }

   public void setScrimColor(@ColorInt int var1) {
      this.scrimColor = var1;
   }

   public void setShapeMaskProgressThresholds(@Nullable MaterialContainerTransform.ProgressThresholds var1) {
      this.shapeMaskProgressThresholds = var1;
   }

   public void setStartContainerColor(@ColorInt int var1) {
      this.startContainerColor = var1;
   }

   public void setStartElevation(float var1) {
      this.startElevation = var1;
   }

   public void setStartShapeAppearanceModel(@Nullable ShapeAppearanceModel var1) {
      this.startShapeAppearanceModel = var1;
   }

   public void setStartView(@Nullable View var1) {
      this.startView = var1;
   }

   public void setStartViewId(@IdRes int var1) {
      this.startViewId = var1;
   }

   public void setTransitionDirection(int var1) {
      this.transitionDirection = var1;
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface FadeMode {
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface FitMode {
   }

   public static class ProgressThresholds {
      @FloatRange(
         from = 0.0,
         to = 1.0
      )
      private final float end;
      @FloatRange(
         from = 0.0,
         to = 1.0
      )
      private final float start;

      public ProgressThresholds(@FloatRange(from = 0.0,to = 1.0) float var1, @FloatRange(from = 0.0,to = 1.0) float var2) {
         this.start = var1;
         this.end = var2;
      }

      @FloatRange(
         from = 0.0,
         to = 1.0
      )
      public float getEnd() {
         return this.end;
      }

      @FloatRange(
         from = 0.0,
         to = 1.0
      )
      public float getStart() {
         return this.start;
      }
   }

   private static class ProgressThresholdsGroup {
      @NonNull
      private final MaterialContainerTransform.ProgressThresholds fade;
      @NonNull
      private final MaterialContainerTransform.ProgressThresholds scale;
      @NonNull
      private final MaterialContainerTransform.ProgressThresholds scaleMask;
      @NonNull
      private final MaterialContainerTransform.ProgressThresholds shapeMask;

      private ProgressThresholdsGroup(
         @NonNull MaterialContainerTransform.ProgressThresholds var1,
         @NonNull MaterialContainerTransform.ProgressThresholds var2,
         @NonNull MaterialContainerTransform.ProgressThresholds var3,
         @NonNull MaterialContainerTransform.ProgressThresholds var4
      ) {
         this.fade = var1;
         this.scale = var2;
         this.scaleMask = var3;
         this.shapeMask = var4;
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface TransitionDirection {
   }

   private static final class TransitionDrawable extends Drawable {
      private static final int COMPAT_SHADOW_COLOR = -7829368;
      private static final int SHADOW_COLOR = 754974720;
      private static final float SHADOW_DX_MULTIPLIER_ADJUSTMENT = 0.3F;
      private static final float SHADOW_DY_MULTIPLIER_ADJUSTMENT = 1.5F;
      private final MaterialShapeDrawable compatShadowDrawable;
      private final Paint containerPaint;
      private float currentElevation;
      private float currentElevationDy;
      private final RectF currentEndBounds;
      private final RectF currentEndBoundsMasked;
      private RectF currentMaskBounds;
      private final RectF currentStartBounds;
      private final RectF currentStartBoundsMasked;
      private final Paint debugPaint;
      private final Path debugPath;
      private final float displayHeight;
      private final float displayWidth;
      private final boolean drawDebugEnabled;
      private final boolean elevationShadowEnabled;
      private final RectF endBounds;
      private final Paint endContainerPaint;
      private final float endElevation;
      private final ShapeAppearanceModel endShapeAppearanceModel;
      private final View endView;
      private final boolean entering;
      private final FadeModeEvaluator fadeModeEvaluator;
      private FadeModeResult fadeModeResult;
      private final FitModeEvaluator fitModeEvaluator;
      private FitModeResult fitModeResult;
      private final MaskEvaluator maskEvaluator;
      private final float motionPathLength;
      private final PathMeasure motionPathMeasure;
      private final float[] motionPathPosition;
      private float progress;
      private final MaterialContainerTransform.ProgressThresholdsGroup progressThresholds;
      private final Paint scrimPaint;
      private final Paint shadowPaint;
      private final RectF startBounds;
      private final Paint startContainerPaint;
      private final float startElevation;
      private final ShapeAppearanceModel startShapeAppearanceModel;
      private final View startView;

      private TransitionDrawable(
         PathMotion var1,
         View var2,
         RectF var3,
         ShapeAppearanceModel var4,
         float var5,
         View var6,
         RectF var7,
         ShapeAppearanceModel var8,
         float var9,
         @ColorInt int var10,
         @ColorInt int var11,
         @ColorInt int var12,
         int var13,
         boolean var14,
         boolean var15,
         FadeModeEvaluator var16,
         FitModeEvaluator var17,
         MaterialContainerTransform.ProgressThresholdsGroup var18,
         boolean var19
      ) {
         Paint var25 = new Paint();
         this.containerPaint = var25;
         Paint var26 = new Paint();
         this.startContainerPaint = var26;
         Paint var23 = new Paint();
         this.endContainerPaint = var23;
         this.shadowPaint = new Paint();
         Paint var21 = new Paint();
         this.scrimPaint = var21;
         this.maskEvaluator = new MaskEvaluator();
         float[] var20 = new float[2];
         this.motionPathPosition = var20;
         MaterialShapeDrawable var24 = new MaterialShapeDrawable();
         this.compatShadowDrawable = var24;
         Paint var22 = new Paint();
         this.debugPaint = var22;
         this.debugPath = new Path();
         this.startView = var2;
         this.startBounds = var3;
         this.startShapeAppearanceModel = var4;
         this.startElevation = var5;
         this.endView = var6;
         this.endBounds = var7;
         this.endShapeAppearanceModel = var8;
         this.endElevation = var9;
         this.entering = var14;
         this.elevationShadowEnabled = var15;
         this.fadeModeEvaluator = var16;
         this.fitModeEvaluator = var17;
         this.progressThresholds = var18;
         this.drawDebugEnabled = var19;
         WindowManager var28 = (WindowManager)var2.getContext().getSystemService("window");
         DisplayMetrics var32 = new DisplayMetrics();
         var28.getDefaultDisplay().getMetrics(var32);
         this.displayWidth = (float)var32.widthPixels;
         this.displayHeight = (float)var32.heightPixels;
         var25.setColor(var10);
         var26.setColor(var11);
         var23.setColor(var12);
         var24.setFillColor(ColorStateList.valueOf(0));
         var24.setShadowCompatibilityMode(2);
         var24.setShadowBitmapDrawingEnable(false);
         var24.setShadowColor(-7829368);
         RectF var29 = new RectF(var3);
         this.currentStartBounds = var29;
         this.currentStartBoundsMasked = new RectF(var29);
         RectF var30 = new RectF(var29);
         this.currentEndBounds = var30;
         this.currentEndBoundsMasked = new RectF(var30);
         PointF var31 = getMotionPathPoint(var3);
         PointF var33 = getMotionPathPoint(var7);
         PathMeasure var27 = new PathMeasure(var1.getPath(var31.x, var31.y, var33.x, var33.y), false);
         this.motionPathMeasure = var27;
         this.motionPathLength = var27.getLength();
         var20[0] = var3.centerX();
         var20[1] = var3.top;
         var21.setStyle(Style.FILL);
         var21.setShader(TransitionUtils.createColorShader(var13));
         var22.setStyle(Style.STROKE);
         var22.setStrokeWidth(10.0F);
         this.updateProgress(0.0F);
      }

      private static float calculateElevationDxMultiplier(RectF var0, float var1) {
         return (var0.centerX() / (var1 / 2.0F) - 1.0F) * 0.3F;
      }

      private static float calculateElevationDyMultiplier(RectF var0, float var1) {
         return var0.centerY() / var1 * 1.5F;
      }

      private void drawDebugCumulativePath(Canvas var1, RectF var2, Path var3, @ColorInt int var4) {
         PointF var5 = getMotionPathPoint(var2);
         if (this.progress == 0.0F) {
            var3.reset();
            var3.moveTo(var5.x, var5.y);
         } else {
            var3.lineTo(var5.x, var5.y);
            this.debugPaint.setColor(var4);
            var1.drawPath(var3, this.debugPaint);
         }
      }

      private void drawDebugRect(Canvas var1, RectF var2, @ColorInt int var3) {
         this.debugPaint.setColor(var3);
         var1.drawRect(var2, this.debugPaint);
      }

      private void drawElevationShadow(Canvas var1) {
         var1.save();
         var1.clipPath(this.maskEvaluator.getPath(), Op.DIFFERENCE);
         if (VERSION.SDK_INT > 28) {
            this.drawElevationShadowWithPaintShadowLayer(var1);
         } else {
            this.drawElevationShadowWithMaterialShapeDrawable(var1);
         }

         var1.restore();
      }

      private void drawElevationShadowWithMaterialShapeDrawable(Canvas var1) {
         MaterialShapeDrawable var2 = this.compatShadowDrawable;
         RectF var3 = this.currentMaskBounds;
         var2.setBounds((int)var3.left, (int)var3.top, (int)var3.right, (int)var3.bottom);
         this.compatShadowDrawable.setElevation(this.currentElevation);
         this.compatShadowDrawable.setShadowVerticalOffset((int)this.currentElevationDy);
         this.compatShadowDrawable.setShapeAppearanceModel(this.maskEvaluator.getCurrentShapeAppearanceModel());
         this.compatShadowDrawable.draw(var1);
      }

      private void drawElevationShadowWithPaintShadowLayer(Canvas var1) {
         ShapeAppearanceModel var3 = this.maskEvaluator.getCurrentShapeAppearanceModel();
         if (var3.isRoundRect(this.currentMaskBounds)) {
            float var2 = var3.getTopLeftCornerSize().getCornerSize(this.currentMaskBounds);
            var1.drawRoundRect(this.currentMaskBounds, var2, var2, this.shadowPaint);
         } else {
            var1.drawPath(this.maskEvaluator.getPath(), this.shadowPaint);
         }
      }

      private void drawEndView(Canvas var1) {
         this.maybeDrawContainerColor(var1, this.endContainerPaint);
         Rect var3 = this.getBounds();
         RectF var2 = this.currentEndBounds;
         TransitionUtils.transform(var1, var3, var2.left, var2.top, this.fitModeResult.endScale, this.fadeModeResult.endAlpha, new CanvasOperation(this) {
            final MaterialContainerTransform.TransitionDrawable this$0;

            {
               this.this$0 = var1;
            }

            public void run(Canvas var1) {
               this.this$0.endView.draw(var1);
            }
         });
      }

      private void drawStartView(Canvas var1) {
         this.maybeDrawContainerColor(var1, this.startContainerPaint);
         Rect var2 = this.getBounds();
         RectF var3 = this.currentStartBounds;
         TransitionUtils.transform(var1, var2, var3.left, var3.top, this.fitModeResult.startScale, this.fadeModeResult.startAlpha, new CanvasOperation(this) {
            final MaterialContainerTransform.TransitionDrawable this$0;

            {
               this.this$0 = var1;
            }

            public void run(Canvas var1) {
               this.this$0.startView.draw(var1);
            }
         });
      }

      private static PointF getMotionPathPoint(RectF var0) {
         return new PointF(var0.centerX(), var0.top);
      }

      private void maybeDrawContainerColor(Canvas var1, Paint var2) {
         if (var2.getColor() != 0 && var2.getAlpha() > 0) {
            var1.drawRect(this.getBounds(), var2);
         }
      }

      private void setProgress(float var1) {
         if (this.progress != var1) {
            this.updateProgress(var1);
         }
      }

      private void updateProgress(float var1) {
         this.progress = var1;
         Paint var9 = this.scrimPaint;
         float var2;
         if (this.entering) {
            var2 = TransitionUtils.lerp(0.0F, 255.0F, var1);
         } else {
            var2 = TransitionUtils.lerp(255.0F, 0.0F, var1);
         }

         float var3;
         label44: {
            var9.setAlpha((int)var2);
            this.motionPathMeasure.getPosTan(this.motionPathLength * var1, this.motionPathPosition, null);
            float[] var31 = this.motionPathPosition;
            float var5 = var31[0];
            float var4 = var31[1];
            float var43;
            int var7 = (var43 = var1 - 1.0F) == 0.0F ? 0 : (var43 < 0.0F ? -1 : 1);
            if (var7 <= 0) {
               var2 = var5;
               var3 = var4;
               if (!(var1 < 0.0F)) {
                  break label44;
               }
            }

            if (var7 > 0) {
               var3 = 0.99F;
               var2 = (var1 - 1.0F) / 0.00999999F;
            } else {
               var3 = 0.01F;
               var2 = var1 / 0.01F * -1.0F;
            }

            this.motionPathMeasure.getPosTan(this.motionPathLength * var3, var31, null);
            float[] var32 = this.motionPathPosition;
            var3 = var32[0];
            float var6 = var32[1];
            var3 = var5 + (var5 - var3) * var2;
            var4 += (var4 - var6) * var2;
            var2 = var3;
            var3 = var4;
         }

         Float var33 = this.progressThresholds.scale.start;
         Preconditions.f(var33);
         float var30 = var33;
         Float var34 = this.progressThresholds.scale.end;
         Preconditions.f(var34);
         float var25 = var34;
         FitModeResult var35 = this.fitModeEvaluator
            .evaluate(var1, var30, var25, this.startBounds.width(), this.startBounds.height(), this.endBounds.width(), this.endBounds.height());
         this.fitModeResult = var35;
         RectF var10 = this.currentStartBounds;
         var25 = var35.currentStartWidth;
         var10.set(var2 - var25 / 2.0F, var3, var25 / 2.0F + var2, var35.currentStartHeight + var3);
         RectF var36 = this.currentEndBounds;
         FitModeResult var42 = this.fitModeResult;
         var25 = var42.currentEndWidth;
         var36.set(var2 - var25 / 2.0F, var3, var2 + var25 / 2.0F, var42.currentEndHeight + var3);
         this.currentStartBoundsMasked.set(this.currentStartBounds);
         this.currentEndBoundsMasked.set(this.currentEndBounds);
         Float var37 = this.progressThresholds.scaleMask.start;
         Preconditions.f(var37);
         var3 = var37;
         Float var38 = this.progressThresholds.scaleMask.end;
         Preconditions.f(var38);
         var2 = var38;
         boolean var8 = this.fitModeEvaluator.shouldMaskStartBounds(this.fitModeResult);
         RectF var39;
         if (var8) {
            var39 = this.currentStartBoundsMasked;
         } else {
            var39 = this.currentEndBoundsMasked;
         }

         var2 = TransitionUtils.lerp(0.0F, 1.0F, var3, var2, var1);
         if (!var8) {
            var2 = 1.0F - var2;
         }

         this.fitModeEvaluator.applyMask(var39, var2, this.fitModeResult);
         this.currentMaskBounds = new RectF(
            Math.min(this.currentStartBoundsMasked.left, this.currentEndBoundsMasked.left),
            Math.min(this.currentStartBoundsMasked.top, this.currentEndBoundsMasked.top),
            Math.max(this.currentStartBoundsMasked.right, this.currentEndBoundsMasked.right),
            Math.max(this.currentStartBoundsMasked.bottom, this.currentEndBoundsMasked.bottom)
         );
         this.maskEvaluator
            .evaluate(
               var1,
               this.startShapeAppearanceModel,
               this.endShapeAppearanceModel,
               this.currentStartBounds,
               this.currentStartBoundsMasked,
               this.currentEndBoundsMasked,
               this.progressThresholds.shapeMask
            );
         this.currentElevation = TransitionUtils.lerp(this.startElevation, this.endElevation, var1);
         var25 = calculateElevationDxMultiplier(this.currentMaskBounds, this.displayWidth);
         var3 = calculateElevationDyMultiplier(this.currentMaskBounds, this.displayHeight);
         var2 = this.currentElevation;
         var25 = (float)((int)(var25 * var2));
         var3 = (float)((int)(var3 * var2));
         this.currentElevationDy = var3;
         this.shadowPaint.setShadowLayer(var2, var25, var3, 754974720);
         Float var40 = this.progressThresholds.fade.start;
         Preconditions.f(var40);
         var3 = var40;
         Float var41 = this.progressThresholds.fade.end;
         Preconditions.f(var41);
         var2 = var41;
         this.fadeModeResult = this.fadeModeEvaluator.evaluate(var1, var3, var2, 0.35F);
         if (this.startContainerPaint.getColor() != 0) {
            this.startContainerPaint.setAlpha(this.fadeModeResult.startAlpha);
         }

         if (this.endContainerPaint.getColor() != 0) {
            this.endContainerPaint.setAlpha(this.fadeModeResult.endAlpha);
         }

         this.invalidateSelf();
      }

      public void draw(@NonNull Canvas var1) {
         if (this.scrimPaint.getAlpha() > 0) {
            var1.drawRect(this.getBounds(), this.scrimPaint);
         }

         int var2;
         if (this.drawDebugEnabled) {
            var2 = var1.save();
         } else {
            var2 = -1;
         }

         if (this.elevationShadowEnabled && this.currentElevation > 0.0F) {
            this.drawElevationShadow(var1);
         }

         this.maskEvaluator.clip(var1);
         this.maybeDrawContainerColor(var1, this.containerPaint);
         if (this.fadeModeResult.endOnTop) {
            this.drawStartView(var1);
            this.drawEndView(var1);
         } else {
            this.drawEndView(var1);
            this.drawStartView(var1);
         }

         if (this.drawDebugEnabled) {
            var1.restoreToCount(var2);
            this.drawDebugCumulativePath(var1, this.currentStartBounds, this.debugPath, -65281);
            this.drawDebugRect(var1, this.currentStartBoundsMasked, -256);
            this.drawDebugRect(var1, this.currentStartBounds, -16711936);
            this.drawDebugRect(var1, this.currentEndBoundsMasked, -16711681);
            this.drawDebugRect(var1, this.currentEndBounds, -16776961);
         }
      }

      public int getOpacity() {
         return -3;
      }

      public void setAlpha(int var1) {
         throw new UnsupportedOperationException("Setting alpha on is not supported");
      }

      public void setColorFilter(@Nullable ColorFilter var1) {
         throw new UnsupportedOperationException("Setting a color filter is not supported");
      }
   }
}
