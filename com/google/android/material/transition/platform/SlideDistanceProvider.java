package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.view.ViewCompat;
import com.google.android.material.R.dimen;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public final class SlideDistanceProvider implements VisibilityAnimatorProvider {
   private static final int DEFAULT_DISTANCE = -1;
   @Px
   private int slideDistance = -1;
   private int slideEdge;

   public SlideDistanceProvider(int var1) {
      this.slideEdge = var1;
   }

   private static Animator createTranslationAppearAnimator(View var0, View var1, int var2, @Px int var3) {
      float var5 = var1.getTranslationX();
      float var4 = var1.getTranslationY();
      if (var2 != 3) {
         if (var2 != 5) {
            if (var2 != 48) {
               if (var2 != 80) {
                  if (var2 != 8388611) {
                     if (var2 == 8388613) {
                        if (isRtl(var0)) {
                           var4 = var5 - (float)var3;
                        } else {
                           var4 = (float)var3 + var5;
                        }

                        return createTranslationXAnimator(var1, var4, var5, var5);
                     } else {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("Invalid slide direction: ");
                        var6.append(var2);
                        throw new IllegalArgumentException(var6.toString());
                     }
                  } else {
                     if (isRtl(var0)) {
                        var4 = (float)var3 + var5;
                     } else {
                        var4 = var5 - (float)var3;
                     }

                     return createTranslationXAnimator(var1, var4, var5, var5);
                  }
               } else {
                  return createTranslationYAnimator(var1, (float)var3 + var4, var4, var4);
               }
            } else {
               return createTranslationYAnimator(var1, var4 - (float)var3, var4, var4);
            }
         } else {
            return createTranslationXAnimator(var1, var5 - (float)var3, var5, var5);
         }
      } else {
         return createTranslationXAnimator(var1, (float)var3 + var5, var5, var5);
      }
   }

   private static Animator createTranslationDisappearAnimator(View var0, View var1, int var2, @Px int var3) {
      float var5 = var1.getTranslationX();
      float var4 = var1.getTranslationY();
      if (var2 != 3) {
         if (var2 != 5) {
            if (var2 != 48) {
               if (var2 != 80) {
                  if (var2 != 8388611) {
                     if (var2 == 8388613) {
                        if (isRtl(var0)) {
                           var4 = (float)var3 + var5;
                        } else {
                           var4 = var5 - (float)var3;
                        }

                        return createTranslationXAnimator(var1, var5, var4, var5);
                     } else {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("Invalid slide direction: ");
                        var6.append(var2);
                        throw new IllegalArgumentException(var6.toString());
                     }
                  } else {
                     if (isRtl(var0)) {
                        var4 = var5 - (float)var3;
                     } else {
                        var4 = (float)var3 + var5;
                     }

                     return createTranslationXAnimator(var1, var5, var4, var5);
                  }
               } else {
                  return createTranslationYAnimator(var1, var4, var4 - (float)var3, var4);
               }
            } else {
               return createTranslationYAnimator(var1, var4, (float)var3 + var4, var4);
            }
         } else {
            return createTranslationXAnimator(var1, var5, (float)var3 + var5, var5);
         }
      } else {
         return createTranslationXAnimator(var1, var5, var5 - (float)var3, var5);
      }
   }

   private static Animator createTranslationXAnimator(View var0, float var1, float var2, float var3) {
      ObjectAnimator var4 = ObjectAnimator.ofPropertyValuesHolder(
         var0, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{var1, var2})}
      );
      var4.addListener(new AnimatorListenerAdapter(var0, var3) {
         final float val$originalTranslation;
         final View val$view;

         {
            this.val$view = var1;
            this.val$originalTranslation = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.val$view.setTranslationX(this.val$originalTranslation);
         }
      });
      return var4;
   }

   private static Animator createTranslationYAnimator(View var0, float var1, float var2, float var3) {
      ObjectAnimator var4 = ObjectAnimator.ofPropertyValuesHolder(
         var0, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{var1, var2})}
      );
      var4.addListener(new AnimatorListenerAdapter(var0, var3) {
         final float val$originalTranslation;
         final View val$view;

         {
            this.val$view = var1;
            this.val$originalTranslation = var2;
         }

         public void onAnimationEnd(Animator var1) {
            this.val$view.setTranslationY(this.val$originalTranslation);
         }
      });
      return var4;
   }

   private int getSlideDistanceOrDefault(Context var1) {
      int var2 = this.slideDistance;
      return var2 != -1 ? var2 : var1.getResources().getDimensionPixelSize(dimen.mtrl_transition_shared_axis_slide_distance);
   }

   private static boolean isRtl(View var0) {
      int var1 = ViewCompat.C(var0);
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   @Nullable
   public Animator createAppear(@NonNull ViewGroup var1, @NonNull View var2) {
      return createTranslationAppearAnimator(var1, var2, this.slideEdge, this.getSlideDistanceOrDefault(var2.getContext()));
   }

   @Nullable
   public Animator createDisappear(@NonNull ViewGroup var1, @NonNull View var2) {
      return createTranslationDisappearAnimator(var1, var2, this.slideEdge, this.getSlideDistanceOrDefault(var2.getContext()));
   }

   @Px
   public int getSlideDistance() {
      return this.slideDistance;
   }

   public int getSlideEdge() {
      return this.slideEdge;
   }

   public void setSlideDistance(@Px int var1) {
      if (var1 >= 0) {
         this.slideDistance = var1;
      } else {
         throw new IllegalArgumentException(
            "Slide distance must be positive. If attempting to reverse the direction of the slide, use setSlideEdge(int) instead."
         );
      }
   }

   public void setSlideEdge(int var1) {
      this.slideEdge = var1;
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface GravityFlag {
   }
}
