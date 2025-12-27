package com.tpln.exam.listening.activity

import android.annotation.SuppressLint
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.EngineResultCallback
import com.tpln.core.router.provider.IXsProvider
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.exam.databinding.ActivityListeningBinding
import com.tpln.exam.listening.bean.ListenEntity
import com.tpln.exam.listening.bean.Mp3Bean
import com.tpln.exam.listening.callback.ScreenObserver
import com.tpln.exam.listening.callback.ScreenStateListener
import com.tpln.exam.listening.dialog.SearchWordDialog
import com.tpln.exam.listening.dialog.TipsOneBtnDialog
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog
import com.tpln.exam.listening.utils.ListenProgress
import com.tpln.exam.listening.utils.ListenProgressCacheUtil
import com.tpln.exam.listening.utils.TranslateSelectUtils
import com.tpln.exam.listening.utils.tts.SystemTextToSeechModel
import com.tpln.exam.listening.viewmodel.ListeningViewmodel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

@Route(name = "听力跟读页", path = "/exam/listeningRepeat")
class ListeningActivity : UiStateActivity<ActivityListeningBinding>, ScreenStateListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var advancedRetell: Int
   private final var baseScore: Int
   public final var callback: EngineResultCallback?
      internal set
   private final var canBack: Boolean
   private final var currentIndex: Int
   private final var currentReadMode: Int
   private final var defaultPass: Boolean
   private final var endDuration: Long
   private final var endValidTime: Long
   private final var endtTotalDuration: Long
   private final var errorDialog: TipsTwoBtnDialog?
   private final var exitDialog: TipsTwoBtnDialog?
   public final var iXsProvider: IXsProvider?
      internal set
   private final var invalidTime: Long
   private final var isScreenOn: Boolean
   private final var isSkipDone: Boolean
   private final var isTimePause: Boolean
   private final var lexiconProvider: LexiconProvider
   private final var listenEntity: ListenEntity?
   private final var listenProgressId: String
   private final var listeningId: String
   private final val mCacheUtil: ListenProgressCacheUtil
      private final get() {
         return null;
      }

   private final var mOldCache: ListenProgress?
   private final var mScreenObserver: ScreenObserver?
   private final var mTimeLimit: Long
   private final var maxTime: Long
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var moduleProgress: String
   private final var mp3List: MutableList<Mp3Bean>?
   private final var passCnt: Int
   private final var playStatu: Int?
   private final var playingBean: Mp3Bean?
   private final var provinceId: String
   private final var readSecond: String
   private final var resourcesType: String
   private final var searchDialog: SearchWordDialog?
   private final var searchcontent: String
   private final var seniorSentenceNum: Int
   private final var serverName: String
   private final var skipDialog: TipsTwoBtnDialog?
   private final var skipDialogFromISprint: TipsOneBtnDialog?
   private final var sprintListenTotalTime: Long
   private final var sprintReadModeTime1: Long
   private final var sprintReadModeTime2: Long
   private final var sprintReadModeTime3: Long
   private final var sprintScore1: Int
   private final var sprintScore2: Int
   private final var sprintScore3: Int
   private final var sprintTimes1: Int
   private final var sprintTimes2: Int
   private final var sprintTimes3: Int
   private final var startDuration: Long
   private final var startTotalDuration: Long
   private final var startValidTime: Long
   private final var studentId: String
   private final var textToSeechModel: SystemTextToSeechModel?
   private final var timingObserver: TimingObserver
   private final var totalNum: String
   private final var totalSecond: String
   private final var totalValidTime: Long
   private final var translateSelectUtils: TranslateSelectUtils
   private final val viewModel: ListeningViewmodel
      private final get() {
         return null;
      }

   private final var xsContent: String


   private fun addTimerObserver() {
   }

   private fun back() {
   }

   private fun changeImgs() {
   }

   private fun downloadListeningMp3(downloadPath: String, unZipPwd: String) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: ListeningActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: ListeningActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: ListeningActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: ListeningActivity, var1: Result) {
   }

   private fun onCompleted() {
   }

   private fun onPrepared() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun play() {
   }

   private fun preparePlayNext(isNext: Boolean) {
   }

   private fun releaseXsEngine() {
   }

   private fun saveCache() {
   }

   private fun saveRetellType() {
   }

   private fun showSkipDialog() {
   }

   private fun showSkipDialogFromISprint() {
   }

   private fun startTiming() {
   }

   private fun startXsEngine(content: String) {
   }

   private fun stopTiming() {
   }

   private fun timingRunning(): Boolean {
      return false;
   }

   private fun xsOnResult(score: Int, newScore: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun checkPassCount() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   @SuppressLint(["SetTextI18n"])
   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun isShowRetryButton(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   public open fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
   }

   protected open fun onResume() {
   }

   public open fun onScreenOff() {
   }

   public open fun onScreenOn() {
   }

   protected open fun onStop() {
   }

   public open fun onUserPresent() {
   }
}
