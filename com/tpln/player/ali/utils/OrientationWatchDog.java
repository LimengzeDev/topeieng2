package com.tpln.player.ali.utils;

import android.content.Context;
import android.view.OrientationEventListener;

public class OrientationWatchDog {
   private static final String TAG = "OrientationWatchDog";
   private Context mContext;
   private OrientationEventListener mLandOrientationListener;
   private OrientationWatchDog.Orientation mLastOrientation;
   private OrientationWatchDog.OnOrientationListener mOrientationListener;

   public OrientationWatchDog(Context var1) {
   }

   public void destroy() {
   }

   public void setOnOrientationListener(OrientationWatchDog.OnOrientationListener var1) {
   }

   public void startWatch() {
   }

   public void stopWatch() {
   }

   public interface OnOrientationListener {
      void changedToLandForwardScape(boolean var1);

      void changedToLandReverseScape(boolean var1);

      void changedToPortrait(boolean var1);
   }

   private static enum Orientation {
      Land_Forward,
      Land_Reverse,
      Port;
      private static final OrientationWatchDog.Orientation[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         OrientationWatchDog.Orientation var2 = new OrientationWatchDog.Orientation();
         Port = var2;
         OrientationWatchDog.Orientation var0 = new OrientationWatchDog.Orientation();
         Land_Forward = var0;
         OrientationWatchDog.Orientation var1 = new OrientationWatchDog.Orientation();
         Land_Reverse = var1;
         $VALUES = new OrientationWatchDog.Orientation[]{var2, var0, var1};
      }
   }
}
