package com.tpln.player.ali.view.speed;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.animation.Animation;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;
import com.tpln.player.ali.utils.AliyunScreenMode;

public class SpeedView extends RelativeLayout implements ITheme {
   private static final String TAG = SpeedView.class.getSimpleName();
   private boolean animEnd;
   private Animation hideAnim;
   private OnClickListener mClickListener;
   private View mMainSpeedView;
   private RadioButton mNormalBtn;
   private SpeedView.OnSpeedClickListener mOnSpeedClickListener;
   private RadioButton mOneHalfTimeBtn;
   private RadioButton mOneQrtTimeBtn;
   private AliyunScreenMode mScreenMode;
   private boolean mSpeedChanged;
   private int mSpeedDrawable;
   private int mSpeedTextColor;
   private TextView mSpeedTip;
   private SpeedValue mSpeedValue;
   private RadioButton mTwoTimeBtn;
   private Animation showAnim;

   public SpeedView(Context var1) {
   }

   public SpeedView(Context var1, @Nullable AttributeSet var2) {
   }

   public SpeedView(Context var1, @Nullable AttributeSet var2, int var3) {
   }

   private void hide() {
   }

   private void init() {
   }

   private void setRadioButtonTheme(RadioButton var1) {
   }

   private void updateBtnTheme() {
   }

   private void updateSpeedCheck() {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return false;
   }

   public void setOnSpeedClickListener(SpeedView.OnSpeedClickListener var1) {
   }

   public void setScreenMode(AliyunScreenMode var1) {
   }

   public void setSpeed(SpeedValue var1) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public void show(AliyunScreenMode var1) {
   }

   private class MyLayoutListener implements OnGlobalLayoutListener {
      private AliyunScreenMode lastLayoutMode;
      final SpeedView this$0;

      private MyLayoutListener(SpeedView var1) {
      }

      public void onGlobalLayout() {
      }
   }

   public interface OnSpeedClickListener {
      void onHide();

      void onSpeedClick(SpeedValue var1);
   }
}
