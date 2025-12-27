package com.tope365.readapp.maincomponent.ui.activity;

import android.media.AudioManager;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.Utils;
import com.readapp.basecommon.commonutils.net.NetWatchDog;
import com.readapp.basecommon.commonutils.net.NetWatchDog.NetChangeListener;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommon.widget.BaseDialog;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.model.bean.StoryZanOrCaiModel;
import com.tope365.readapp.maincomponent.model.bean.VideoInfoDetailModel;
import com.tope365.readapp.maincomponent.model.response.StoryZanOrCaiResponse;
import com.tope365.readapp.maincomponent.model.response.VideoInfoDetailResponse;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.youku.cloud.module.CustomInfo;
import com.youku.cloud.module.PlayerErrorInfo;
import com.youku.cloud.module.VideoInfo;
import com.youku.cloud.player.PlayerListener;
import com.youku.cloud.player.VideoDefinition;
import com.youku.cloud.player.YoukuPlayerView;
import java.util.HashMap;

@Route(
   name = "优酷看视频",
   path = "/maincomponent/youkuvideo"
)
public class YoukuVideoActivity extends BaseMvcActivity {
   private static final String TAG = YoukuVideoActivity.class.getSimpleName();
   private AudioManager audioManager;
   private int currentVolume;
   private long filmID;
   private boolean isAdverRuning = false;
   private boolean isLongAdverRuning = false;
   private volatile boolean isSeekToSZero;
   private ImageView ivAdver;
   private ImageView ivPlayPause;
   private ImageView ivZan;
   private LinearLayout llTitleBack;
   private LinearLayout llZan;
   private ScrollView mScrollView;
   private BaseDialog netTypeChangeDialog;
   private NetWatchDog netWatchdog;
   private OnClickListener onClickListener = new OnClickListener(this) {
      final YoukuVideoActivity this$0;

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   };
   private TextView tvAdverDescBottom;
   private TextView tvAdverDescTop;
   private TextView tvContent;
   private TextView tvNameChg;
   private TextView tvNameEng;
   private TextView tvVideoKind;
   private TextView tvVideoNum;
   private TextView tvZanNum;
   private YoukuPlayerView videoView;
   private RelativeLayout viewOut;

   public YoukuVideoActivity() {
      this.isSeekToSZero = false;
   }

   private void bindData(VideoInfoDetailModel var1) {
      this.videoView.playYoukuVideo(var1.getVideoId());
      this.mScrollView.setVisibility(0);
      this.showAdver(0);
      this.tvNameChg.setText(var1.getCnName());
      this.tvNameEng.setText(var1.getEnName());
      TextView var2 = this.tvVideoNum;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1.getPlayNum());
      var3.append("");
      var2.setText(var3.toString());
      var2 = this.tvZanNum;
      var3 = new StringBuilder();
      var3.append(var1.getThumbUpNum());
      var3.append("");
      var2.setText(var3.toString());
      var2 = this.tvVideoKind;
      var3 = new StringBuilder();
      var3.append("[");
      var3.append(var1.getLanguage());
      var3.append("]");
      var2.setText(var3.toString());
      this.tvContent.setText(var1.getIntroduction());
      if (var1.getIsThumbUp() == 1) {
         this.ivZan.setBackgroundResource(drawable.icon_zan_press);
      } else {
         this.ivZan.setBackgroundResource(drawable.icon_zan_normal);
      }
   }

   private void hideAdver() {
      if (this.viewOut.getVisibility() == 0 && this.isAdverRuning) {
         this.isAdverRuning = false;
         int var1 = this.audioManager.getStreamVolume(3);
         if (var1 == 0) {
            this.audioManager.setStreamVolume(3, this.currentVolume, 4);
            if (var1 > this.currentVolume) {
               this.audioManager.setStreamVolume(3, var1, 4);
            }
         }

         this.ivPlayPause.setVisibility(8);
         this.viewOut.setVisibility(8);
      }
   }

   private void selectZan(StoryZanOrCaiModel var1) {
      if (var1.getIsThumbUp() == 1) {
         this.ivZan.setImageResource(drawable.icon_zan_press);
         this.showToast(MyUtils.getString(string.learning_circle_like_success));
      } else {
         this.ivZan.setImageResource(drawable.icon_zan_normal);
         this.showToast(MyUtils.getString(string.learning_circle_like_cancle));
      }

      TextView var3 = this.tvZanNum;
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.getThumbUpNum());
      var2.append("");
      var3.setText(var2.toString());
   }

   private void showAdver(int var1) {
      if (!this.isAdverRuning) {
         this.isAdverRuning = true;
         if (var1 == 0) {
            this.tvAdverDescTop.setVisibility(8);
            this.tvAdverDescBottom.setVisibility(8);
         }

         LayoutParams var2 = this.videoView.getLayoutParams();
         this.viewOut.setLayoutParams(var2);
         if (this.currentVolume > 0) {
            this.audioManager.setStreamVolume(3, 0, 4);
         }

         this.viewOut.setVisibility(0);
      }
   }

   private void toZan() {
      HashMap var1 = new HashMap();
      var1.put("filmId", this.filmID);
      this.toNetWorkNew(NetUrl.VIDEOZAN_URL, new Gson().toJson(var1), StoryZanOrCaiResponse.class, MyUtils.getString(string.learning_circle_like_ing));
   }

   private void writeToTxt(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/lang/StringBuilder
      // 03: dup
      // 04: invokespecial java/lang/StringBuilder.<init> ()V
      // 07: astore 2
      // 08: aload 2
      // 09: getstatic com/tpln/core/storage/TPSKV.INSTANCE Lcom/tpln/core/storage/TPSKV;
      // 0c: invokestatic com/tope365/readapp/maincomponent/ext/TPSKVExtKt.getUserId (Lcom/tpln/core/storage/TPSKV;)Ljava/lang/String;
      // 0f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 12: pop
      // 13: aload 2
      // 14: ldc_w "-youku.txt"
      // 17: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a: pop
      // 1b: aload 2
      // 1c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1f: astore 3
      // 20: new java/io/File
      // 23: dup
      // 24: getstatic com/readapp/basecommon/AppConstant.GLocalDataDirPath Ljava/lang/String;
      // 27: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 2a: astore 2
      // 2b: aload 2
      // 2c: invokevirtual java/io/File.exists ()Z
      // 2f: ifne 37
      // 32: aload 2
      // 33: invokevirtual java/io/File.mkdirs ()Z
      // 36: pop
      // 37: new java/io/File
      // 3a: dup
      // 3b: aload 2
      // 3c: aload 3
      // 3d: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 40: astore 6
      // 42: aload 6
      // 44: invokevirtual java/io/File.exists ()Z
      // 47: ifne 58
      // 4a: aload 6
      // 4c: invokevirtual java/io/File.createNewFile ()Z
      // 4f: pop
      // 50: goto 58
      // 53: astore 2
      // 54: aload 2
      // 55: invokevirtual java/lang/Exception.printStackTrace ()V
      // 58: aconst_null
      // 59: astore 4
      // 5b: aconst_null
      // 5c: astore 5
      // 5e: aload 5
      // 60: astore 2
      // 61: new java/io/FileWriter
      // 64: astore 3
      // 65: aload 5
      // 67: astore 2
      // 68: aload 3
      // 69: aload 6
      // 6b: bipush 1
      // 6c: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
      // 6f: new java/lang/StringBuilder
      // 72: astore 2
      // 73: aload 2
      // 74: invokespecial java/lang/StringBuilder.<init> ()V
      // 77: aload 2
      // 78: aload 1
      // 79: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7c: pop
      // 7d: aload 2
      // 7e: ldc_w "\n"
      // 81: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 84: pop
      // 85: aload 3
      // 86: aload 2
      // 87: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 8a: invokevirtual java/io/FileWriter.append (Ljava/lang/CharSequence;)Ljava/io/Writer;
      // 8d: pop
      // 8e: aload 3
      // 8f: invokevirtual java/io/FileWriter.flush ()V
      // 92: aload 3
      // 93: invokevirtual java/io/FileWriter.close ()V
      // 96: goto c5
      // 99: astore 1
      // 9a: aload 3
      // 9b: astore 2
      // 9c: goto c6
      // 9f: astore 2
      // a0: aload 3
      // a1: astore 1
      // a2: aload 2
      // a3: astore 3
      // a4: goto af
      // a7: astore 1
      // a8: goto c6
      // ab: astore 3
      // ac: aload 4
      // ae: astore 1
      // af: aload 1
      // b0: astore 2
      // b1: aload 3
      // b2: invokevirtual java/io/IOException.printStackTrace ()V
      // b5: aload 1
      // b6: ifnull c5
      // b9: aload 1
      // ba: invokevirtual java/io/FileWriter.close ()V
      // bd: goto c5
      // c0: astore 1
      // c1: aload 1
      // c2: invokevirtual java/io/IOException.printStackTrace ()V
      // c5: return
      // c6: aload 2
      // c7: ifnull d6
      // ca: aload 2
      // cb: invokevirtual java/io/FileWriter.close ()V
      // ce: goto d6
      // d1: astore 2
      // d2: aload 2
      // d3: invokevirtual java/io/IOException.printStackTrace ()V
      // d6: aload 1
      // d7: athrow
   }

   public int eyeProtectionShow() {
      return 1;
   }

   public void initBefore() {
      this.filmID = this.getIntent().getExtras().getLong("filmId", -1L);
      MdmUtils.Companion.getINSTANCE().i3PadCloseWhiteList();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void initView() {
      this.videoView = (YoukuPlayerView)this.findViewById(id.video_view);
      this.tvNameEng = (TextView)this.findViewById(id.tv_name_eng);
      this.tvNameChg = (TextView)this.findViewById(id.tv_name_chg);
      this.tvVideoKind = (TextView)this.findViewById(id.tv_video_kind);
      this.llZan = (LinearLayout)this.findViewById(id.ll_zan);
      this.ivZan = (ImageView)this.findViewById(id.iv_zan);
      this.tvZanNum = (TextView)this.findViewById(id.tv_zan_num);
      this.tvVideoNum = (TextView)this.findViewById(id.tv_video_num);
      this.tvContent = (TextView)this.findViewById(id.tv_content);
      this.viewOut = (RelativeLayout)this.findViewById(id.view_out);
      this.mScrollView = (ScrollView)this.findViewById(id.scrollView);
      this.ivAdver = (ImageView)this.findViewById(id.iv_adver);
      this.llTitleBack = (LinearLayout)this.findViewById(id.ll_titlebar_back);
      this.ivPlayPause = (ImageView)this.findViewById(id.iv_play_pause);
      this.tvAdverDescTop = (TextView)this.findViewById(id.tv_adver_top);
      this.tvAdverDescBottom = (TextView)this.findViewById(id.tv_adver_boottom);
      this.llZan.setOnClickListener(this.onClickListener);
      this.ivAdver.setOnClickListener(this.onClickListener);
      this.llTitleBack.setOnClickListener(this.onClickListener);
      AudioManager var1 = (AudioManager)this.getSystemService("audio");
      this.audioManager = var1;
      this.currentVolume = var1.getStreamVolume(3);

      Exception var10000;
      label47: {
         View var2;
         try {
            var2 = this.videoView.findViewById(id.layout_ad_pause);
         } catch (Exception var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label47;
         }

         if (var2 != null) {
            try {
               var2.setVisibility(8);
               android.widget.RelativeLayout.LayoutParams var8 = (android.widget.RelativeLayout.LayoutParams)var2.getLayoutParams();
               var8.removeRule(13);
               var8.height = 1;
               var8.width = 1;
               var2.setLayoutParams(var8);
            } catch (Exception var6) {
               var10000 = var6;
               boolean var12 = false;
               break label47;
            }
         }

         try {
            var2 = this.videoView.findViewById(id.layout_ad_pre);
         } catch (Exception var5) {
            var10000 = var5;
            boolean var13 = false;
            break label47;
         }

         if (var2 != null) {
            try {
               var2.setVisibility(8);
               LayoutParams var9 = var2.getLayoutParams();
               var9.height = 1;
               var9.width = 1;
               var2.setLayoutParams(var9);
            } catch (Exception var4) {
               var10000 = var4;
               boolean var14 = false;
               break label47;
            }
         }

         try {
            this.mScrollView.setVisibility(4);
            this.findViewById(id.txt_player_vq).setVisibility(8);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var15 = false;
         }
      }

      Exception var10 = var10000;
      var10.printStackTrace();
   }

   public void initdata() {
      if (this.videoView == null) {
         this.showToast(MyUtils.getString(string.youku_error_hint));
         this.finish();
      } else {
         try {
            HashMap var2 = new HashMap();
            var2.put("filmId", this.filmID);
            var2.put("filmKind", "1");
            NetUrl var3 = NetUrl.VIDEOINFODETAIL_URL;
            Gson var1 = new Gson();
            this.toNetWorkNew(var3, var1.toJson(var2), VideoInfoDetailResponse.class, this.getResources().getString(string.spoken_get_video_info));
            this.videoView.attachActivity(this);
            this.videoView.setPreferVideoDefinition(VideoDefinition.VIDEO_LOW);
            YoukuPlayerView var5 = this.videoView;
            YoukuVideoActivity.MyPlayerListener var7 = new YoukuVideoActivity.MyPlayerListener(this);
            var5.setPlayerListener(var7);
            NetWatchDog var8 = new NetWatchDog(Utils.getApp());
            this.netWatchdog = var8;
            NetChangeListener var6 = new NetChangeListener(this) {
               final YoukuVideoActivity this$0;

               public void on4GToWifi() {
               }

               public void onNetDisconnected() {
               }

               public void onWifiTo4G() {
               }
            };
            var8.setNetChangeListener(var6);
            this.netWatchdog.startWatch();
         } catch (Exception var4) {
            this.showToast(MyUtils.getString(string.youku_error_hint));
            this.finish();
         }
      }
   }

   public void onBackPressed() {
      if (this.videoView.isFullScreen()) {
         this.videoView.goSmallScreen();
      } else {
         super.onBackPressed();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void onDestroy() {
      super.onDestroy();
      NetWatchDog var2 = this.netWatchdog;
      if (var2 != null) {
         var2.stopWatch();
         this.netWatchdog.onDestory();
      }

      Exception var10000;
      label44: {
         try {
            var7 = this.videoView;
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label44;
         }

         if (var7 != null) {
            try {
               var7.release();
               this.videoView.onDestroy();
            } catch (Exception var5) {
               var10000 = var5;
               boolean var10 = false;
               break label44;
            }
         }

         int var1;
         try {
            var8 = (AudioManager)Utils.getApp().getSystemService("audio");
            var1 = this.currentVolume;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var11 = false;
            break label44;
         }

         if (var1 <= 0) {
            return;
         }

         try {
            var8.setStreamVolume(3, var1, 4);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var12 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
   }

   protected void onPause() {
      super.onPause();
      YoukuPlayerView var1 = this.videoView;
      if (var1 != null && var1.isPlaying()) {
         this.videoView.pause();
      }
   }

   protected void onStop() {
      super.onStop();
      YoukuPlayerView var1 = this.videoView;
      if (var1 != null && var1.isPlaying()) {
         this.videoView.pause();
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      if (var1 != 78) {
         if (var1 == 81) {
            this.disPross();
            StoryZanOrCaiResponse var4 = (StoryZanOrCaiResponse)var3;
            if (var4.code == 0) {
               if (var4.getData() != null) {
                  this.selectZan(var4.getData());
               } else {
                  this.showToast(var4.message);
               }
            } else {
               this.showToast(var4.message);
            }
         }
      } else {
         this.disPross();
         VideoInfoDetailResponse var5 = (VideoInfoDetailResponse)var3;
         if (var5.code == 0) {
            if (var5.getData() != null) {
               this.bindData(var5.getData());
            } else {
               this.showToast(var5.message);
            }
         } else {
            this.showToast(var5.message);
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
   }

   public void reflash() {
      if (this.videoView != null && !NetworkUtilsKt.isWifi()) {
         this.videoView.pause();
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "视频播放器";
   }

   public int setXMLView() {
      return layout.activity_video_youku;
   }

   private class MyPlayerListener extends PlayerListener {
      final YoukuVideoActivity this$0;

      private MyPlayerListener(YoukuVideoActivity var1) {
      }

      public void OnCurrentPositionChanged(int var1) {
      }

      public void needPay(String var1) {
      }

      public void onAdBegin(int var1) {
      }

      public void onAdCountUpdate(int var1) {
      }

      public void onAdEnd(int var1) {
      }

      public void onBufferingUpdate(int var1) {
      }

      public void onComplete() {
      }

      public void onCustomInfoGetted(CustomInfo var1) {
      }

      public void onError(int var1, PlayerErrorInfo var2) {
      }

      public void onLoaded() {
      }

      public void onLoading() {
      }

      public void onNetSpeedChanged(int var1) {
      }

      public void onPrepared() {
      }

      public void onRealVideoStart() {
      }

      public void onSeekComplete() {
      }

      public void onStartRenderVideo() {
      }

      public void onTimeout() {
      }

      public void onVideoDefinitionChanged() {
      }

      public void onVideoInfoGetted(boolean var1, VideoInfo var2) {
      }

      public void onVideoNeedPassword(int var1) {
      }

      public void onVideoSizeChanged(int var1, int var2) {
      }
   }
}
