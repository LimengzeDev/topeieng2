package com.tpln.player.ali.view.control;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.aliyun.player.nativeclass.MediaInfo;
import com.aliyun.player.nativeclass.TrackInfo;
import com.aliyun.player.nativeclass.TrackInfo.Type;
import com.tpln.player.ali.theme.ITheme;
import com.tpln.player.ali.theme.Theme;
import com.tpln.player.ali.utils.AliyunScreenMode;
import com.tpln.player.ali.view.function.AdvVideoView;
import com.tpln.player.ali.view.function.MutiSeekBarView;
import com.tpln.player.ali.view.interfaces.ViewAction;
import java.lang.ref.WeakReference;
import java.util.List;

public class ControlView extends RelativeLayout implements ViewAction, ITheme {
   private static final int DELAY_TIME = 5000;
   private static final String TAG = ControlView.class.getSimpleName();
   private static final int WHAT_HIDE = 0;
   private long clickBackTime;
   private long clickModeTime;
   private FrameLayout flControlView;
   private boolean isCanSeekByMaxPosition;
   private boolean isHidingScreenLockBtn;
   private boolean isMtsSource;
   public boolean isSeekbarTouching;
   private long mAdvDuration;
   private MutiSeekBarView.AdvPosition mAdvPosition;
   private int mAdvVideoPosition;
   public MediaInfo mAliyunMediaInfo;
   public AliyunScreenMode mAliyunScreenMode;
   private TextView mAudioTextView;
   private List<TrackInfo> mAudioTrackInfoList;
   private TextView mBitrateTextView;
   private List<TrackInfo> mBitrateTrackInfoList;
   public View mControlBar;
   private boolean mControlBarCanShow;
   private String mCurrentQuality;
   private AdvVideoView.VideoState mCurrentVideoState;
   private TextView mDefinitionTextView;
   private List<TrackInfo> mDefinitionTrackInfoList;
   private boolean mForceQuality;
   private boolean mHideBackBtn;
   private ControlView.HideHandler mHideHandler;
   private boolean mHideModeBtn;
   private ViewAction.HideType mHideType;
   private boolean mInScreenCosting;
   public Button mLargeChangeQualityBtn;
   public TextView mLargeDurationText;
   public View mLargeInfoBar;
   public TextView mLargePositionText;
   public SeekBar mLargeSeekbar;
   private boolean mMarqueeShow;
   private int mMediaDuration;
   private int mMutiSeekBarCurrentProgress;
   private ControlView.OnBackClickListener mOnBackClickListener;
   private ControlView.OnControlViewHideListener mOnControlViewHideListener;
   private ControlView.OnControlViewShowOrHideListener mOnControlViewShowOrHideListener;
   private ControlView.OnDLNAControlListener mOnDLNAControlListener;
   private ControlView.OnInputDanmakuClickListener mOnInputDanmakuClickListener;
   private ControlView.OnPlayStateClickListener mOnPlayStateClickListener;
   private ControlView.OnQualityBtnClickListener mOnQualityBtnClickListener;
   private ControlView.OnScreenLockClickListener mOnScreenLockClickListener;
   private ControlView.OnScreenModeClickListener mOnScreenModeClickListener;
   private ControlView.OnScreenRecoderClickListener mOnScreenRecoderClickListener;
   private ControlView.OnScreenShotClickListener mOnScreenShotClickListener;
   public ControlView.OnSeekListener mOnSeekListener;
   private ControlView.OnShowMoreClickListener mOnShowMoreClickListener;
   private ControlView.OnTrackInfoClickListener mOnTrackInfoClickListener;
   public ControlView.PlayState mPlayState;
   public ImageView mPlayStateBtn;
   private TextView mScreenCostExitTextView;
   private LinearLayout mScreenCostLinearLayout;
   private TextView mScreenCostStateTextView;
   public ImageView mScreenLockBtn;
   public boolean mScreenLocked;
   public ImageView mScreenModeBtn;
   public ImageView mScreenModeLargeBtn;
   public TextView mSmallDurationText;
   public View mSmallInfoBar;
   public TextView mSmallPositionText;
   public SeekBar mSmallSeekbar;
   private long mSourceDuration;
   private TextView mSubtitleTextView;
   private List<TrackInfo> mSubtitleTrackInfoList;
   Theme mTheme;
   private View mTitleBar;
   private boolean mTitleBarCanShow;
   public TextView mTitleMore;
   public ImageView mTitlebarBackBtn;
   public TextView mTitlebarText;
   private LinearLayout mTrackLinearLayout;
   public int mVideoBufferPosition;
   public int mVideoPosition;
   private int oldVideoPosition;
   private RelativeLayout rlControlView;

   public ControlView(Context var1) {
   }

   public ControlView(Context var1, AttributeSet var2) {
   }

   public ControlView(Context var1, AttributeSet var2, int var3) {
   }

   private long currentMaxPosition() {
      return 0L;
   }

   private void findAllViews(View var1) {
   }

   private List<TrackInfo> getTrackInfoListWithTrackInfoType(Type var1) {
      return null;
   }

   private void hideDelayed() {
   }

   private void hideQualityDialog() {
   }

   private void init() {
   }

   private boolean isVideoPositionInEnd(int var1) {
      return false;
   }

   private boolean isVideoPositionInMiddle(int var1) {
      return false;
   }

   private boolean isVideoPositionInStart(int var1) {
      return false;
   }

   private void judgeCurrentPlayingVideo() {
   }

   private void setViewListener() {
   }

   private void updateSeekBarTheme() {
   }

   public void closeAutoHide() {
   }

   public void customViewListener() {
   }

   public void exitScreenCost() {
   }

   public void findCustomViews() {
   }

   public int getLayoutId() {
      return 0;
   }

   public int getMutiSeekBarCurrentProgress() {
      return 0;
   }

   public View getTitleMore() {
      return null;
   }

   public int getVideoPosition() {
      return 0;
   }

   @Override
   public void hide(ViewAction.HideType var1) {
   }

   public void hideBackBtn(boolean var1) {
   }

   public void hideNativeSeekBar() {
   }

   public void hideScreenModeBtn(boolean var1) {
   }

   public boolean isNeedToPause(int var1, int var2) {
      return false;
   }

   protected void onVisibilityChanged(@Nullable View var1, int var2) {
   }

   public void openAutoHide() {
   }

   @Override
   public void reset() {
   }

   public void setAdvVideoPosition(int var1, int var2) {
   }

   @SuppressLint({"SetTextI18n"})
   public void setAdvVideoTotalDuration() {
   }

   public void setCanUseOnlyByMaxPosition(boolean var1) {
   }

   public void setControlBarCanShow(boolean var1) {
   }

   public void setCurrentQuality(String var1) {
   }

   public void setForceQuality(boolean var1) {
   }

   public void setHideType(ViewAction.HideType var1) {
   }

   public void setInScreenCosting(boolean var1) {
   }

   public void setIsMtsSource(boolean var1) {
   }

   public void setMediaInfo(MediaInfo var1, String var2) {
   }

   public void setMutiSeekBarInfo(long var1, long var3, MutiSeekBarView.AdvPosition var5) {
   }

   public void setOldVideoPosition(int var1) {
   }

   public void setOnBackClickListener(ControlView.OnBackClickListener var1) {
   }

   public void setOnControlViewHideListener(ControlView.OnControlViewHideListener var1) {
   }

   public void setOnControlViewShowOrHideListener(ControlView.OnControlViewShowOrHideListener var1) {
   }

   public void setOnDLNAControlListener(ControlView.OnDLNAControlListener var1) {
   }

   public void setOnInputDanmakuClickListener(ControlView.OnInputDanmakuClickListener var1) {
   }

   public void setOnPlayStateClickListener(ControlView.OnPlayStateClickListener var1) {
   }

   public void setOnQualityBtnClickListener(ControlView.OnQualityBtnClickListener var1) {
   }

   public void setOnScreenLockClickListener(ControlView.OnScreenLockClickListener var1) {
   }

   public void setOnScreenModeClickListener(ControlView.OnScreenModeClickListener var1) {
   }

   public void setOnScreenRecoderClickListener(ControlView.OnScreenRecoderClickListener var1) {
   }

   public void setOnScreenShotClickListener(ControlView.OnScreenShotClickListener var1) {
   }

   public void setOnSeekListener(ControlView.OnSeekListener var1) {
   }

   public void setOnShowMoreClickListener(ControlView.OnShowMoreClickListener var1) {
   }

   public void setOnTrackInfoClickListener(ControlView.OnTrackInfoClickListener var1) {
   }

   public void setOtherEnable(boolean var1) {
   }

   public void setPlayState(ControlView.PlayState var1) {
   }

   public void setScreenLockBtnHide(boolean var1) {
   }

   public void setScreenLockStatus(boolean var1) {
   }

   @Override
   public void setScreenModeStatus(AliyunScreenMode var1) {
   }

   public void setSeekbarEnable(boolean var1) {
   }

   @Override
   public void setTheme(Theme var1) {
   }

   public void setTitleBarCanShow(boolean var1) {
   }

   public void setTitleView(String var1) {
   }

   public void setVideoBufferPosition(int var1) {
   }

   public void setVideoPosition(int var1) {
   }

   @Override
   public void show() {
   }

   public void showMoreBtn(boolean var1) {
   }

   public void showNativeSeekBar() {
   }

   public void startScreenCost() {
   }

   public void updataTitleTheme() {
   }

   public void updateAllControlBar() {
   }

   public void updateAllTitleBar() {
   }

   public void updateAllViews() {
   }

   public void updateLargeInfoBar() {
   }

   public void updateMoreBtnTheme() {
   }

   public void updatePlayStateBtn() {
   }

   public void updateScreenCostPlayStateBtn(boolean var1) {
   }

   public void updateScreenLockBtn() {
   }

   public void updateScreenModeBtn() {
   }

   public void updateShowMoreBtn() {
   }

   public void updateSmallInfoBar() {
   }

   public void updateTitleView() {
   }

   public void updateTrackInfoView() {
   }

   private static class HideHandler extends Handler {
      private WeakReference<ControlView> controlViewWeakReference;

      public HideHandler(ControlView var1) {
      }

      public void handleMessage(Message var1) {
      }
   }

   public interface OnBackClickListener {
      void onClick();
   }

   public interface OnControlViewHideListener {
      void onControlViewHide();
   }

   public interface OnControlViewShowOrHideListener {
      void onControlViewShowOrHide(boolean var1);
   }

   public interface OnDLNAControlListener {
      void onChangeQuality();

      void onExit();
   }

   public interface OnInputDanmakuClickListener {
      void onInputDanmakuClick();
   }

   public interface OnPlayStateClickListener {
      void onPlayStateClick();
   }

   public interface OnQualityBtnClickListener {
      void onHideQualityView();

      void onQualityBtnClick(View var1, List<TrackInfo> var2, String var3);
   }

   public interface OnScreenLockClickListener {
      void onClick();
   }

   public interface OnScreenModeClickListener {
      void onClick();
   }

   public interface OnScreenRecoderClickListener {
      void onScreenRecoderClick();
   }

   public interface OnScreenShotClickListener {
      void onScreenShotClick();
   }

   public interface OnSeekListener {
      void onProgressChanged(int var1);

      void onSeekEnd(int var1);

      void onSeekStart(int var1);
   }

   public interface OnShowMoreClickListener {
      void showMore();
   }

   public interface OnTrackInfoClickListener {
      void onAudioClick(List<TrackInfo> var1);

      void onBitrateClick(List<TrackInfo> var1);

      void onDefinitionClick(List<TrackInfo> var1);

      void onSubtitleClick(List<TrackInfo> var1);
   }

   public static enum PlayState {
      NotPlaying,
      Playing;
      private static final ControlView.PlayState[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ControlView.PlayState var0 = new ControlView.PlayState();
         Playing = var0;
         ControlView.PlayState var1 = new ControlView.PlayState();
         NotPlaying = var1;
         $VALUES = new ControlView.PlayState[]{var0, var1};
      }
   }
}
