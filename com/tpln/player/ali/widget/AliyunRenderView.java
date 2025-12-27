package com.tpln.player.ali.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.Surface;
import android.widget.FrameLayout;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.AliPlayer.OnVerifyTimeExpireCallback;
import com.aliyun.player.AliPlayer.Status;
import com.aliyun.player.IPlayer.MirrorMode;
import com.aliyun.player.IPlayer.OnCompletionListener;
import com.aliyun.player.IPlayer.OnErrorListener;
import com.aliyun.player.IPlayer.OnInfoListener;
import com.aliyun.player.IPlayer.OnLoadingStatusListener;
import com.aliyun.player.IPlayer.OnPreparedListener;
import com.aliyun.player.IPlayer.OnRenderingStartListener;
import com.aliyun.player.IPlayer.OnSeekCompleteListener;
import com.aliyun.player.IPlayer.OnSeiDataListener;
import com.aliyun.player.IPlayer.OnSnapShotListener;
import com.aliyun.player.IPlayer.OnStateChangedListener;
import com.aliyun.player.IPlayer.OnSubtitleDisplayListener;
import com.aliyun.player.IPlayer.OnTrackChangedListener;
import com.aliyun.player.IPlayer.OnTrackReadyListener;
import com.aliyun.player.IPlayer.OnVideoRenderedListener;
import com.aliyun.player.IPlayer.OnVideoSizeChangedListener;
import com.aliyun.player.IPlayer.RotateMode;
import com.aliyun.player.IPlayer.ScaleMode;
import com.aliyun.player.IPlayer.SeekMode;
import com.aliyun.player.bean.ErrorInfo;
import com.aliyun.player.bean.InfoBean;
import com.aliyun.player.nativeclass.CacheConfig;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.PlayerConfig;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.nativeclass.TrackInfo.Type;
import com.aliyun.player.source.LiveSts;
import com.aliyun.player.source.StsInfo;
import com.aliyun.player.source.UrlSource;
import com.aliyun.player.source.VidAuth;
import com.aliyun.player.source.VidMps;
import com.aliyun.player.source.VidSts;
import java.lang.ref.WeakReference;

public class AliyunRenderView extends FrameLayout {
   private AliPlayer mAliPlayer;
   private Context mContext;
   private boolean mCurrentEnableHardwareDecoder;
   public IRenderView mIRenderView;
   private OnCompletionListener mOnCompletionListener;
   private OnErrorListener mOnErrorListener;
   private OnInfoListener mOnInfoListener;
   private OnLoadingStatusListener mOnLoadingStatusListener;
   private OnPreparedListener mOnPreparedListener;
   private OnRenderingStartListener mOnRenderingStartListener;
   private OnSeekCompleteListener mOnSeekCompleteListener;
   private OnSeiDataListener mOnSeiDataListener;
   private OnSnapShotListener mOnSnapShotListener;
   private OnStateChangedListener mOnStateChangedListener;
   private OnSubtitleDisplayListener mOnSubtitleDisplayListener;
   private OnTrackChangedListener mOnTrackChangedListener;
   private OnTrackReadyListener mOnTrackReadyListener;
   private OnVerifyTimeExpireCallback mOnVerifyStsCallback;
   private OnVideoRenderedListener mOnVideoRenderedListener;
   private OnVideoSizeChangedListener mOnVideoSizeChangedListener;
   private AliyunRenderView.OnVideoStreamTrackTypeListener mOnVideoStreamTrackTypeListener;
   private Surface mSurface;

   public AliyunRenderView(Context var1) {
   }

   public AliyunRenderView(Context var1, AttributeSet var2) {
   }

   public AliyunRenderView(Context var1, AttributeSet var2, int var3) {
   }

   private void init(Context var1) {
   }

   private void initListener() {
   }

   private void initPlayer() {
   }

   private void initPlayerListener() {
   }

   private void onChangedFail(TrackInfo var1, ErrorInfo var2) {
   }

   private void onChangedSuccess(TrackInfo var1) {
   }

   private void onCompletion() {
   }

   private void onError(ErrorInfo var1) {
   }

   private void onInfo(InfoBean var1) {
   }

   private void onLoadingBegin() {
   }

   private void onLoadingEnd() {
   }

   private void onLoadingProgress(int var1, float var2) {
   }

   private void onPrepared() {
   }

   private void onRenderingStart() {
   }

   private void onSeekComplete() {
   }

   private void onSeiData(int var1, byte[] var2, byte[] var3) {
   }

   private void onSnapShot(Bitmap var1, int var2, int var3) {
   }

   private void onStateChangedListener(int var1) {
   }

   private void onSubtitleExtAdded(int var1, String var2) {
   }

   private void onSubtitleHide(int var1, long var2) {
   }

   private void onSubtitleShow(int var1, long var2, String var4) {
   }

   private void onTrackReady(MediaInfo var1) {
   }

   private Status onVerifyAuth(VidAuth var1) {
      return null;
   }

   private Status onVerifySts(StsInfo var1) {
      return null;
   }

   private void onVideoRendered(long var1, long var3) {
   }

   private void onVideoSizeChanged(int var1, int var2) {
   }

   @Deprecated
   public TrackInfo currentTrack(int var1) {
      return null;
   }

   public TrackInfo currentTrack(Type var1) {
      return null;
   }

   public void enableHardwareDecoder(boolean var1) {
   }

   public AliPlayer getAliPlayer() {
      return null;
   }

   public long getDuration() {
      return 0L;
   }

   public MediaInfo getMediaInfo() {
      return null;
   }

   public MirrorMode getMirrorMode() {
      return null;
   }

   public PlayerConfig getPlayerConfig() {
      return null;
   }

   public RotateMode getRotateModel() {
      return null;
   }

   public ScaleMode getScaleModel() {
      return null;
   }

   public float getVolume() {
      return 0.0F;
   }

   public boolean isHardwareDecoder() {
      return false;
   }

   public boolean isLoop() {
      return false;
   }

   public void pause() {
   }

   public void prepare() {
   }

   public void release() {
   }

   public void reload() {
   }

   public void seekTo(long var1, SeekMode var3) {
   }

   public void selectTrack(int var1) {
   }

   public void selectTrack(int var1, boolean var2) {
   }

   public void setAutoPlay(boolean var1) {
   }

   public void setCacheConfig(CacheConfig var1) {
   }

   public void setDataSource(LiveSts var1) {
   }

   public void setDataSource(UrlSource var1) {
   }

   public void setDataSource(VidAuth var1) {
   }

   public void setDataSource(VidMps var1) {
   }

   public void setDataSource(VidSts var1) {
   }

   public void setLoop(boolean var1) {
   }

   public void setMaxAccurateSeekDelta(int var1) {
   }

   public void setMirrorMode(MirrorMode var1) {
   }

   public void setMute(boolean var1) {
   }

   public void setOnCompletionListener(OnCompletionListener var1) {
   }

   public void setOnErrorListener(OnErrorListener var1) {
   }

   public void setOnInfoListener(OnInfoListener var1) {
   }

   public void setOnLoadingStatusListener(OnLoadingStatusListener var1) {
   }

   public void setOnPreparedListener(OnPreparedListener var1) {
   }

   public void setOnRenderingStartListener(OnRenderingStartListener var1) {
   }

   public void setOnSeekCompleteListener(OnSeekCompleteListener var1) {
   }

   public void setOnSeiDataListener(OnSeiDataListener var1) {
   }

   public void setOnSnapShotListener(OnSnapShotListener var1) {
   }

   public void setOnStateChangedListener(OnStateChangedListener var1) {
   }

   public void setOnSubtitleDisplayListener(OnSubtitleDisplayListener var1) {
   }

   public void setOnTrackChangedListener(OnTrackChangedListener var1) {
   }

   public void setOnTrackReadyListenenr(OnTrackReadyListener var1) {
   }

   public void setOnVerifyStsCallback(OnVerifyTimeExpireCallback var1) {
   }

   public void setOnVideoRenderedListener(OnVideoRenderedListener var1) {
   }

   public void setOnVideoSizeChangedListener(OnVideoSizeChangedListener var1) {
   }

   public void setOnVideoStreamTrackType(AliyunRenderView.OnVideoStreamTrackTypeListener var1) {
   }

   public void setPlayerConfig(PlayerConfig var1) {
   }

   public void setRotateModel(RotateMode var1) {
   }

   public void setScaleModel(ScaleMode var1) {
   }

   public void setSpeed(float var1) {
   }

   public void setStartTime(long var1, SeekMode var3) {
   }

   public void setSurfaceType(AliyunRenderView.SurfaceType var1) {
   }

   public void setVolume(float var1) {
   }

   public void snapshot() {
   }

   public void start() {
   }

   public void stop() {
   }

   public void updateAuthInfo(VidAuth var1) {
   }

   public void updateStsInfo(StsInfo var1) {
   }

   private static class MyRenderViewCallback implements IRenderView.IRenderCallback {
      private WeakReference<AliyunRenderView> weakReference;

      private MyRenderViewCallback(AliyunRenderView var1) {
      }

      @Override
      public void onSurfaceChanged(int var1, int var2) {
      }

      @Override
      public void onSurfaceCreate(Surface var1) {
      }

      @Override
      public void onSurfaceDestroyed() {
      }
   }

   private static class OnAVPCompletionListener implements OnCompletionListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPCompletionListener(AliyunRenderView var1) {
      }

      public void onCompletion() {
      }
   }

   private static class OnAVPErrorListener implements OnErrorListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPErrorListener(AliyunRenderView var1) {
      }

      public void onError(ErrorInfo var1) {
      }
   }

   private static class OnAVPInfoListener implements OnInfoListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPInfoListener(AliyunRenderView var1) {
      }

      public void onInfo(InfoBean var1) {
      }
   }

   private static class OnAVPLoadingStatusListener implements OnLoadingStatusListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPLoadingStatusListener(AliyunRenderView var1) {
      }

      public void onLoadingBegin() {
      }

      public void onLoadingEnd() {
      }

      public void onLoadingProgress(int var1, float var2) {
      }
   }

   private static class OnAVPPreparedListener implements OnPreparedListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPPreparedListener(AliyunRenderView var1) {
      }

      public void onPrepared() {
      }
   }

   private static class OnAVPRenderingStartListener implements OnRenderingStartListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPRenderingStartListener(AliyunRenderView var1) {
      }

      public void onRenderingStart() {
      }
   }

   private static class OnAVPSeekCompleteListener implements OnSeekCompleteListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPSeekCompleteListener(AliyunRenderView var1) {
      }

      public void onSeekComplete() {
      }
   }

   private static class OnAVPSeiDataListener implements OnSeiDataListener {
      private WeakReference<AliyunRenderView> weakReference;

      public OnAVPSeiDataListener(AliyunRenderView var1) {
      }

      public void onSeiData(int var1, byte[] var2, byte[] var3) {
      }
   }

   private static class OnAVPSnapShotListener implements OnSnapShotListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPSnapShotListener(AliyunRenderView var1) {
      }

      public void onSnapShot(Bitmap var1, int var2, int var3) {
      }
   }

   private static class OnAVPStateChangedListener implements OnStateChangedListener {
      private WeakReference<AliyunRenderView> weakReference;

      public OnAVPStateChangedListener(AliyunRenderView var1) {
      }

      public void onStateChanged(int var1) {
      }
   }

   private static class OnAVPSubtitleDisplayListener implements OnSubtitleDisplayListener {
      private WeakReference<AliyunRenderView> weakReference;

      public OnAVPSubtitleDisplayListener(AliyunRenderView var1) {
      }

      public void onSubtitleExtAdded(int var1, String var2) {
      }

      public void onSubtitleHeader(int var1, String var2) {
      }

      public void onSubtitleHide(int var1, long var2) {
      }

      public void onSubtitleShow(int var1, long var2, String var4) {
      }
   }

   private static class OnAVPTrackChangedListener implements OnTrackChangedListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPTrackChangedListener(AliyunRenderView var1) {
      }

      public void onChangedFail(TrackInfo var1, ErrorInfo var2) {
      }

      public void onChangedSuccess(TrackInfo var1) {
      }
   }

   private static class OnAVPTrackReadyListener implements OnTrackReadyListener {
      private WeakReference<AliyunRenderView> mRenderViewWeakReference;

      public OnAVPTrackReadyListener(AliyunRenderView var1) {
      }

      public void onTrackReady(MediaInfo var1) {
      }
   }

   private static class OnAVPVerifyStsCallback implements OnVerifyTimeExpireCallback {
      private WeakReference<AliyunRenderView> weakReference;

      public OnAVPVerifyStsCallback(AliyunRenderView var1) {
      }

      public Status onVerifyAuth(VidAuth var1) {
         return null;
      }

      public Status onVerifySts(StsInfo var1) {
         return null;
      }
   }

   private static class OnAVPVideoRenderedListener implements OnVideoRenderedListener {
      private WeakReference<AliyunRenderView> weakReference;

      private OnAVPVideoRenderedListener(AliyunRenderView var1) {
      }

      public void onVideoRendered(long var1, long var3) {
      }
   }

   private static class OnAVPVideoSizeChangedListener implements OnVideoSizeChangedListener {
      private WeakReference<AliyunRenderView> weakReference;

      public OnAVPVideoSizeChangedListener(AliyunRenderView var1) {
      }

      public void onVideoSizeChanged(int var1, int var2) {
      }
   }

   public interface OnVideoStreamTrackTypeListener {
      void onAudioOnlyType();

      void onVideoOnlyType();
   }

   public static enum SurfaceType {
      SURFACE_VIEW,
      TEXTURE_VIEW;
      private static final AliyunRenderView.SurfaceType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AliyunRenderView.SurfaceType var0 = new AliyunRenderView.SurfaceType();
         TEXTURE_VIEW = var0;
         AliyunRenderView.SurfaceType var1 = new AliyunRenderView.SurfaceType();
         SURFACE_VIEW = var1;
         $VALUES = new AliyunRenderView.SurfaceType[]{var0, var1};
      }
   }
}
