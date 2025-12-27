package com.tpln.audiovisual.ui.activity

import android.animation.AnimatorSet
import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.player.IPlayer.OnSeekCompleteListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tope365.readapp.audiovisual.ui.video.QIMNewAliyunVodPlayerView
import com.tpln.audiovisual.GameVideoCacheMode
import com.tpln.audiovisual.databinding.ActivityAudioVisualVideoV4Binding
import com.tpln.audiovisual.model.EpisodeDetailMode
import com.tpln.audiovisual.model.ReadingDataVo
import com.tpln.audiovisual.ui.assistant.AssistantAudioVisualVideo
import com.tpln.audiovisual.ui.databases.VideoRecordV4
import com.tpln.audiovisual.ui.dialog.TicketDialog
import com.tpln.audiovisual.ui.dialog.VolumeDialog
import com.tpln.audiovisual.ui.utils.VolumeChangeUtil
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel
import com.tpln.audiovisual.viewmodel.FollowReadViewModel
import com.tpln.audiovisual.viewmodel.FollowReadViewModel.Res
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.EnCommonTipsDialog
import com.tpln.view.dialog.MedSkipDialog
import com.tpln.webview.HomeKeyReceiver
import java.util.concurrent.Semaphore
import java.util.concurrent.atomic.AtomicInteger
import me.jessyan.autosize.internal.CancelAdapt

@Route(name = "视听视频主页", path = "/audiovisual/start_play")
class AudioVisualVideoActivityV4 : UiStateActivity<ActivityAudioVisualVideoV4Binding>, CancelAdapt {
   private final val COUNT_DOWN_TIME: Int
   private final val COUNT_DOWN_TYPE1: Int
   private final val COUNT_UP_TYPE2: Int
   private final val TAG: String
   private final val TIMER_DELAY_TIME: Int
   private final var enableNativeLog: Boolean
   private final var isGuideShowing: Int
   private final var isInitOk: Boolean
   private final var lastPts: Long
   private final var mAgeLessTwo: Boolean
   private final val mAssistant: AssistantAudioVisualVideo
      private final get() {
         return null;
      }

   private final var mAudioPlayer: MediaPlayer?
   private final var mAudioSource: String
   private final var mBeforeSrtEndPts: Long
   private final var mBtnContinue: TextView?
   private final var mBtnKnown: TextView?
   private final var mBtnSexAnimatorSet: AnimatorSet?
   public final var mCacheMode: GameVideoCacheMode
      internal set
   private final var mClickPauseBtn: Boolean
   private final var mCurrentDialogStatus: Int
   private final var mCurrentPass: Int
   private final var mCurrentProgress: Long
   private final var mCurrentSendType: Int
   private final var mCurrentSrtEndPts: Long
   private final var mCurrentSrtIndex: Int
   private final var mCurrentSrtStartPts: Long
   private final val mDownSrtViewModel: FollowReadViewModel
      private final get() {
         return null;
      }

   private final var mExitDialog: TicketDialog?
   private final var mExitType: Int
   private final var mFlagCanNext: Boolean
   private final var mFlagFinishedVideoPart: Boolean
   private final var mFlagHasStart: Boolean
   private final lateinit var mGameEntryStepData: EpisodeDetailMode
   private final var mGuideShowed: Boolean
   private final var mHomeKeyReceiver: HomeKeyReceiver?
   private final val mInValidTime: AtomicInteger
   private final var mIsFavorite: Int
   private final var mIsOpeningOtherPage: Boolean
   private final var mIsPrepared: Boolean
   private final var mLastVideoPosition: Long
   private final val mLock: Semaphore
   public final var mMedSkipDialog: MedSkipDialog?
      internal set
   private final var mNetChangeWatcher: NetChangeWatcher?
   public final var mNetWifiDialog: EnCommonTipsDialog?
      internal set
   private final var mNextGuideDialog: TicketDialog?
   private final var mNextSrtStartPts: Long
   private final var mNoClickDialog: Dialog?
   private final val mPlannerReceiver: BroadcastReceiver
   private final var mPlayEndTime: Long
   private final var mPlayStartTime: Long
   private final var mPlayStatusWhenPause: Boolean
   private final var mPlayTime: Long
   private final var mPrePageOrientation: Int
   private final val mRetrySettlementMax: Int
   private final var mRetrySettlementTimes: Int
   private final var mScreenStatusController: ScreenStatusListener?
   private final val mSmartService: SmartGoHomeService?
      private final get() {
         return null;
      }

   private final val mSrtList: MutableList<ReadingDataVo>
   private final var mTotalInValidTime: Long
   private final var mTotalStudyTime: Long
   private final var mTvCountDown: TextView?
   private final var mTvCountUp: TextView?
   public final var mUsePreloadAndResAvailable: Boolean
      internal set
   private final var mVideoChangeModeDialog: TicketDialog?
   private final var mVideoUrl: String
   private final val mViewModel: AudioVisualGameViewModel
      private final get() {
         return null;
      }

   private final var mVolumeChangeUtil: VolumeChangeUtil?
   private final var mVolumeDialog: VolumeDialog?
   private final var onResumeTimes: Int
   private final var qimVideoAliyun: QIMNewAliyunVodPlayerView?
   private final val receiver: BroadcastReceiver


   private fun backToMedHome() {
   }

   private fun backVideo() {
   }

   private fun checkGuide() {
   }

   @JvmStatic
   fun `checkGuide$lambda-10$lambda-9`(var0: AudioVisualVideoActivityV4) {
   }

   @JvmStatic
   fun `checkGuide$lambda-8`(var0: AudioVisualVideoActivityV4) {
   }

   private fun clickNext(changeMode: Int?) {
   }

   private fun clickSendDelayed() {
   }

   private fun completeOnce() {
   }

   private fun dealEpisodeData(episodeDetailMode: EpisodeDetailMode) {
   }

   private fun delInvalidCacheLog() {
   }

   private fun downLoadSrt(entryStepData: EpisodeDetailMode?) {
   }

   private fun exitBindTrack() {
   }

   private fun findCurrentSrt(pts: Long) {
   }

   private fun firstPrepared(skipAutoPlay: Boolean) {
   }

   @JvmStatic
   fun `firstPrepared$lambda-19`(var0: Boolean, var1: AudioVisualVideoActivityV4) {
   }

   private fun getExtras() {
   }

   private fun getNextStepData(nextAudioVisualEpisodeId: String?) {
   }

   private fun getValidTime(): Long {
      return 0L;
   }

   private fun getVideoRecordV4(): VideoRecordV4 {
      return null;
   }

   private fun hideBottomUIMenu() {
   }

   private fun hideGuide() {
   }

   private fun hideKeyDown() {
   }

   private fun initIntentData(episodeDetailMode: EpisodeDetailMode?, prePageOrientation: Int) {
   }

   private fun initNoClickDialog() {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: AudioVisualVideoActivityV4, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-22`(var0: AudioVisualVideoActivityV4, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-23`(var0: AudioVisualVideoActivityV4, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-27`(var0: AudioVisualVideoActivityV4, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-31`(var0: AudioVisualVideoActivityV4, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-32`(var0: AudioVisualVideoActivityV4, var1: Res) {
   }

   private fun initPlayer() {
   }

   private fun initPlayerViewListener(player: QIMNewAliyunVodPlayerView) {
   }

   @JvmStatic
   fun `initPlayerViewListener$lambda-5`(var0: QIMNewAliyunVodPlayerView, var1: Boolean) {
   }

   @JvmStatic
   fun `initPlayerViewListener$lambda-6`(var0: AudioVisualVideoActivityV4) {
   }

   private fun initStepData(entryStepData: EpisodeDetailMode) {
   }

   private fun initSysHomeListener() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-2`(var0: View) {
   }

   @JvmStatic
   fun `initView$lambda-3`(var0: View, var1: MotionEvent): Boolean {
      return false;
   }

   private fun isWifi(): Boolean {
      return false;
   }

   private fun needContinuePlay() {
   }

   private fun pauseGame() {
   }

   private fun pauseVideo() {
   }

   private fun playNotification(path: String) {
   }

   @JvmStatic
   fun `playNotification$lambda-12`(var0: AudioVisualVideoActivityV4, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-14`(var0: AudioVisualVideoActivityV4, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-16`(var0: AudioVisualVideoActivityV4, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun registPlannerReceiver() {
   }

   private fun registerScreen() {
   }

   private fun releaseGuideAudio() {
   }

   private fun resetSrtData() {
   }

   private fun resumeGame() {
   }

   private fun setPlayerResource(entryStepData: EpisodeDetailMode) {
   }

   private fun settlementForMedSkip(skipType: String?) {
   }

   private fun showChangeModeDialog() {
   }

   private fun showCurrentSrt(currSrt: ReadingDataVo) {
   }

   private fun showExitDialog() {
   }

   private fun showGuide() {
   }

   @JvmStatic
   fun `showGuide$lambda-11`(var0: AudioVisualVideoActivityV4) {
   }

   private fun showGuideDialog() {
   }

   private fun showMedSkipDialog() {
   }

   private fun showNetErrorDialog() {
   }

   private fun showNoClick() {
   }

   private fun showTipDialog(alertText: String) {
   }

   private fun skipPrePageOrientationFinish() {
   }

   private fun trackGuid() {
   }

   private fun unregisterScreen() {
   }

   public fun bindTrackMedSkipNew(trackCodeParam: String) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun calculateVideoPlayTime(mCurrentPosition: Long) {
   }

   public open fun finish() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun hidLoadingView() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public fun initVolumeListener() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onNewIntent(intent: Intent?) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun onVideoPause() {
   }

   public fun onVideoPlaying() {
   }

   public fun sendVideoLog(type: Int) {
   }

   public open fun sensorsExposure() {
   }

   public open fun sensorsLeave(duration: Long) {
   }

   public fun setListener() {
   }

   public fun showLoadingView() {
   }

   private inner class MySeekCompleteListener : OnSeekCompleteListener {
      AudioVisualVideoActivityV4 this$0;


      public open fun onSeekComplete() {
      }
   }
}
