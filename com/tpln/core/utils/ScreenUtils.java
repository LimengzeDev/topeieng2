package com.tpln.core.utils

import android.annotation.SuppressLint
import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.Point
import android.graphics.Rect
import android.view.Display
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.view.WindowManager.LayoutParams
import kotlin.jvm.internal.Intrinsics

object ScreenUtils private constructor() {
   @JvmStatic
   public ScreenUtils INSTANCE = new ScreenUtils();

   private final val density: Float by LazyKt.b(<unrepresentable>.INSTANCE)
      private final get() {
         return (density$delegate.getValue() as java.lang.Number).floatValue();
      }

   public final val densityDpi: Any by LazyKt.b(<unrepresentable>.INSTANCE)
      public final get() {
         return densityDpi$delegate.getValue();
      }

   public final val height: Int by LazyKt.b(<unrepresentable>.INSTANCE)
      public final get() {
         return (height$delegate.getValue() as java.lang.Number).intValue();
      }

   public final val width: Int by LazyKt.b(<unrepresentable>.INSTANCE)
      public final get() {
         return (width$delegate.getValue() as java.lang.Number).intValue();
      }



   @JvmStatic
   public fun dp2px(dpValue: Float): Int {
      return (int)(var0 * INSTANCE.getDensity() + 0.5F);
   }

   @JvmStatic
   public fun getScreenHeight(): Int {
      return getHeight();
   }

   @JvmStatic
   public fun getScreenWidth(): Int {
      return getWidth();
   }

   @SuppressLint(["InternalInsetResource"])
   @JvmOverloads
   @JvmStatic
   fun getStatusHeight(): Int {
      return getStatusHeight$default(null, 1, null);
   }

   @SuppressLint(["InternalInsetResource"])
   @JvmOverloads
   @JvmStatic
   public fun getStatusHeight(context: Context?): Int {
      var var10000: Exception;
      label54: {
         label55: {
            if (var0 != null) {
               var var4: Resources;
               try {
                  var4 = var0.getResources();
               } catch (Exception var9) {
                  var10000 = var9;
                  break label54;
               }

               var10 = var4;
               if (var4 != null) {
                  break label55;
               }
            }

            try {
               var11 = AppManagerKt.getApplication();
            } catch (Exception var8) {
               var10000 = var8;
               break label54;
            }

            if (var11 != null) {
               try {
                  var10 = var11.getResources();
               } catch (Exception var7) {
                  var10000 = var7;
                  break label54;
               }
            } else {
               var10 = null;
            }
         }

         if (var10 == null) {
            return -1;
         }

         var var3: Int;
         try {
            var3 = var10.getIdentifier("status_bar_height", "dimen", "android");
         } catch (Exception var6) {
            var10000 = var6;
            break label54;
         }

         if (var3 <= 0) {
            return -1;
         }

         try {
            return var10.getDimensionPixelSize(var3);
         } catch (Exception var5) {
            var10000 = var5;
         }
      }

      var10000.printStackTrace();
      return -1;
   }

   @JvmStatic
   public fun px2dp(pxValue: Float): Int {
      return (int)(var0 / INSTANCE.getDensity() + 0.5F);
   }

   @JvmStatic
   public fun snapShotWithStatusBar(activity: Activity): Bitmap? {
      Intrinsics.g(var0, "activity");
      var var1: View = var0.getWindow().getDecorView();
      Intrinsics.f(var1, "activity.window.decorView");
      var1.setDrawingCacheEnabled(true);
      var1.buildDrawingCache();
      var var2: Bitmap = Bitmap.createBitmap(var1.getDrawingCache(), 0, 0, getWidth(), getHeight());
      var1.destroyDrawingCache();
      return var2;
   }

   @JvmStatic
   public fun snapShotWithoutStatusBar(activity: Activity): Bitmap? {
      Intrinsics.g(var0, "activity");
      var var2: View = var0.getWindow().getDecorView();
      Intrinsics.f(var2, "activity.window.decorView");
      var2.setDrawingCacheEnabled(true);
      var2.buildDrawingCache();
      var var3: Bitmap = var2.getDrawingCache();
      var var4: Rect = new Rect();
      var0.getWindow().getDecorView().getWindowVisibleDisplayFrame(var4);
      var var1: Int = var4.top;
      var var5: Bitmap = Bitmap.createBitmap(var3, 0, var4.top, getWidth(), getHeight() - var1);
      var2.destroyDrawingCache();
      return var5;
   }

   public fun fullscreenWithoutNav(window: Window?) {
      if (var1 != null) {
         var1.addFlags(67108864);
         var1.addFlags(134217728);
         var var2: LayoutParams = var1.getAttributes();
         Intrinsics.f(var2, "window.attributes");
         var2.systemUiVisibility = 4871;
         var1.setAttributes(var2);
      }
   }

   public fun getFullScreenHeight(): Int {
      var var1: Application = AppManagerKt.getApplication();
      var var3: Any;
      if (var1 != null) {
         var3 = var1.getSystemService("window");
      } else {
         var3 = null;
      }

      var var2: WindowManager = var3 as WindowManager;
      var3 = new Point();
      if (var2 != null) {
         var var5: Display = var2.getDefaultDisplay();
         if (var5 != null) {
            var5.getRealSize((Point)var3);
         }
      }

      return ((Point)var3).y;
   }

   public fun getFullScreenWidth(): Int {
      var var1: Application = AppManagerKt.getApplication();
      var var3: Any;
      if (var1 != null) {
         var3 = var1.getSystemService("window");
      } else {
         var3 = null;
      }

      var var2: WindowManager = var3 as WindowManager;
      var3 = new Point();
      if (var2 != null) {
         var var5: Display = var2.getDefaultDisplay();
         if (var5 != null) {
            var5.getRealSize((Point)var3);
         }
      }

      return ((Point)var3).x;
   }

   @SuppressLint(["InternalInsetResource"])
   public fun getNavigationBarHeight(context: Context?): Int {
      var var10000: Exception;
      label54: {
         label55: {
            if (var1 != null) {
               var var5: Resources;
               try {
                  var5 = var1.getResources();
               } catch (Exception var10) {
                  var10000 = var10;
                  break label54;
               }

               var11 = var5;
               if (var5 != null) {
                  break label55;
               }
            }

            try {
               var12 = AppManagerKt.getApplication();
            } catch (Exception var9) {
               var10000 = var9;
               break label54;
            }

            if (var12 != null) {
               try {
                  var11 = var12.getResources();
               } catch (Exception var8) {
                  var10000 = var8;
                  break label54;
               }
            } else {
               var11 = null;
            }
         }

         if (var11 == null) {
            return -1;
         }

         var var4: Int;
         try {
            var4 = var11.getIdentifier("navigation_bar_height", "dimen", "android");
         } catch (Exception var7) {
            var10000 = var7;
            break label54;
         }

         if (var4 <= 0) {
            return -1;
         }

         try {
            return var11.getDimensionPixelSize(var4);
         } catch (Exception var6) {
            var10000 = var6;
         }
      }

      var10000.printStackTrace();
      return -1;
   }

   public fun isInLeft(xPos: Int): Boolean {
      var var2: Boolean;
      if (var1 < getWidth() / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun isInRight(xPos: Int): Boolean {
      var var2: Boolean;
      if (var1 > getWidth() / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
