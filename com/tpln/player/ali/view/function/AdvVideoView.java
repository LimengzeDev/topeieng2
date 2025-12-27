package com.tpln.player.ali.view.function;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.SurfaceHolder.Callback;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.IPlayer.OnCompletionListener;
import com.aliyun.player.IPlayer.OnErrorListener;
import com.aliyun.player.IPlayer.OnInfoListener;
import com.aliyun.player.IPlayer.OnLoadingStatusListener;
import com.aliyun.player.IPlayer.OnPreparedListener;
import com.aliyun.player.IPlayer.OnRenderingStartListener;
import com.aliyun.player.IPlayer.OnStateChangedListener;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidMps;
import com.aliyun.player.source.VidSts;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.lang.ref.WeakReference;

public class AdvVideoView extends RelativeLayout implements OnClickListener {
   private static final String TAG = AdvVideoView.class.getSimpleName();
   private SurfaceView mAdvSurfaceView;
   private TextView mAdvTipsTextView;
   private AliPlayer mAdvVideoAliyunVodPlayer;
   private ImageView mBackImageView;
   private AdvVideoView.OnBackImageViewClickListener mOnBackImageViewClickListener;
   private OnCompletionListener mOutOnCompletionListener;
   private OnErrorListener mOutOnErrorListener;
   private OnInfoListener mOutOnInfoListener;
   private OnLoadingStatusListener mOutOnLoadingStatusListener;
   private OnRenderingStartListener mOutOnRenderingStartListener;
   private OnStateChangedListener mOutOnStateChangedListener;
   private OnPreparedListener mOutPreparedListener;
   private int mPlayerState;

   public AdvVideoView(Context var1) {
   }

   public AdvVideoView(Context var1, @Nullable AttributeSet var2) {
   }

   public AdvVideoView(Context var1, @Nullable AttributeSet var2, int var3) {
   }

   private void addSubView(View var1) {
   }

   private void addSubViewByGravityRightTop(View var1) {
   }

   private void addSubViewByWrapContent(View var1) {
   }

   private void init() {
   }

   private void initAdvPlayer() {
   }

   private void initAdvTipsView() {
   }

   private void initBackImagView() {
   }

   private void initSurfaceView() {
   }

   public int getAdvPlayerState() {
      return 0;
   }

   public SurfaceView getAdvSurfaceView() {
      return null;
   }

   public AliPlayer getAdvVideoAliyunVodPlayer() {
      return null;
   }

   public void isShowAdvVideoBackIamgeView(boolean var1) {
   }

   public void isShowAdvVideoTipsTextView(boolean var1) {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
   }

   public void optionPause() {
   }

   public void optionPrepare() {
   }

   public void optionSetUrlSource(UrlSource var1) {
   }

   public void optionSetVidAuth(VidAuth var1) {
   }

   public void optionSetVidMps(VidMps var1) {
   }

   public void optionSetVidSts(VidSts var1) {
   }

   public void optionStart() {
   }

   public void optionStop() {
   }

   public void setAutoPlay(boolean var1) {
   }

   public void setOnBackImageViewClickListener(AdvVideoView.OnBackImageViewClickListener var1) {
   }

   public void setOutOnCompletionListener(OnCompletionListener var1) {
   }

   public void setOutOnErrorListener(OnErrorListener var1) {
   }

   public void setOutOnInfoListener(OnInfoListener var1) {
   }

   public void setOutOnLoadingStatusListener(OnLoadingStatusListener var1) {
   }

   public void setOutOnRenderingStartListener(OnRenderingStartListener var1) {
   }

   public void setOutOnStateChangedListener(OnStateChangedListener var1) {
   }

   public void setOutPreparedListener(OnPreparedListener var1) {
   }

   public void setSurfaceViewVisibility(int var1) {
   }

   public static class AdvPlayerOnCompletionListener implements OnCompletionListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnCompletionListener(AdvVideoView var1) {
      }

      public void onCompletion() {
      }
   }

   public static class AdvPlayerOnErrorListener implements OnErrorListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnErrorListener(AdvVideoView var1) {
      }

      public void onError(ErrorInfo var1) {
      }
   }

   public static class AdvPlayerOnInfoListener implements OnInfoListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnInfoListener(AdvVideoView var1) {
      }

      public void onInfo(InfoBean var1) {
      }
   }

   public static class AdvPlayerOnLoadingStatusListener implements OnLoadingStatusListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnLoadingStatusListener(AdvVideoView var1) {
      }

      public void onLoadingBegin() {
      }

      public void onLoadingEnd() {
      }

      public void onLoadingProgress(int var1, float var2) {
      }
   }

   public static class AdvPlayerOnPreparedListener implements OnPreparedListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnPreparedListener(AdvVideoView var1) {
      }

      public void onPrepared() {
      }
   }

   public static class AdvPlayerOnRenderingStartLitener implements OnRenderingStartListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnRenderingStartLitener(AdvVideoView var1) {
      }

      public void onRenderingStart() {
      }
   }

   public static class AdvPlayerOnStateChangedListener implements OnStateChangedListener {
      private WeakReference<AdvVideoView> weakReference;

      public AdvPlayerOnStateChangedListener(AdvVideoView var1) {
      }

      public void onStateChanged(int var1) {
      }
   }

   public static class AdvSurfaceHolderCallback implements Callback {
      private WeakReference<AdvVideoView> weakReference;

      public AdvSurfaceHolderCallback(AdvVideoView var1) {
      }

      public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
      }

      public void surfaceCreated(SurfaceHolder var1) {
      }

      public void surfaceDestroyed(SurfaceHolder var1) {
      }
   }

   public static enum IntentPlayVideo {
      END_ADV,
      MIDDLE_ADV,
      MIDDLE_ADV_SEEK,
      MIDDLE_END_ADV_SEEK,
      NORMAL,
      REVERSE_SOURCE,
      START_ADV;
      private static final AdvVideoView.IntentPlayVideo[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AdvVideoView.IntentPlayVideo var3 = new AdvVideoView.IntentPlayVideo();
         MIDDLE_END_ADV_SEEK = var3;
         AdvVideoView.IntentPlayVideo var4 = new AdvVideoView.IntentPlayVideo();
         MIDDLE_ADV_SEEK = var4;
         AdvVideoView.IntentPlayVideo var0 = new AdvVideoView.IntentPlayVideo();
         START_ADV = var0;
         AdvVideoView.IntentPlayVideo var5 = new AdvVideoView.IntentPlayVideo();
         MIDDLE_ADV = var5;
         AdvVideoView.IntentPlayVideo var2 = new AdvVideoView.IntentPlayVideo();
         END_ADV = var2;
         AdvVideoView.IntentPlayVideo var6 = new AdvVideoView.IntentPlayVideo();
         REVERSE_SOURCE = var6;
         AdvVideoView.IntentPlayVideo var1 = new AdvVideoView.IntentPlayVideo();
         NORMAL = var1;
         $VALUES = new AdvVideoView.IntentPlayVideo[]{var3, var4, var0, var5, var2, var6, var1};
      }
   }

   public interface OnBackImageViewClickListener {
      void onBackImageViewClick();
   }

   public static enum VideoState {
      VIDEO_ADV,
      VIDEO_SOURCE;
      private static final AdvVideoView.VideoState[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AdvVideoView.VideoState var1 = new AdvVideoView.VideoState();
         VIDEO_ADV = var1;
         AdvVideoView.VideoState var0 = new AdvVideoView.VideoState();
         VIDEO_SOURCE = var0;
         $VALUES = new AdvVideoView.VideoState[]{var1, var0};
      }
   }
}
