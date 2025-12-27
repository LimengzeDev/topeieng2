package com.tpln.player.ali.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ImageView.ScaleType;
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
import com.aliyun.subtitle.SubtitleView;
import com.aliyun.thumbnail.ThumbnailHelper;
import com.tpln.player.ali.listener.LockPortraitListener;
import com.tpln.player.ali.listener.OnAutoPlayListener;
import com.tpln.player.ali.listener.OnStoppedListener;
import com.tpln.player.ali.listener.OnTipsViewBackClickListener;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;
import com.tpln.player.ali.utils.AliyunScreenMode;
import com.tpln.player.ali.utils.NetWatchdog;
import com.tpln.player.ali.utils.OrientationWatchDog;
import com.tpln.player.ali.view.control.ControlView;
import com.tpln.player.ali.view.function.AdvVideoView;
import com.tpln.player.ali.view.function.MarqueeView;
import com.tpln.player.ali.view.function.MutiSeekBarView;
import com.tpln.player.ali.view.function.WaterMarkRegion;
import com.tpln.player.ali.view.gesture.GestureDialogManager;
import com.tpln.player.ali.view.gesture.GestureView;
import com.tpln.player.ali.view.guide.CoverView;
import com.tpln.player.ali.view.guide.GuideView;
import com.tpln.player.ali.view.quality.QualityView;
import com.tpln.player.ali.view.speed.SpeedValue;
import com.tpln.player.ali.view.speed.SpeedView;
import com.tpln.player.ali.view.thumbnail.ThumbnailView;
import com.tpln.player.ali.view.tipsview.TipsView;
import com.tpln.player.ali.view.trailers.TrailersView;
import com.tpln.player.interfaces.IPlayerView;
import com.tpln.player.interfaces.IRenderPlayerView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AliyunVodPlayerView extends RelativeLayout implements ITheme {
   private static final String ADV_PICTURE_URL = "";
   private static final String ADV_URL = "https://www.aliyun.com/product/vod?spm=5176.10695662.782639.1.4ac218e2p7BEEf";
   private static final int ADV_VIDEO_PREPARED = 0;
   private static final String ADV_VIDEO_URL = "https://alivc-demo-cms.alicdn.com/video/videoAD.mp4";
   private static final MarqueeView.MarqueeRegion MARQUEE_REGION = MarqueeView.MarqueeRegion.TOP;
   public static String PLAY_DOMAIN = "alivc-demo-vod-player.aliyuncs.com";
   private static final int SOURCE_VIDEO_PREPARED = 1;
   private static final String TAG = AliyunVodPlayerView.class.getSimpleName();
   public static int TRAILER = 300;
   private static final String VIDEO_ADV_VID = "9fb028c29acb421cb634c77cf4ebe078";
   private static final WaterMarkRegion WATER_MARK_REGION = WaterMarkRegion.RIGHT_TOP;
   private static final String WATER_MARK_URL = "";
   private static UrlSource mAliyunLocalSource;
   private static VidAuth mAliyunPlayAuth;
   private static final Set<Integer> targetCodes = new HashSet<>(
      Arrays.asList(537198594, 537198595, 537198596, 537198597, 537198598, 537198599, 537198600, 537198602)
   );
   private float currentSpeed;
   private float currentVolume;
   private Map<MediaInfo, Boolean> hasLoadEnd;
   private IPlayerView iPlayerView;
   private boolean inSeek;
   private boolean initNetWatch;
   private boolean isCanSeekByMaxPosition;
   private boolean isCompleted;
   private boolean isfinish;
   private long mAdvCurrentPosition;
   private MutiSeekBarView.AdvPosition mAdvPosition;
   private long mAdvTotalPosition;
   private int mAdvVideoCount;
   private MediaInfo mAdvVideoMeidaInfo;
   private int mAdvVideoPlayerState;
   private LiveSts mAliyunLiveSts;
   private MediaInfo mAliyunMediaInfo;
   public AliyunRenderView mAliyunRenderView;
   private VidMps mAliyunVidMps;
   private VidSts mAliyunVidSts;
   private ControlView mControlView;
   private CoverView mCoverView;
   private int mCurrentBufferPercentage;
   private AdvVideoView.IntentPlayVideo mCurrentIntentPlayVideo;
   private long mCurrentPosition;
   private AliyunScreenMode mCurrentScreenMode;
   private GestureDialogManager mGestureDialogManager;
   private GestureView mGestureView;
   private GuideView mGuideView;
   private boolean mInBackground;
   private boolean mIsFullScreenLocked;
   private boolean mIsInMultiWindow;
   private boolean mIsNeedOnlyFullScreen;
   private boolean mIsOnlyCanClick;
   private boolean mIsOperatorPlay;
   private boolean mIsVipRetry;
   private LockPortraitListener mLockPortraitListener;
   private AliyunVodPlayerView.NetConnectedListener mNetConnectedListener;
   private NetWatchdog mNetWatchdog;
   public AliyunVodPlayerView.OnClickVideoListener mOnClickVideoListener;
   private ControlView.OnControlViewHideListener mOnControlViewHideListener;
   private ControlView.OnControlViewShowOrHideListener mOnControlViewShowOrHideListener;
   private AliyunVodPlayerView.OnFinishListener mOnFinishListener;
   private AliyunVodPlayerView.OnNetChangeListener mOnNetChangeListener;
   private AliyunVodPlayerView.OnRePlayClickListener mOnRePlayClickListener;
   private AliyunVodPlayerView.OnScreenBrightnessListener mOnScreenBrightnessListener;
   private AliyunVodPlayerView.OnScreenCostingVideoCompletionListener mOnScreenCostingVideoCompletionListener;
   private AliyunVodPlayerView.OnSoftKeyHideListener mOnSoftKeyHideListener;
   private OnStoppedListener mOnStoppedListener;
   private TrailersView.OnTrailerViewClickListener mOnTrailerViewClickListener;
   private OrientationWatchDog mOrientationWatchDog;
   private OnAutoPlayListener mOutAutoPlayListener;
   private OnCompletionListener mOutCompletionListener;
   private OnErrorListener mOutErrorListener;
   private OnRenderingStartListener mOutFirstFrameStartListener;
   private OnInfoListener mOutInfoListener;
   private OnSeiDataListener mOutOnSeiDataListener;
   private ControlView.OnShowMoreClickListener mOutOnShowMoreClickListener;
   private TipsView.OnTipClickListener mOutOnTipClickListener;
   private OnTipsViewBackClickListener mOutOnTipsViewBackClickListener;
   private OnTrackChangedListener mOutOnTrackChangedListener;
   private ControlView.OnTrackInfoClickListener mOutOnTrackInfoClickListener;
   private OnTrackReadyListener mOutOnTrackReadyListener;
   private OnVerifyTimeExpireCallback mOutOnVerifyStsCallback;
   private OnPreparedListener mOutPreparedListener;
   private AliyunVodPlayerView.OnTimeExpiredErrorListener mOutTimeExpiredErrorListener;
   private OnSeekCompleteListener mOuterSeekCompleteListener;
   private int mPlayerState;
   private QualityView mQualityView;
   private int mScreenBrightness;
   private int mScreenCostingVolume;
   private int mSeekToCurrentPlayerPosition;
   private int mSeekToPosition;
   private long mSourceDuration;
   private int mSourceSeekToPosition;
   private MediaInfo mSourceVideoMediaInfo;
   private SpeedView mSpeedView;
   private int mStartScreenCostingPosition;
   private SubtitleView mSubtitleView;
   private SurfaceView mSurfaceView;
   private ThumbnailHelper mThumbnailHelper;
   private boolean mThumbnailPrepareSuccess;
   private ThumbnailView mThumbnailView;
   private TipsView mTipsView;
   private TrailersView mTrailersView;
   private long mVideoBufferedPosition;
   private AliyunVodPlayerView.VodPlayerHandler mVodPlayerHandler;
   private ImageView mWaterMark;
   private boolean needToSeek;
   private long oldVideoPosition;
   private AliyunVodPlayerView.OnPlayStateBtnClickListener onPlayStateBtnClickListener;
   private AliyunVodPlayerView.OnSeekStartListener onSeekStartListener;
   private AliyunVodPlayerView.OnOrientationChangeListener orientationChangeListener;
   private String playDomainAcc;
   private int radius;
   private boolean showGestureDialog;
   private AliyunVodPlayerView.VodPlayerLoadEndHandler vodPlayerLoadEndHandler;

   public AliyunVodPlayerView(Context var1) {
   }

   public AliyunVodPlayerView(Context var1, int var2) {
   }

   public AliyunVodPlayerView(Context var1, AttributeSet var2) {
   }

   public AliyunVodPlayerView(Context var1, AttributeSet var2, int var3) {
   }

   private void addSubView(View var1) {
   }

   private void addSubViewBelow(View var1, View var2) {
   }

   private void addSubViewByBottom(View var1) {
   }

   private void addSubViewByCenter(View var1) {
   }

   private void addSubViewByWrap(View var1) {
   }

   private void addSubViewHeightWrap(View var1) {
   }

   private void advVideoPlayerLoadingBegin() {
   }

   private void advVideoPlayerLoadingProgress(int var1) {
   }

   private void advVideoPlayerOnVideoRenderingStart() {
   }

   private void advVideoPlayerStateChanged(int var1) {
   }

   private void bringViewToFront(View var1) {
   }

   private void changedToLandForwardScape(boolean var1) {
   }

   private void changedToLandReverseScape(boolean var1) {
   }

   private void changedToPortrait(boolean var1) {
   }

   private void clearAllSource() {
   }

   private String getPostUrl(String var1) {
      return null;
   }

   private String getTitle(String var1) {
      return null;
   }

   private void hideErrorTipView() {
   }

   private void hideGestureAndControlViews() {
   }

   private void hideSystemUI() {
   }

   private void hideThumbnailView() {
   }

   private void initAliVcPlayer() {
   }

   private void initControlView() {
   }

   private void initCoverView() {
   }

   private void initGestureDialogManager() {
   }

   private void initGestureView() {
   }

   private void initGuideView() {
   }

   private void initNetWatchdog() {
   }

   private void initOrientationWatchdog() {
   }

   private void initQualityView() {
   }

   private void initSpeedView() {
   }

   private void initSubtitleView() {
   }

   private void initThumbnailView() {
   }

   private void initTipsView() {
   }

   private void initTrailersView() {
   }

   private void initVideoView() {
   }

   private void initWaterMark() {
   }

   private void isAutoAccurate(long var1) {
   }

   private boolean isLocalSource() {
      return false;
   }

   private void on4GToWifi() {
   }

   private void onAdvBackImageViewClickListener() {
   }

   private void onNetDisconnected() {
   }

   private void onSeiData(int var1, byte[] var2, byte[] var3) {
   }

   private void onSubtitleHide(long var1) {
   }

   private void onSubtitleShow(long var1, String var3) {
   }

   private void onTrackReady(MediaInfo var1) {
   }

   private Status onVerifySts(StsInfo var1) {
      return null;
   }

   private void onVideoRendered(long var1, long var3) {
   }

   private void onWifiTo4G() {
   }

   private void preapreAdvVidSts(VidSts var1) {
   }

   private void prepareAuth(VidAuth var1) {
   }

   private void prepareLiveSts(LiveSts var1) {
   }

   private void prepareLocalSource(UrlSource var1) {
   }

   private void prepareLocalSource(UrlSource var1, boolean var2) {
   }

   private void prepareMps(VidMps var1) {
   }

   private void prepareVidsts(VidSts var1) {
   }

   private void realySeekToFunction(int var1, boolean var2) {
   }

   private void requestBitmapByPosition(int var1) {
   }

   private void reset() {
   }

   private void resumePlayerState() {
   }

   private void savePlayerState() {
   }

   private void setWaterMarkPosition(AliyunScreenMode var1) {
   }

   private boolean show4gTips() {
      return false;
   }

   private void showThumbnailView() {
   }

   private void showVideoFunction() {
   }

   private void sourceVideoPlayerCompletion() {
   }

   private void sourceVideoPlayerInfo(InfoBean var1) {
   }

   private void sourceVideoPlayerLoadingBegin() {
   }

   private void sourceVideoPlayerLoadingEnd() {
   }

   private void sourceVideoPlayerLoadingProgress(int var1) {
   }

   private void sourceVideoPlayerOnVideoRenderingStart() {
   }

   private void sourceVideoPlayerPrepared() {
   }

   private void sourceVideoPlayerSeekComplete() {
   }

   private void sourceVideoPlayerStateChanged(int var1) {
   }

   private void sourceVideoPlayerTrackInfoChangedFail(TrackInfo var1, ErrorInfo var2) {
   }

   private void sourceVideoPlayerTrackInfoChangedSuccess(TrackInfo var1) {
   }

   private void sourceVideoSnapShot(Bitmap var1, int var2, int var3) {
   }

   public ControlView addCustomControlView() {
      return null;
   }

   public TipsView addCustomTipsView() {
      return null;
   }

   public void backClick() {
   }

   public void bringSurfaceViewToFront() {
   }

   public void changeScreenMode(AliyunScreenMode var1, boolean var2) {
   }

   public int changeSeekPosition(int var1) {
      return 0;
   }

   public void changeSpeed(float var1) {
   }

   public void changeSpeed(SpeedValue var1) {
   }

   public void clearFrameWhenStop(boolean var1) {
   }

   public long currentMaxPosition() {
      return 0L;
   }

   public TrackInfo currentTrack(Type var1) {
      return null;
   }

   public void customControlViewLisener() {
   }

   public void customGestureViewLisener() {
   }

   public void disableNativeLog() {
   }

   public void disableScreenListener() {
   }

   public void enableCache(long var1, String var3, int var4) {
   }

   public void enableNativeLog() {
   }

   public void forceToPortrait() {
   }

   public int getBufferPercentage() {
      return 0;
   }

   public MediaInfo getCurrentMediaInfo() {
      return null;
   }

   public long getCurrentPosition() {
      return 0L;
   }

   public float getCurrentSpeed() {
      return 0.0F;
   }

   public float getCurrentVolume() {
      return 0.0F;
   }

   public int getDuration() {
      return 0;
   }

   public IPlayerView getIPlayerView() {
      return null;
   }

   public LockPortraitListener getLockPortraitMode() {
      return null;
   }

   public MediaInfo getMediaInfo() {
      return null;
   }

   public PlayerConfig getPlayerConfig() {
      return null;
   }

   public int getPlayerState() {
      return 0;
   }

   public SurfaceView getPlayerView() {
      return null;
   }

   public String getSDKVersion() {
      return null;
   }

   public ScaleMode getScaleMode() {
      return null;
   }

   public int getScreenBrightness() {
      return 0;
   }

   public int getScreenCostingVolume() {
      return 0;
   }

   public AliyunScreenMode getScreenMode() {
      return null;
   }

   public int getTargetPosition(long var1, long var3, long var5) {
      return 0;
   }

   public View getTitleMore() {
      return null;
   }

   public int getTotalDuration() {
      return 0;
   }

   public void hideBackBtn(boolean var1) {
   }

   public void hideCoverView(boolean var1) {
   }

   public void hideGuideView(boolean var1) {
   }

   public void hideScreenModeBtn(boolean var1) {
   }

   public boolean isControlViewVisible() {
      return false;
   }

   public boolean isInSeek() {
      return false;
   }

   public boolean isLoop() {
      return false;
   }

   public boolean isPlaying() {
      return false;
   }

   public void lockScreen(boolean var1) {
   }

   public void needOnlyFullScreenPlay(boolean var1) {
   }

   public void onDestroy() {
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      return false;
   }

   public void onResume() {
   }

   public void onStop() {
   }

   public AliyunScreenMode orientation() {
      return null;
   }

   public void pause() {
   }

   public void prepare() {
   }

   public void rePlay() {
   }

   public void reTry() {
   }

   public void reload() {
   }

   public void seekTo(int var1) {
   }

   public void seekTo(int var1, boolean var2) {
   }

   public void seekTo(long var1) {
   }

   public void selectAutoBitrateTrack() {
   }

   public void selectTrack(TrackInfo var1) {
   }

   public void setAuthInfo(VidAuth var1) {
   }

   public void setAutoPlay(boolean var1) {
   }

   public void setBackToFinish(boolean var1) {
   }

   public void setCacheConfig(CacheConfig var1) {
   }

   public void setCanUseOnlyByMaxPosition(boolean var1) {
   }

   public void setCirclePlay(boolean var1) {
   }

   public void setControlBarCanShow(boolean var1) {
   }

   public void setCoverScaleType(ScaleType var1) {
   }

   public void setCoverViewImageUrl(String var1) {
   }

   public void setCurrentVolume(float var1) {
   }

   public void setEnableHardwareDecoder(boolean var1) {
   }

   public void setIPlayerView(IPlayerView var1) {
   }

   public void setIRenderPlayerView(IRenderPlayerView var1) {
   }

   public void setLiveStsDataSource(LiveSts var1) {
   }

   public void setLocalSource(UrlSource var1) {
   }

   public void setLocalSource(UrlSource var1, boolean var2) {
   }

   public void setLockPortraitMode(LockPortraitListener var1) {
   }

   public void setLoop(boolean var1) {
   }

   public void setMultiWindow(boolean var1) {
   }

   public void setMute(boolean var1) {
   }

   public void setNetConnectedListener(AliyunVodPlayerView.NetConnectedListener var1) {
   }

   public void setOldVideoPosition(int var1) {
   }

   public void setOnAutoPlayListener(OnAutoPlayListener var1) {
   }

   public void setOnClickVideoListener(AliyunVodPlayerView.OnClickVideoListener var1) {
   }

   public void setOnCompletionListener(OnCompletionListener var1) {
   }

   public void setOnControlViewHideListener(ControlView.OnControlViewHideListener var1) {
   }

   public void setOnControlViewShowOrHideListener(ControlView.OnControlViewShowOrHideListener var1) {
   }

   public void setOnErrorListener(OnErrorListener var1) {
   }

   public void setOnFinishListener(AliyunVodPlayerView.OnFinishListener var1) {
   }

   public void setOnFirstFrameStartListener(OnRenderingStartListener var1) {
   }

   public void setOnInfoListener(OnInfoListener var1) {
   }

   public void setOnLoadingListener(OnLoadingStatusListener var1) {
   }

   public void setOnNetChangeListener(AliyunVodPlayerView.OnNetChangeListener var1) {
   }

   public void setOnPlayStateBtnClickListener(AliyunVodPlayerView.OnPlayStateBtnClickListener var1) {
   }

   public void setOnPreparedListener(OnPreparedListener var1) {
   }

   public void setOnRePlayClickListener(AliyunVodPlayerView.OnRePlayClickListener var1) {
   }

   public void setOnScreenBrightness(AliyunVodPlayerView.OnScreenBrightnessListener var1) {
   }

   public void setOnScreenCostingVideoCompletionListener(AliyunVodPlayerView.OnScreenCostingVideoCompletionListener var1) {
   }

   public void setOnSeekCompleteListener(OnSeekCompleteListener var1) {
   }

   public void setOnSeekStartListener(AliyunVodPlayerView.OnSeekStartListener var1) {
   }

   public void setOnShowMoreClickListener(ControlView.OnShowMoreClickListener var1) {
   }

   public void setOnStoppedListener(OnStoppedListener var1) {
   }

   public void setOnTimeExpiredErrorListener(AliyunVodPlayerView.OnTimeExpiredErrorListener var1) {
   }

   public void setOnTipClickListener(TipsView.OnTipClickListener var1) {
   }

   public void setOnTipsViewBackClickListener(OnTipsViewBackClickListener var1) {
   }

   public void setOnTrackChangedListener(OnTrackChangedListener var1) {
   }

   public void setOnTrackInfoClickListener(ControlView.OnTrackInfoClickListener var1) {
   }

   public void setOnTrackReadyListener(OnTrackReadyListener var1) {
   }

   public void setOnTrailerViewClickListener(TrailersView.OnTrailerViewClickListener var1) {
   }

   public void setOnVideoSizeChangedListener(OnVideoSizeChangedListener var1) {
   }

   public void setOnlyCanClick(boolean var1) {
   }

   public void setOperatorPlay(boolean var1) {
   }

   public void setOrientationChangeListener(AliyunVodPlayerView.OnOrientationChangeListener var1) {
   }

   public void setOutOnSeiDataListener(OnSeiDataListener var1) {
   }

   public void setOutOnVerifyStsCallback(OnVerifyTimeExpireCallback var1) {
   }

   public void setPlayDomain(String var1) {
   }

   public void setPlayDomainAcc(String var1) {
   }

   public void setPlayerConfig(PlayerConfig var1) {
   }

   public void setRenderMirrorMode(MirrorMode var1) {
   }

   public void setRenderRotate(RotateMode var1) {
   }

   public void setScaleMode(ScaleMode var1) {
   }

   public void setScreenBrightness(int var1) {
   }

   public void setScreenCostingVolume(int var1) {
   }

   public void setScreenLockBtnHide(boolean var1) {
   }

   public void setSeekbarEnable(boolean var1) {
   }

   public void setShowGestureDialog(boolean var1) {
   }

   public void setSoftKeyHideListener(AliyunVodPlayerView.OnSoftKeyHideListener var1) {
   }

   public void setStartTime(long var1, SeekMode var3) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public void setTitleBarCanShow(boolean var1) {
   }

   public void setTitleView(String var1) {
   }

   public void setTrailerTime(int var1) {
   }

   public void setVerticalDistanceEnable(boolean var1) {
   }

   public void setVidMps(VidMps var1) {
   }

   public void setVidSts(VidSts var1) {
   }

   public void showErrorTipView(int var1, String var2, String var3) {
   }

   public void showMoreBtn(boolean var1) {
   }

   public void showReplay() {
   }

   public void snapShot() {
   }

   public void sourceVideoPlayerError(ErrorInfo var1) {
   }

   public void start() {
   }

   public void startNetWatch() {
   }

   public void startOrientationWatchDog() {
   }

   public void stop() {
   }

   public void stopNetWatch() {
   }

   public void stopOrientationWatchDog() {
   }

   public void switchPlayerState() {
   }

   public void updateAuthInfo(VidAuth var1) {
   }

   public void updateCoverViewTitle(String var1) {
   }

   public void updateStsInfo(StsInfo var1) {
   }

   private static class InnerOrientationListener implements OrientationWatchDog.OnOrientationListener {
      private WeakReference<AliyunVodPlayerView> playerViewWeakReference;

      public InnerOrientationListener(AliyunVodPlayerView var1) {
      }

      @Override
      public void changedToLandForwardScape(boolean var1) {
      }

      @Override
      public void changedToLandReverseScape(boolean var1) {
      }

      @Override
      public void changedToPortrait(boolean var1) {
      }
   }

   private static class MyNetChangeListener implements NetWatchdog.NetChangeListener {
      private WeakReference<AliyunVodPlayerView> viewWeakReference;

      public MyNetChangeListener(AliyunVodPlayerView var1) {
      }

      @Override
      public void on4GToWifi() {
      }

      @Override
      public void onNetDisconnected() {
      }

      @Override
      public void onWifiTo4G() {
      }
   }

   private class MyNetConnectedListener implements NetWatchdog.NetConnectedListener {
      final AliyunVodPlayerView this$0;

      public MyNetConnectedListener(AliyunVodPlayerView var1, AliyunVodPlayerView var2) {
      }

      @Override
      public void onNetUnConnected() {
      }

      @Override
      public void onReNetConnected(boolean var1) {
      }
   }

   public interface NetConnectedListener {
      void onNetUnConnected();

      void onReNetConnected(boolean var1);
   }

   public interface OnClickVideoListener {
      void clickVideoListener();
   }

   public interface OnFinishListener {
      void onFinishClick();
   }

   public interface OnNetChangeListener {
      void on4GToWifi();

      void onWifiTo4G();
   }

   public interface OnOrientationChangeListener {
      void orientationChange(boolean var1, AliyunScreenMode var2);
   }

   public interface OnPlayStateBtnClickListener {
      void onPlayBtnClick(int var1);
   }

   public interface OnRePlayClickListener {
      void onRePlay();
   }

   public interface OnScreenBrightnessListener {
      void onScreenBrightness(int var1);
   }

   public interface OnScreenCostingVideoCompletionListener {
      void onScreenCostingVideoCompletion();
   }

   public interface OnSeekStartListener {
      void onSeekStart(int var1);
   }

   public interface OnSoftKeyHideListener {
      void onClickPaint();

      void softKeyHide();
   }

   public interface OnTimeExpiredErrorListener {
      void onTimeExpiredError();
   }

   private static class VideoPlayerCompletionListener implements OnCompletionListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerCompletionListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onCompletion() {
      }
   }

   private static class VideoPlayerErrorListener implements OnErrorListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerErrorListener(AliyunVodPlayerView var1) {
      }

      public void onError(ErrorInfo var1) {
      }
   }

   private static class VideoPlayerInfoListener implements OnInfoListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerInfoListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onInfo(InfoBean var1) {
      }
   }

   private static class VideoPlayerLoadingStatusListener implements OnLoadingStatusListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerLoadingStatusListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onLoadingBegin() {
      }

      public void onLoadingEnd() {
      }

      public void onLoadingProgress(int var1, float var2) {
      }
   }

   private static class VideoPlayerOnSeekCompleteListener implements OnSeekCompleteListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerOnSeekCompleteListener(AliyunVodPlayerView var1) {
      }

      public void onSeekComplete() {
      }
   }

   private static class VideoPlayerOnSeiDataListener implements OnSeiDataListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerOnSeiDataListener(AliyunVodPlayerView var1) {
      }

      public void onSeiData(int var1, byte[] var2, byte[] var3) {
      }
   }

   private static class VideoPlayerOnSnapShotListener implements OnSnapShotListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerOnSnapShotListener(AliyunVodPlayerView var1) {
      }

      public void onSnapShot(Bitmap var1, int var2, int var3) {
      }
   }

   private static class VideoPlayerOnTrackReadyListenner implements OnTrackReadyListener {
      public WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerOnTrackReadyListenner(AliyunVodPlayerView var1) {
      }

      public void onTrackReady(MediaInfo var1) {
      }
   }

   private static class VideoPlayerOnVerifyStsCallback implements OnVerifyTimeExpireCallback {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerOnVerifyStsCallback(AliyunVodPlayerView var1) {
      }

      public Status onVerifyAuth(VidAuth var1) {
         return null;
      }

      public Status onVerifySts(StsInfo var1) {
         return null;
      }
   }

   public static class VideoPlayerPreparedListener implements OnPreparedListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerPreparedListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onPrepared() {
      }
   }

   private static class VideoPlayerRenderedListener implements OnVideoRenderedListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerRenderedListener(AliyunVodPlayerView var1) {
      }

      public void onVideoRendered(long var1, long var3) {
      }
   }

   private static class VideoPlayerRenderingStartListener implements OnRenderingStartListener {
      private boolean isAdvPlayer;
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerRenderingStartListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onRenderingStart() {
      }
   }

   private static class VideoPlayerStateChangedListener implements OnStateChangedListener {
      private boolean isAdvPlayer;
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerStateChangedListener(AliyunVodPlayerView var1, boolean var2) {
      }

      public void onStateChanged(int var1) {
      }
   }

   private static class VideoPlayerSubtitleDeisplayListener implements OnSubtitleDisplayListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerSubtitleDeisplayListener(AliyunVodPlayerView var1) {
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

   private static class VideoPlayerTrackChangedListener implements OnTrackChangedListener {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VideoPlayerTrackChangedListener(AliyunVodPlayerView var1) {
      }

      public void onChangedFail(TrackInfo var1, ErrorInfo var2) {
      }

      public void onChangedSuccess(TrackInfo var1) {
      }
   }

   private static class VodPlayerHandler extends Handler {
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VodPlayerHandler(AliyunVodPlayerView var1) {
      }

      public void handleMessage(Message var1) {
      }
   }

   private static class VodPlayerLoadEndHandler extends Handler {
      private boolean intentPause;
      private WeakReference<AliyunVodPlayerView> weakReference;

      public VodPlayerLoadEndHandler(AliyunVodPlayerView var1) {
      }

      public void handleMessage(Message var1) {
      }
   }
}
