package com.luck.picture.lib;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.SeekBar;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

@Deprecated
public class PicturePlayAudioActivity extends PictureBaseActivity implements OnClickListener {
   private String audio_path;
   private boolean isPlayAudio;
   private MediaPlayer mediaPlayer;
   private SeekBar musicSeekBar;
   public Runnable runnable;
   private TextView tv_PlayPause;
   private TextView tv_musicStatus;
   private TextView tv_musicTime;
   private TextView tv_musicTotal;

   static {
      C.i(167772165);
   }

   private void initPlayer(String var1) {
   }

   private void playAudio() {
   }

   public int getResourceId() {
      return 0;
   }

   protected void initWidgets() {
   }

   public void onBackPressed() {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
   }

   protected native void onCreate(Bundle var1);

   protected void onDestroy() {
   }

   public void playOrPause() {
   }

   public void stop(String var1) {
   }
}
