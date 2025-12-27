package com.tpln.deepread.utilsremote

import android.app.Activity
import android.content.Context

class ScreenUtil(context: Context) {
   @JvmStatic
   public ScreenUtil.Companion Companion = new ScreenUtil.Companion(null);

   public final var mDensity: Float
      internal set
   public final var mHeight: Int
      internal set
   public final var mWidth: Int
      internal set


   public fun getDefaultScreenInfos(context: Context) {
   }

   companion object Companion private constructor() {
      public final val statusHeight: Int
         public final get() {
            return 0;
         }



      public fun getHeight(activity: Activity): Int {
         return 0;
      }

      public fun getScreenHeight(context: Context): Int {
         return 0;
      }

      public fun getScreenWidth(context: Context): Int {
         return 0;
      }

      public fun getWidth(activity: Activity): Int {
         return 0;
      }

      public fun isInLeft(activity: Activity, xPos: Int): Boolean {
         return false;
      }

      public fun isInRight(activity: Activity, xPos: Int): Boolean {
         return false;
      }

      public fun setFullScreen(context: Activity?) {
      }
   }
}
