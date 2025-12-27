package com.tpln.player.ali.view.gesture;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.tpln.player.ali.utils.AliyunScreenMode;
import com.tpln.player.ali.view.interfaces.ViewAction;

public class GestureView extends View implements ViewAction {
   private static final String TAG = GestureView.class.getSimpleName();
   protected GestureControl mGestureControl;
   private ViewAction.HideType mHideType;
   private boolean mIsFullScreenLocked;
   private boolean mIsInMultiWindow;
   private boolean mIsOnlyCanClick;
   private boolean mIsVerticalDistanceEnable;
   private GestureView.GestureListener mOutGestureListener;

   public GestureView(Context var1) {
   }

   public GestureView(Context var1, AttributeSet var2) {
   }

   public GestureView(Context var1, AttributeSet var2, int var3) {
   }

   private void init() {
   }

   @Override
   public void hide(ViewAction.HideType var1) {
   }

   @Override
   public void reset() {
   }

   public void setHideType(ViewAction.HideType var1) {
   }

   public void setMultiWindow(boolean var1) {
   }

   public void setOnGestureListener(GestureView.GestureListener var1) {
   }

   public void setScreenLockStatus(boolean var1) {
   }

   @Override
   public void setScreenModeStatus(AliyunScreenMode var1) {
   }

   public void setScreenOnlyCanClick(boolean var1) {
   }

   public void setVerticalDistanceEnable(boolean var1) {
   }

   @Override
   public void show() {
   }

   public interface GestureListener {
      void onDoubleTap();

      void onGestureEnd();

      void onHorizontalDistance(float var1, float var2);

      void onLeftVerticalDistance(float var1, float var2);

      void onRightVerticalDistance(float var1, float var2);

      void onSingleTap();
   }
}
