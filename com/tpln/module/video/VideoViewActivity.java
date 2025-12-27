package com.tpln.module.video

import android.annotation.SuppressLint
import android.content.res.Configuration
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Message
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.View.OnClickListener
import android.view.View.OnTouchListener
import android.view.WindowManager.LayoutParams
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.animation.Animation.AnimationListener
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.SeekBar
import android.widget.TextView
import android.widget.SeekBar.OnSeekBarChangeListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.ScreenUtils
import com.tpln.crossprocess.EyeAidlService
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.anim
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.databinding.VvMainBinding
import com.tpln.sensors.SensorUtilsKt
import com.tpln.view.widget.video.FullScreenVideoView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.HashMap
import java.util.Objects
import java.util.Timer
import java.util.TimerTask
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Route(name = "一般类型的视频播放页面", path = "/video/play_general")
class VideoViewActivity : StateLessActivity<VvMainBinding>, OnClickListener {
   @JvmStatic
   public VideoViewActivity.Companion Companion = new VideoViewActivity.Companion(null);
   @JvmStatic
   private int HIDE_TIME = 3000;
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val hideRunnable: Runnable
   private final var isClick: Boolean
   private final var mBottomView: View?
   private final var mDurationTime: TextView?
   private final var mFinishView: RelativeLayout?
   private final var mLastMotionX: Float
   private final var mLastMotionY: Float
   private final var mPlay: ImageView?
   private final var mPlayTime: TextView?
   private final var mSeekBar: SeekBar?
   private final val mSeekBarChangeListener: OnSeekBarChangeListener
   private final var mTopView: View?
   private final val mTouchListener: OnTouchListener
   private final var mVideo: FullScreenVideoView?
   private final var orginalLight: Int
   private final val playTime: Int
   private final var startX: Int
   private final var startY: Int
   private final var threshold: Int
   private final var videoUrl: String
   private final var width: Int


   private fun backward(delataX: Float) {
      var var2: Int;
      if (this.mVideo != null) {
         var2 = this.mVideo.getCurrentPosition();
      } else {
         var2 = 0;
      }

      var2 = var2 - (int)(var1 / (float)this.width * (float)this.getVideoDuration());
      if (this.mVideo != null) {
         this.mVideo.seekTo(var2);
      }

      if (this.mSeekBar != null) {
         this.mSeekBar.setProgress(var2 * 100 / this.getVideoDuration());
      }

      if (this.mPlayTime != null) {
         this.mPlayTime.setText(this.formatTime((long)var2));
      }
   }

   @SuppressLint(["SimpleDateFormat"])
   private fun formatTime(time: Long): String {
      var var3: java.lang.String = new SimpleDateFormat("mm:ss").format(new Date(var1));
      Intrinsics.f(var3, "formatter.format(Date(time))");
      return var3;
   }

   private fun forward(delataX: Float) {
      var var2: Int = this.getVideoCurrentPosition() + (int)(var1 / (float)this.width * (float)this.getVideoDuration());
      if (this.mVideo != null) {
         this.mVideo.seekTo(var2);
      }

      if (this.mSeekBar != null) {
         this.mSeekBar.setProgress(var2 * 100 / this.getVideoDuration());
      }

      if (this.mPlayTime != null) {
         this.mPlayTime.setText(this.formatTime((long)var2));
      }
   }

   private fun hideLayout() {
      if (this.mTopView != null) {
         this.mTopView.clearAnimation();
      }

      var var2: Animation = AnimationUtils.loadAnimation(this, anim.option_leave_from_top);
      var2.setAnimationListener(new VideoViewActivity.AnimationImp(this) {
         final VideoViewActivity this$0;

         @Override
         public void onAnimationEnd(@NotNull Animation var1) {
         }
      });
      if (this.mTopView != null) {
         this.mTopView.startAnimation(var2);
      }

      if (this.mBottomView != null) {
         this.mBottomView.clearAnimation();
      }

      var var5: Animation = AnimationUtils.loadAnimation(this, anim.option_leave_from_bottom);
      var5.setAnimationListener(new VideoViewActivity.AnimationImp(this) {
         final VideoViewActivity this$0;

         @Override
         public void onAnimationEnd(@NotNull Animation var1) {
         }
      });
      if (this.mBottomView != null) {
         this.mBottomView.startAnimation(var5);
      }
   }

   @JvmStatic
   fun `hideRunnable$lambda-2`(var0: VideoViewActivity) {
      Intrinsics.g(var0, "this$0");
      var0.showOrHide();
   }

   @JvmStatic
   fun `mTouchListener$lambda-3`(var0: VideoViewActivity, var1: View, var2: MotionEvent): Boolean {
      Intrinsics.g(var0, "this$0");
      var var3: Float = var2.getX();
      var var4: Float = var2.getY();
      var var8: Int = var2.getAction();
      if (var8 == 0) {
         var0.mLastMotionX = var3;
         var0.mLastMotionY = var4;
         var0.startX = (int)var3;
         var0.startY = (int)var4;
      } else if (var8 != 1) {
         if (var8 == 2) {
            var var16: Boolean;
            if (var0.mFinishView != null && var0.mFinishView.getVisibility() == 0) {
               var16 = 1;
            } else {
               var16 = 0;
            }

            if (!var16) {
               var var5: Float;
               var var6: Float;
               label102: {
                  var5 = var3 - var0.mLastMotionX;
                  var var7: Float = var0.mLastMotionY;
                  var6 = Math.abs(var5);
                  var7 = Math.abs(var4 - var7);
                  var16 = var0.threshold;
                  if (var6 > (float)var0.threshold && var7 > (float)var0.threshold) {
                     var16 = (boolean)0;
                     if (!(var6 < var7)) {
                        break label102;
                     }
                  } else if (!(var6 < (float)var0.threshold) || !(var7 > (float)var0.threshold)) {
                     if (!(var6 > (float)var0.threshold) || !(var7 < (float)var0.threshold)) {
                        return true;
                     }

                     var16 = (boolean)0;
                     break label102;
                  }

                  var16 = (boolean)1;
               }

               if (var16) {
                  var5 = (float)(var0.width / 2);
               } else if (var5 > 0.0F) {
                  var0.forward(var6);
               } else if (var5 < 0.0F) {
                  var0.backward(var6);
               }

               var0.mLastMotionX = var3;
               var0.mLastMotionY = var4;
            }
         }
      } else {
         if (Math.abs(var3 - (float)var0.startX) > (float)var0.threshold || Math.abs(var4 - (float)var0.startY) > (float)var0.threshold) {
            var0.isClick = false;
         }

         var0.mLastMotionX = 0.0F;
         var0.mLastMotionY = 0.0F;
         var0.startX = 0;
         if (var0.isClick) {
            var var15: Boolean = false;
            if (var0.mFinishView != null) {
               var15 = false;
               if (var0.mFinishView.getVisibility() == 8) {
                  var15 = true;
               }
            }

            if (var15) {
               var0.showOrHide();
            }
         }

         var0.isClick = true;
      }

      return true;
   }

   @SuppressLint(["ClickableViewAccessibility"])
   private fun playVideo() {
      if (this.mVideo != null) {
         this.mVideo.setVideoPath(this.videoUrl);
      }

      if (this.mVideo != null) {
         this.mVideo.requestFocus();
      }

      if (this.mVideo != null) {
         this.mVideo.setOnPreparedListener(new b(this));
      }

      if (this.mVideo != null) {
         this.mVideo.setOnTouchListener(this.mTouchListener);
      }

      if (this.mVideo != null) {
         this.mVideo.setOnCompletionListener(new c(this));
      }
   }

   @JvmStatic
   fun `playVideo$lambda-0`(var0: VideoViewActivity, var1: MediaPlayer) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "mp");
      if (var0.mVideo != null) {
         var0.mVideo.setVideoWidth(var1.getVideoWidth());
      }

      if (var0.mVideo != null) {
         var0.mVideo.setVideoHeight(var1.getVideoHeight());
      }

      if (var0.mVideo != null) {
         var0.mVideo.start();
      }

      if (var0.mPlay != null) {
         var0.mPlay.setImageResource(drawable.video_btn_on);
      }

      if (var0.mFinishView != null) {
         var0.mFinishView.setVisibility(8);
      }

      if (var0.playTime != 0 && var0.mVideo != null) {
         var0.mVideo.seekTo(var0.playTime);
      }

      var0.getMHandler().removeCallbacks(var0.hideRunnable);
      var0.getMHandler().postDelayed(var0.hideRunnable, 3000L);
      if (var0.mDurationTime != null) {
         var0.mDurationTime.setText(var0.formatTime((long)var0.getVideoDuration()));
      }

      new Timer().schedule(new TimerTask(var0) {
         final VideoViewActivity this$0;

         @Override
         public void run() {
         }
      }, 0L, 1000L);
   }

   @JvmStatic
   fun `playVideo$lambda-1`(var0: VideoViewActivity, var1: MediaPlayer) {
      Intrinsics.g(var0, "this$0");
      if (var0.mPlayTime != null) {
         var0.mPlayTime.setText(var0.formatTime((long)var0.getVideoDuration()));
      }

      if (var0.mFinishView != null) {
         var0.mFinishView.setVisibility(0);
      }

      if (var0.mTopView != null) {
         var0.mTopView.setVisibility(4);
      }

      if (var0.mBottomView != null) {
         var0.mBottomView.setVisibility(4);
      }

      if (var0.mPlay != null) {
         var0.mPlay.setImageResource(drawable.video_btn_down);
      }

      var0.getMHandler().removeCallbacksAndMessages(null);
   }

   private fun resetStatus() {
      this.runOnUiThread(new d(this));
   }

   @JvmStatic
   fun `resetStatus$lambda-4`(var0: VideoViewActivity) {
      Intrinsics.g(var0, "this$0");
      var var1: Int = 1;
      if (var0.mVideo == null || !var0.mVideo.isPlaying()) {
         var1 = 0;
      }

      if (var1) {
         var1 = var0.getVideoCurrentPosition();
         if (var1 > 0) {
            if (var0.mPlayTime != null) {
               var0.mPlayTime.setText(var0.formatTime((long)var1));
            }

            var1 = var1 * 100 / var0.getVideoDuration();
            if (var0.mSeekBar != null) {
               var0.mSeekBar.setProgress(var1);
            }

            if (var0.mSeekBar != null) {
               var1 = 0;
               if (var0.mVideo != null) {
                  var1 = var0.mVideo.getBufferPercentage();
               }

               var0.mSeekBar.setSecondaryProgress(var1);
            }
         } else {
            if (var0.mPlayTime != null) {
               var0.mPlayTime.setText("00:00");
            }

            if (var0.mSeekBar != null) {
               var0.mSeekBar.setProgress(0);
            }
         }
      }
   }

   private fun showOrHide() {
      var var1: Boolean;
      if (this.mTopView != null && this.mTopView.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         if (this.mTopView != null) {
            this.mTopView.clearAnimation();
         }

         var var3: Animation = AnimationUtils.loadAnimation(this, anim.option_leave_from_top);
         var3.setAnimationListener(new VideoViewActivity.AnimationImp(this) {
            final VideoViewActivity this$0;

            @Override
            public void onAnimationEnd(@NotNull Animation var1) {
            }
         });
         if (this.mTopView != null) {
            this.mTopView.startAnimation(var3);
         }

         if (this.mBottomView != null) {
            this.mBottomView.clearAnimation();
         }

         var var7: Animation = AnimationUtils.loadAnimation(this, anim.option_leave_from_bottom);
         var7.setAnimationListener(new VideoViewActivity.AnimationImp(this) {
            final VideoViewActivity this$0;

            @Override
            public void onAnimationEnd(@NotNull Animation var1) {
            }
         });
         if (this.mBottomView != null) {
            this.mBottomView.startAnimation(var7);
         }
      } else {
         if (this.mTopView != null) {
            this.mTopView.setVisibility(0);
         }

         if (this.mTopView != null) {
            this.mTopView.clearAnimation();
         }

         var var10: Animation = AnimationUtils.loadAnimation(this, anim.option_entry_from_top);
         if (this.mTopView != null) {
            this.mTopView.startAnimation(var10);
         }

         if (this.mBottomView != null) {
            this.mBottomView.setVisibility(0);
         }

         if (this.mBottomView != null) {
            this.mBottomView.clearAnimation();
         }

         var10 = AnimationUtils.loadAnimation(this, anim.option_entry_from_bottom);
         if (this.mBottomView != null) {
            this.mBottomView.startAnimation(var10);
         }

         this.getMHandler().removeCallbacks(this.hideRunnable);
         this.getMHandler().postDelayed(this.hideRunnable, 3000L);
      }
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public fun close(view: View?) {
      this.finish();
   }

   public open fun getLayoutId(): Int {
      return layout.vv_main;
   }

   public fun getVideoCurrentPosition(): Int {
      var var1: Int;
      if (this.mVideo != null) {
         var1 = this.mVideo.getCurrentPosition();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public fun getVideoDuration(): Int {
      var var1: Int;
      if (this.mVideo != null) {
         var1 = this.mVideo.getDuration();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public open fun handlerMessage(msg: Message) {
      Intrinsics.g(var1, "msg");
      super.handlerMessage(var1);
      if (var1.what == 2) {
         this.showOrHide();
      }
   }

   public open fun initArgus() {
      super.initArgus();
      var var1: Bundle = this.getIntent().getExtras();
      var var3: java.lang.String;
      if (var1 != null) {
         var3 = var1.getString("path", "");
      } else {
         var3 = null;
      }

      if (var3 == null) {
         var3 = "";
      }

      this.videoUrl = var3;
      if (this.getIntent().getIntExtra("hide", 0) == 1) {
         var var5: Window = this.getWindow();
         var var4: LayoutParams = var5.getAttributes();
         var4.systemUiVisibility = 2050;
         var5.setAttributes(var4);
      }
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      var var1: View = this.findViewById(id.videoview);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type com.tpln.view.widget.video.FullScreenVideoView");
      this.mVideo = var1 as FullScreenVideoView;
      var1 = this.findViewById(id.play_time);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.widget.TextView");
      this.mPlayTime = var1 as TextView;
      var1 = this.findViewById(id.total_time);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.widget.TextView");
      this.mDurationTime = var1 as TextView;
      var1 = this.findViewById(id.play_btn);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.widget.ImageView");
      this.mPlay = var1 as ImageView;
      var1 = this.findViewById(id.seekbar);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.widget.SeekBar");
      this.mSeekBar = var1 as SeekBar;
      this.mTopView = this.findViewById(id.top_layout);
      this.mBottomView = this.findViewById(id.bottom_layout);
      var1 = this.findViewById(id.layout_finish);
      Objects.requireNonNull(var1, "null cannot be cast to non-null type android.widget.RelativeLayout");
      var var7: RelativeLayout = var1 as RelativeLayout;
      this.mFinishView = var1 as RelativeLayout;
      if (var7 != null) {
         var7.setVisibility(8);
      }

      this.width = ScreenUtils.getWidth();
      this.threshold = ScreenUtils.dp2px(18.0F);
      this.orginalLight = LightnessController.INSTANCE.getLightness(this);
      if (this.mPlay != null) {
         this.mPlay.setOnClickListener(this);
      }

      if (this.mSeekBar != null) {
         this.mSeekBar.setOnSeekBarChangeListener(this.mSeekBarChangeListener);
      }

      EyeAidlService.show(0);
      this.playVideo();
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
      Intrinsics.g(var1, "v");
      if (var1.getId() == id.play_btn) {
         var var2: Boolean;
         if (this.mVideo != null && this.mVideo.isPlaying()) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (var2) {
            if (this.mVideo != null) {
               this.mVideo.pause();
            }

            if (this.mPlay != null) {
               this.mPlay.setImageResource(drawable.video_btn_down);
            }

            var2 = 0;
         } else {
            if (this.mVideo != null) {
               this.mVideo.start();
            }

            if (this.mPlay != null) {
               this.mPlay.setImageResource(drawable.video_btn_on);
            }

            var2 = 1;
         }

         SensorUtilsKt.bindTrack$default(
            "1438387998266244019", SensorUtilsKt.createSensorMap(new Pair[]{TuplesKt.a("play_status", Integer.valueOf(var2))}), null, null, null, 28, null
         );
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public open fun onConfigurationChanged(newConfig: Configuration) {
      Intrinsics.g(var1, "newConfig");
      if (this.getResources().getConfiguration().orientation == 2) {
         this.width = ScreenUtils.getHeight();
      } else if (this.getResources().getConfiguration().orientation == 1) {
         this.width = ScreenUtils.getWidth();
      }

      super.onConfigurationChanged(var1);
   }

   protected open fun onDestroy() {
      super.onDestroy();
      this.setResult(10086);
      this.getMHandler().removeMessages(0);
      this.getMHandler().removeCallbacksAndMessages(null);
   }

   protected open fun onPause() {
      super.onPause();
      LightnessController.INSTANCE.setLightness(this, this.orginalLight);
      var var1: Boolean = true;
      if (this.mVideo == null || !this.mVideo.isPlaying()) {
         var1 = false;
      }

      if (var1) {
         if (this.mVideo != null) {
            this.mVideo.pause();
         }

         if (this.mPlay != null) {
            this.mPlay.setImageResource(drawable.video_btn_down);
         }
      }
   }

   protected open fun onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack$default("1438774890848413254", new HashMap(), null, null, null, 28, null);
      var var1: Boolean = true;
      if (this.mVideo == null || !this.mVideo.isPlaying()) {
         var1 = false;
      }

      if (var1 && this.mPlay != null) {
         this.mPlay.setImageResource(drawable.video_btn_on);
      }
   }

   public fun replay(view: View?) {
      if (this.mPlayTime != null) {
         this.mPlayTime.setText("00:00");
      }

      if (this.mSeekBar != null) {
         this.mSeekBar.setProgress(0);
      }

      if (this.mVideo != null) {
         this.mVideo.start();
      }

      if (this.mPlay != null) {
         this.mPlay.setImageResource(drawable.video_btn_on);
      }

      if (this.mFinishView != null) {
         this.mFinishView.setVisibility(8);
      }
   }

   public fun start(view: View?) {
      this.finish();
   }

   private open inner class AnimationImp : AnimationListener {
      VideoViewActivity this$0;


      public open fun onAnimationEnd(animation: Animation) {
      }

      public open fun onAnimationRepeat(animation: Animation) {
      }

      public open fun onAnimationStart(animation: Animation) {
      }
   }

   companion object Companion private constructor() {
      private const val HIDE_TIME: Int

   }
}
