package com.tpln.exam.word.activity

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import android.view.animation.Animation
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.exam.databinding.ActivityMemoryWordsBinding
import com.tpln.exam.listening.callback.ScreenObserver
import com.tpln.exam.listening.callback.ScreenStateListener
import com.tpln.exam.word.adapter.WordItemAdapter
import com.tpln.exam.word.bean.StudyWord
import com.tpln.exam.word.bean.WordsEntity
import com.tpln.exam.word.callback.OnItemClickCallback
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.dialog.WordsCommonDialog
import com.tpln.exam.word.viewmodel.StudyWordsViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

@Route(name = "单词记忆环节", path = "/exam/MemoryWordsActivity")
class MemoryWordsActivity : UiStateActivity<ActivityMemoryWordsBinding>, OnItemClickCallback, ScreenStateListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var EXAM_WORD_COUNTDOWN_TIME_KEY: String
   private final var addUpTime: Int
   private final var backgroundMediaPlayerUtil: MediaPlayerUtil
   private final var canClickTime: Int
   private final var canSubmit: Boolean
   private final var currentPosition: Int
   private final var currentTime: String
   private final var detectionCountDown: Int
   private final var dialogShowTime: Long
   private final var dialogUseTime: Long
   private final var exitDialog: WordsCommonDialog?
   private final var intentFeedbackStartTime: Long
   private final var intentFeedbackUseTime: Long
   private final var isAuto: Boolean
   private final var isHaveNewWord: Boolean
   private final var isIntentFeedback: Boolean
   private final var isOnPause: Boolean
   private final var isPlayMusic: Boolean
   private final var isPlayingMusic: Boolean
   private final var isTimePause: Boolean
   private final var list: MutableList<StudyWord>
   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final var mPauseTime: Long
   private final var mScreenObserver: ScreenObserver?
   private final val mStatisticService: StatisticService
   private final var mTimeLimit: Long
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var screenStartTime: Long
   private final var screenUseTime: Long
   private final var showDialog: Boolean
   private final var sizeConfig: IntArray
   private final var startTime: Long
   private final var studyWordsData: String?
   private final var studyWordsTime: Long
   private final var timingObserver: TimingObserver
   private final var toStudy: Boolean
   public final val viewModel: StudyWordsViewModel
      public final get() {
         return null;
      }

   private final var wordsEntity: WordsEntity?


   private fun addTimerObserver() {
   }

   private fun backPresse() {
   }

   private fun backgroundMusic() {
   }

   private fun backplayCompleted() {
   }

   private fun dealData() {
   }

   private fun generateDensity() {
   }

   private fun getScreenSize(context: Context): IntArray {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-5$lambda-1`(var0: MemoryWordsActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5$lambda-2`(var0: MemoryWordsActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5$lambda-4`(var0: MemoryWordsActivity, var1: Result) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-10`(var0: MemoryWordsActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-7`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-8`(var0: MilestoneTestDialog) {
   }

   private fun openBackAssetMusic() {
   }

   private fun startCheckActivity() {
   }

   private fun startCountDownTimer(detectionCountDown: Int) {
   }

   private fun startTiming() {
   }

   private fun stopTiming() {
   }

   private fun timingRunning(): Boolean {
      return false;
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getResources(): Resources {
      return null;
   }

   public open fun initArgus() {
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

   public open fun isShowProtection(): Boolean {
      return false;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   public open fun onBackPressed() {
   }

   public open fun onConfigurationChanged(newConfig: Configuration) {
   }

   protected open fun onDestroy() {
   }

   public open fun onItemClick(position: Int, itemAdapter: WordItemAdapter, studyWords: List<StudyWord>) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun onScreenOff() {
   }

   public open fun onScreenOn() {
   }

   public open fun onUserPresent() {
   }

   public fun shakeAnimation(counts: Float): Animation {
      return null;
   }
}
