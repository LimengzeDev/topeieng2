package com.tpln.player.ali.view.guide;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;
import com.tpln.player.ali.utils.AliyunScreenMode;

public class GuideView extends LinearLayout implements ITheme {
   private boolean isHideGuideView;
   private TextView mBrightText;
   private TextView mProgressText;
   private TextView mVolumeText;

   public GuideView(Context var1) {
   }

   public GuideView(Context var1, @Nullable AttributeSet var2) {
   }

   public GuideView(Context var1, @Nullable AttributeSet var2, int var3) {
   }

   private void init() {
   }

   public void hide() {
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return false;
   }

   public void setHideGuideView(boolean var1) {
   }

   public void setScreenMode(AliyunScreenMode var1) {
   }

   @Override
   public void setTheme(Theme var1) {
   }
}
