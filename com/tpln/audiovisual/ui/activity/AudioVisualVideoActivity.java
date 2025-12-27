package com.tpln.audiovisual.ui.activity

import android.animation.AnimatorSet
import android.app.Dialog
import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.aliyun.player.IPlayer.OnCompletionListener
import com.aliyun.player.IPlayer.OnSeekCompleteListener
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tope365.readapp.audiovisual.ui.video.QIMNewAliyunVodPlayerView
import com.tpln.audiovisual.GameVideoCacheMode
import com.tpln.audiovisual.databinding.ActivityAudioVisualVideoV4Binding
import com.tpln.audiovisual.model.AudioVisualGameEntryStepModel
import com.tpln.audiovisual.ui.databases.InitiationRecord
import com.tpln.audiovisual.viewmodel.AudioVisualGameViewModel
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.player.ali.widget.AliyunVodPlayerView.OnPlayStateBtnClickListener
import com.tpln.view.dialog.EnCommonTipsDialog
import java.util.Timer
import java.util.TimerTask
import java.util.concurrent.atomic.AtomicInteger
import me.jessyan.autosize.internal.CancelAdapt

class AudioVisualVideoActivity : UiStateActivity<ActivityAudioVisualVideoV4Binding>, CancelAdapt {
   private final val COUNT_DOWN_TYPE1: Int
   private final val COUNT_DOWN_TYPE1_TIME_DEFAULT: Int
   private final val COUNT_UP_TYPE2: Int
   private final val PLUS_EFFECTIVE_TIME: Int
   private final val TIMER_DELAY: Long
   private final val handler: Handler
   private final val mAge: Int
   private final var mAudioPlayer: MediaPlayer?
   private final var mAudioSource: String
   private final var mBtnContinue: TextView?
   private final var mBtnKnown: TextView?
   private final var mBtnSexAnimatorSet: AnimatorSet?
   private final val mCacheMode: GameVideoCacheMode
   private final var mClKnown: ConstraintLayout?
   private final var mClickPauseBtn: Boolean
   private final var mCurrentDialogStatus: Int
   private final var mCurrentPass: Int
   private final val mEffectiveTime: AtomicInteger
   private final var mEffectiveTimer: Timer?
   private final var mEffectiveTimerTask: TimerTask?
   private final var mFlagFinishedVideoPart: Boolean
   private final lateinit var mGameEntryStepData: AudioVisualGameEntryStepModel
   private final val mInValidTime: AtomicInteger
   private final var mIsCompletion: Boolean
   private final var mIsDeductionAllowed: Boolean
   private final var mIsFavorite: Int
   private final var mIsPrepared: Boolean
   private final var mIsScreenOff: Boolean
   private final var mLastClick: Long
   private final val mLeaveTime: AtomicInteger
   private final var mLeaveTimeCount: Int
   private final var mLeaveTimer: Timer?
   private final var mLeaveTimerTask: TimerTask?
   private final var mLeftTime: Int
   private final var mNetChangeWatcher: NetChangeWatcher?
   public final var mNetWifiDialog: EnCommonTipsDialog?
      internal set
   private final var mNoClickDialog: Dialog?
   private final var mPageIsVisible: Boolean
   private final var mPrePageOrientation: Int
   private final var mScreenStatusController: ScreenStatusListener?
   private final val mSmartService: SmartGoHomeService?
      private final get() {
         return null;
      }

   private final val mStartedVideo: MutableList<Long>
   private final var mTotalLoadingViewInValidTime: Long
   private final var mTotalLoadingViewInValidTimeEnd: Long
   private final var mTotalLoadingViewInValidTimeStart: Long
   private final var mTvCountDown: TextView?
   private final var mTvCountUp: TextView?
   private final var mVideoPaused: Boolean
   private final var mVideoUrl: String
   private final val mViewModel: AudioVisualGameViewModel
      private final get() {
         return null;
      }

   private final var myRunnable: com.tpln.audiovisual.ui.activity.AudioVisualVideoActivity.MyRunnable?
   private final var onResumeTimes: Int
   private final var qimVideoAliyun: QIMNewAliyunVodPlayerView?


   private fun backVideo() {
   }

   private fun checkGuide() {
   }

   @JvmStatic
   fun `checkGuide$lambda-10$lambda-9`(var0: AudioVisualVideoActivity) {
   }

   private fun clickNext() {
   }

   private fun clickSendDelayed() {
   }

   private fun completeOnce(isSuccess: Boolean) {
   }

   private fun firstPrepared() {
   }

   private fun floatAnim(view: View) {
   }

   private fun hideBottomUIMenu() {
   }

   private fun hideGuide() {
   }

   private fun hideKeyDown() {
   }

   private fun initAndPlayVideo() {
   }

   private fun initIntentData(audioVisualGameEntryStepModel: AudioVisualGameEntryStepModel?, prePageOrientation: Int) {
   }

   private fun initNoClickDialog() {
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: AudioVisualVideoActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: AudioVisualVideoActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: AudioVisualVideoActivity, var1: Result) {
   }

   private fun initPlayerViewListener(player: QIMNewAliyunVodPlayerView) {
   }

   @JvmStatic
   fun `initPlayerViewListener$lambda-5`() {
   }

   @JvmStatic
   fun `initPlayerViewListener$lambda-6`(var0: AudioVisualVideoActivity, var1: QIMNewAliyunVodPlayerView, var2: Boolean) {
   }

   @JvmStatic
   fun `initPlayerViewListener$lambda-7`(var0: AudioVisualVideoActivity) {
   }

   private fun initStepData(entryStepData: AudioVisualGameEntryStepModel, clickNext: Boolean) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-1`(var0: View) {
   }

   @JvmStatic
   fun `initView$lambda-2`(var0: View, var1: MotionEvent): Boolean {
      return false;
   }

   private fun playNotification(path: String) {
   }

   @JvmStatic
   fun `playNotification$lambda-12`(var0: AudioVisualVideoActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-14`(var0: AudioVisualVideoActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-16`(var0: AudioVisualVideoActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun registerScreen() {
   }

   private fun releaseGuideAudio() {
   }

   private fun saveRecord(type: String) {
   }

   private fun showExitDialog() {
   }

   private fun showGuide() {
   }

   @JvmStatic
   fun `showGuide$lambda-11`(var0: AudioVisualVideoActivity) {
   }

   private fun showNetErrorDialog() {
   }

   private fun showNoClick() {
   }

   private fun showTipDialog(alertText: String) {
   }

   private fun skipPrePageOrientationFinish() {
   }

   private fun stopEffectiveTimer() {
   }

   private fun stopTimer() {
   }

   private fun unregisterScreen() {
   }

   private fun updateEffectiveTime() {
   }

   private fun updateInvalidTimeWhenLoading() {
   }

   private fun updateTotalLoadingViewInvalidTime() {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun finish() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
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

   protected open fun onRestart() {
   }

   protected open fun onResume() {
   }

   protected open fun onStop() {
   }

   public fun onVideoCompletion(type: String) {
   }

   public fun params(paramType: String?): InitiationRecord {
      return null;
   }

   public open fun sensorsLeave(duration: Long) {
   }

   public fun setData() {
   }

   public fun setListener() {
   }

   public fun startEffectiveTimer() {
   }

   public fun startTimer() {
   }

   private inner class MyPlayStateBtnClickListener : OnPlayStateBtnClickListener {
      AudioVisualVideoActivity this$0;


      public open fun onPlayBtnClick(playerState: Int) {
      }
   }

   private inner class MyRunnable : Runnable {
      AudioVisualVideoActivity this$0;


      public override fun run() {
      }
   }

   private inner class MySeekCompleteListener : OnSeekCompleteListener {
      AudioVisualVideoActivity this$0;


      public open fun onSeekComplete() {
      }
   }

   private inner class VideoPlayerCompletionListener : OnCompletionListener {
      AudioVisualVideoActivity this$0;


      public open fun onCompletion() {
      }
   }
}
