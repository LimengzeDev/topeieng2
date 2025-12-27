package com.google.android.material.transition.platform;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import android.view.View.MeasureSpec;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import com.google.android.material.R.id;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.Shapeable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

@RequiresApi(21)
public class MaterialContainerTransformSharedElementCallback extends SharedElementCallback {
   @Nullable
   private static WeakReference<View> capturedSharedElement;
   private boolean entering = true;
   @Nullable
   private Rect returnEndBounds;
   @Nullable
   private MaterialContainerTransformSharedElementCallback.ShapeProvider shapeProvider;
   private boolean sharedElementReenterTransitionEnabled;
   private boolean transparentWindowBackgroundEnabled = true;

   public MaterialContainerTransformSharedElementCallback() {
      this.sharedElementReenterTransitionEnabled = false;
      this.shapeProvider = new MaterialContainerTransformSharedElementCallback.ShapeableViewShapeProvider();
   }

   private static void removeWindowBackground(Window var0) {
      var0.getDecorView().getBackground().mutate().setColorFilter(BlendModeColorFilterCompat.a(0, BlendModeCompat.CLEAR));
   }

   private static void restoreWindowBackground(Window var0) {
      var0.getDecorView().getBackground().mutate().clearColorFilter();
   }

   private void setUpEnterTransform(Window var1) {
      Transition var2 = var1.getSharedElementEnterTransition();
      if (var2 instanceof MaterialContainerTransform) {
         MaterialContainerTransform var3 = (MaterialContainerTransform)var2;
         if (!this.sharedElementReenterTransitionEnabled) {
            var1.setSharedElementReenterTransition(null);
         }

         if (this.transparentWindowBackgroundEnabled) {
            updateBackgroundFadeDuration(var1, var3);
            var3.addListener(new TransitionListenerAdapter(this, var1) {
               final MaterialContainerTransformSharedElementCallback this$0;
               final Window val$window;

               {
                  this.this$0 = var1;
                  this.val$window = var2;
               }

               @Override
               public void onTransitionEnd(Transition var1) {
                  MaterialContainerTransformSharedElementCallback.restoreWindowBackground(this.val$window);
               }

               @Override
               public void onTransitionStart(Transition var1) {
                  MaterialContainerTransformSharedElementCallback.removeWindowBackground(this.val$window);
               }
            });
         }
      }
   }

   private void setUpReturnTransform(Activity var1, Window var2) {
      Transition var3 = var2.getSharedElementReturnTransition();
      if (var3 instanceof MaterialContainerTransform) {
         MaterialContainerTransform var4 = (MaterialContainerTransform)var3;
         var4.setHoldAtEndEnabled(true);
         var4.addListener(new TransitionListenerAdapter(this, var1) {
            final MaterialContainerTransformSharedElementCallback this$0;
            final Activity val$activity;

            {
               this.this$0 = var1;
               this.val$activity = var2;
            }

            @Override
            public void onTransitionEnd(Transition var1) {
               if (MaterialContainerTransformSharedElementCallback.capturedSharedElement != null) {
                  View var2 = MaterialContainerTransformSharedElementCallback.capturedSharedElement.get();
                  if (var2 != null) {
                     var2.setAlpha(1.0F);
                     MaterialContainerTransformSharedElementCallback.capturedSharedElement = null;
                  }
               }

               this.val$activity.finish();
               this.val$activity.overridePendingTransition(0, 0);
            }
         });
         if (this.transparentWindowBackgroundEnabled) {
            updateBackgroundFadeDuration(var2, var4);
            var4.addListener(new TransitionListenerAdapter(this, var2) {
               final MaterialContainerTransformSharedElementCallback this$0;
               final Window val$window;

               {
                  this.this$0 = var1;
                  this.val$window = var2;
               }

               @Override
               public void onTransitionStart(Transition var1) {
                  MaterialContainerTransformSharedElementCallback.removeWindowBackground(this.val$window);
               }
            });
         }
      }
   }

   private static void updateBackgroundFadeDuration(Window var0, MaterialContainerTransform var1) {
      if (var1.getDuration() >= 0L) {
         var0.setTransitionBackgroundFadeDuration(var1.getDuration());
      }
   }

   @Nullable
   public MaterialContainerTransformSharedElementCallback.ShapeProvider getShapeProvider() {
      return this.shapeProvider;
   }

   public boolean isSharedElementReenterTransitionEnabled() {
      return this.sharedElementReenterTransitionEnabled;
   }

   public boolean isTransparentWindowBackgroundEnabled() {
      return this.transparentWindowBackgroundEnabled;
   }

   @Nullable
   public Parcelable onCaptureSharedElementSnapshot(@NonNull View var1, @NonNull Matrix var2, @NonNull RectF var3) {
      capturedSharedElement = new WeakReference<>(var1);
      return super.onCaptureSharedElementSnapshot(var1, var2, var3);
   }

   @Nullable
   public View onCreateSnapshotView(@NonNull Context var1, @Nullable Parcelable var2) {
      View var3 = super.onCreateSnapshotView(var1, var2);
      if (var3 != null) {
         WeakReference var4 = capturedSharedElement;
         if (var4 != null && this.shapeProvider != null) {
            View var5 = (View)var4.get();
            if (var5 != null) {
               ShapeAppearanceModel var6 = this.shapeProvider.provideShape(var5);
               if (var6 != null) {
                  var3.setTag(id.mtrl_motion_snapshot_view, var6);
               }
            }
         }
      }

      return var3;
   }

   public void onMapSharedElements(@NonNull List<String> var1, @NonNull Map<String, View> var2) {
      if (!var1.isEmpty() && !var2.isEmpty()) {
         View var3 = (View)var2.get(var1.get(0));
         if (var3 != null) {
            Activity var4 = ContextUtils.getActivity(var3.getContext());
            if (var4 != null) {
               Window var5 = var4.getWindow();
               if (this.entering) {
                  this.setUpEnterTransform(var5);
               } else {
                  this.setUpReturnTransform(var4, var5);
               }
            }
         }
      }
   }

   public void onSharedElementEnd(@NonNull List<String> var1, @NonNull List<View> var2, @NonNull List<View> var3) {
      if (!var2.isEmpty()) {
         View var5 = (View)var2.get(0);
         int var4 = id.mtrl_motion_snapshot_view;
         if (var5.getTag(var4) instanceof View) {
            ((View)var2.get(0)).setTag(var4, null);
         }
      }

      if (!this.entering && !var2.isEmpty()) {
         this.returnEndBounds = TransitionUtils.getRelativeBoundsRect((View)var2.get(0));
      }

      this.entering = false;
   }

   public void onSharedElementStart(@NonNull List<String> var1, @NonNull List<View> var2, @NonNull List<View> var3) {
      if (!var2.isEmpty() && !var3.isEmpty()) {
         ((View)var2.get(0)).setTag(id.mtrl_motion_snapshot_view, var3.get(0));
      }

      if (!this.entering && !var2.isEmpty() && this.returnEndBounds != null) {
         View var5 = (View)var2.get(0);
         var5.measure(
            MeasureSpec.makeMeasureSpec(this.returnEndBounds.width(), 1073741824), MeasureSpec.makeMeasureSpec(this.returnEndBounds.height(), 1073741824)
         );
         Rect var4 = this.returnEndBounds;
         var5.layout(var4.left, var4.top, var4.right, var4.bottom);
      }
   }

   public void setShapeProvider(@Nullable MaterialContainerTransformSharedElementCallback.ShapeProvider var1) {
      this.shapeProvider = var1;
   }

   public void setSharedElementReenterTransitionEnabled(boolean var1) {
      this.sharedElementReenterTransitionEnabled = var1;
   }

   public void setTransparentWindowBackgroundEnabled(boolean var1) {
      this.transparentWindowBackgroundEnabled = var1;
   }

   public interface ShapeProvider {
      @Nullable
      ShapeAppearanceModel provideShape(@NonNull View var1);
   }

   public static class ShapeableViewShapeProvider implements MaterialContainerTransformSharedElementCallback.ShapeProvider {
      @Nullable
      @Override
      public ShapeAppearanceModel provideShape(@NonNull View var1) {
         ShapeAppearanceModel var2;
         if (var1 instanceof Shapeable) {
            var2 = ((Shapeable)var1).getShapeAppearanceModel();
         } else {
            var2 = null;
         }

         return var2;
      }
   }
}
