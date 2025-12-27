package com.tpln.player.ali.view.gesture;

import android.app.Activity;
import android.view.View;
import com.tpln.player.ali.utils.AliyunScreenMode;
import com.tpln.player.ali.view.gesturedialog.BrightnessDialog;
import com.tpln.player.ali.view.gesturedialog.SeekDialog;
import com.tpln.player.ali.view.gesturedialog.VolumeDialog;

public class GestureDialogManager {
   private Activity mActivity;
   private BrightnessDialog mBrightnessDialog;
   private AliyunScreenMode mCurrentScreenMode;
   private SeekDialog mSeekDialog;
   private VolumeDialog mVolumeDialog;

   public GestureDialogManager(Activity var1) {
   }

   public void dismissBrightnessDialog() {
   }

   public int dismissSeekDialog() {
      return 0;
   }

   public void dismissVolumeDialog() {
   }

   public void initDialog(Activity var1, float var2) {
   }

   public boolean isVolumeDialogIsShow() {
      return false;
   }

   public void setCurrentScreenMode(AliyunScreenMode var1) {
   }

   public void showBrightnessDialog(View var1, int var2) {
   }

   public void showSeekDialog(View var1, int var2) {
   }

   public void showVolumeDialog(View var1, float var2) {
   }

   public int updateBrightnessDialog(int var1) {
      return 0;
   }

   public void updateSeekDialog(long var1, long var3, long var5) {
   }

   public float updateVolumeDialog(int var1) {
      return 0.0F;
   }
}
