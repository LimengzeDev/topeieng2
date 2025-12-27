package com.tpln.player.ali.view.gesture;

import android.content.Context;
import android.view.GestureDetector;
import android.view.View;
import android.view.GestureDetector.OnGestureListener;

public class GestureControl {
   private static final String TAG = "GestureControl";
   private boolean isGestureEnable;
   private boolean isInHorizenalGesture;
   private boolean isInLeftGesture;
   private boolean isInRightGesture;
   public Context mContext;
   private GestureDetector mGestureDetector;
   private GestureView.GestureListener mGestureListener;
   private View mGesturebleView;
   private boolean mIsMultiWindow;
   private final OnGestureListener mOnGestureListener;
   private View mView;

   public GestureControl(Context var1, View var2) {
   }

   private void init() {
   }

   void enableGesture(boolean var1) {
   }

   public void setMultiWindow(boolean var1) {
   }

   void setOnGestureControlListener(GestureView.GestureListener var1) {
   }

   public void setView(View var1) {
   }
}
