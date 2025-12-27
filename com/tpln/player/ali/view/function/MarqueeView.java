package com.tpln.player.ali.view.function;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tpln.player.ali.utils.AliyunScreenMode;
import java.lang.ref.WeakReference;

public class MarqueeView extends FrameLayout {
   private static final int PAUSE = 2;
   private static final int START = 1;
   private static final int STOP = 3;
   private boolean isAnimStart;
   private boolean isStart;
   private TextView mContentTextView;
   private Context mContext;
   private int mCurrentState;
   private String mFlipText;
   private int mInterval;
   private MarqueeView.MarQueeHandler mMarQueeHandler;
   private RelativeLayout mMarqueeRootRelativeLayout;
   private AliyunScreenMode mScreenMode;
   private int mTextColor;
   private int mTextSize;
   private ObjectAnimator objectAnimator;
   private View view;

   public MarqueeView(Context var1) {
   }

   public MarqueeView(Context var1, AttributeSet var2) {
   }

   private void init(Context var1) {
   }

   private void initHandler() {
   }

   private void initView() {
   }

   public void createAnimation() {
   }

   public boolean isStart() {
      return false;
   }

   public void pause() {
   }

   public void setInterval(int var1) {
   }

   public void setScreenMode(AliyunScreenMode var1) {
   }

   public void setText(String var1) {
   }

   public void setTextColor(int var1) {
   }

   public void setTextSize(int var1) {
   }

   public void startFlip() {
   }

   public void stopFlip() {
   }

   private static class MarQueeHandler extends Handler {
      private WeakReference<MarqueeView> weakReference;

      public MarQueeHandler(MarqueeView var1) {
      }

      public void handleMessage(Message var1) {
      }
   }

   public static enum MarqueeRegion {
      BOTTOM,
      MIDDLE,
      TOP;
      private static final MarqueeView.MarqueeRegion[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MarqueeView.MarqueeRegion var1 = new MarqueeView.MarqueeRegion();
         TOP = var1;
         MarqueeView.MarqueeRegion var0 = new MarqueeView.MarqueeRegion();
         MIDDLE = var0;
         MarqueeView.MarqueeRegion var2 = new MarqueeView.MarqueeRegion();
         BOTTOM = var2;
         $VALUES = new MarqueeView.MarqueeRegion[]{var1, var0, var2};
      }
   }
}
