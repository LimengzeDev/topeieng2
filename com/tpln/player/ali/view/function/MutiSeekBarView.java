package com.tpln.player.ali.view.function;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;

public class MutiSeekBarView extends AppCompatSeekBar {
   private int mAdvNumber;
   private MutiSeekBarView.AdvPosition mAdvPosition;
   private int mAdvSeekColor;
   private long mAdvTime;
   private int mAdvWidth;
   private int mPaddingLeft;
   private int mPaddingRight;
   private Paint mPaint;
   private int mPaintStrokeWidth;
   private int mPointY;
   private int mSourceSeekColor;
   private long mSourceTime;
   private int mSourceWidth;
   private long mTotalTime;
   private int mViewWidth;

   public MutiSeekBarView(Context var1) {
   }

   public MutiSeekBarView(Context var1, @Nullable AttributeSet var2) {
   }

   public MutiSeekBarView(Context var1, @Nullable AttributeSet var2, int var3) {
   }

   private boolean betweenMiddleAndEnd(int var1) {
      return false;
   }

   private boolean betweenStartAndMiddle(int var1) {
      return false;
   }

   private void calculateScale() {
   }

   private long calculateTotal() {
      return 0L;
   }

   private void drawAdvLine(int var1, int var2, Canvas var3) {
   }

   private void drawSourceLine(int var1, int var2, Canvas var3) {
   }

   private boolean inVideoPositionBeforeMiddle(int var1) {
      return false;
   }

   private void init() {
   }

   private boolean isVideoPositionInEnd(long var1) {
      return false;
   }

   private boolean isVideoPositionInMiddle(long var1) {
      return false;
   }

   private boolean isVideoPositionInStart(long var1) {
      return false;
   }

   public void calculateWidth() {
   }

   public AdvVideoView.IntentPlayVideo getIntentPlayVideo(int var1, int var2) {
      return null;
   }

   protected void onDraw(Canvas var1) {
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
   }

   public void setAdvSeekColor(int var1) {
   }

   public void setCurrentProgress(int var1) {
   }

   public void setSourceSeekColor(int var1) {
   }

   public void setTime(long var1, long var3, MutiSeekBarView.AdvPosition var5) {
   }

   public long startPlayPosition(long var1) {
      return 0L;
   }

   public static enum AdvPosition {
      ALL,
      MIDDLE_END,
      ONLY_END,
      ONLY_MIDDLE,
      ONLY_START,
      START_END,
      START_MIDDLE;
      private static final MutiSeekBarView.AdvPosition[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MutiSeekBarView.AdvPosition var6 = new MutiSeekBarView.AdvPosition(0);
         ONLY_START = var6;
         MutiSeekBarView.AdvPosition var0 = new MutiSeekBarView.AdvPosition(1);
         ONLY_MIDDLE = var0;
         MutiSeekBarView.AdvPosition var1 = new MutiSeekBarView.AdvPosition(2);
         ONLY_END = var1;
         MutiSeekBarView.AdvPosition var5 = new MutiSeekBarView.AdvPosition(3);
         START_END = var5;
         MutiSeekBarView.AdvPosition var2 = new MutiSeekBarView.AdvPosition(4);
         START_MIDDLE = var2;
         MutiSeekBarView.AdvPosition var4 = new MutiSeekBarView.AdvPosition(5);
         MIDDLE_END = var4;
         MutiSeekBarView.AdvPosition var3 = new MutiSeekBarView.AdvPosition(6);
         ALL = var3;
         $VALUES = new MutiSeekBarView.AdvPosition[]{var6, var0, var1, var5, var2, var4, var3};
      }

      private AdvPosition(int var3) {
      }
   }
}
