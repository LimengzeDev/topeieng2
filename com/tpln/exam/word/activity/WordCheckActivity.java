package com.tpln.exam.word.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import android.view.animation.Animation
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.exam.databinding.ActivityWordCheckBinding
import com.tpln.exam.word.adapter.WordCheckChineseAdapter
import com.tpln.exam.word.adapter.WordCheckEnglishAdapter
import com.tpln.exam.word.bean.StudyWord
import com.tpln.exam.word.bean.WordBean
import com.tpln.exam.word.bean.WordCheckBean
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.dialog.WordCountDownDialog
import com.tpln.exam.word.dialog.WordTipsOneBtnDialog
import com.tpln.exam.word.dialog.WordsTipsTwoDialog
import com.tpln.exam.word.viewmodel.WordCheckViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.network.entity.Result
import java.text.SimpleDateFormat

@Route(name = "单词检测环节", path = "/exam/WordCheckActivity")
class WordCheckActivity : UiStateActivity<ActivityWordCheckBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val EXAM_WORD_CHECK_COUNTDOWN_TIME_KEY: String
   private final var EXAM_WORD_COUNTDOWN_TIME_KEY: String
   private final var backPress: Boolean
   private final var backgroundMediaPlayerUtil: MediaPlayerUtil
   private final var bindingFlag: String?
   private final var bindingType: String?
   private final var composeFlag: Boolean
   private final var continuous: Int
   private final var correctMap: MutableMap<Int, Int>
   private final var countDownDialog: WordCountDownDialog?
   private final var currentTime: String
   private final var detectionCountDown: Int
   private final var elapsedTime: Int
   private final var errorDialog: WordTipsOneBtnDialog?
   private final var exitDialog: WordsTipsTwoDialog?
   private final var explainAdapter: WordCheckChineseAdapter?
   private final var isAuto: Boolean
   private final var isTimePause: Boolean
   public final var leftFlag: Boolean
      internal set
   private final var leftSelected: Boolean
   private final var leftSelectedPositon: Int
   private final var leftWord: WordBean?
   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final var mPauseTime: Long
   private final val mPlannerReceiver: BroadcastReceiver
   private final val mStatisticService: StatisticService
   private final var mTimeLimit: Long
   private final var mWordCheckPauseTime: Long
   private final var mWordCheckTimeLimit: Long
   private final var map: MutableMap<Int, WordBean>
   private final var mediaPlayerUrl: String
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var n: Int
   private final var netWatcher: NetChangeWatcher
   private final var playList: MutableList<String>
   private final var readSecond: Int
   private final var rightSelected: Boolean
   private final var rightSelectedPositon: Int
   private final var rightWord: WordBean?
   private final var score_now: Long
   public final val sdf: SimpleDateFormat
   private final var settleFlag: Boolean
   private final var settleSuccess: Boolean
   private final var settleTimeOutFlag: Boolean
   public final var sizeConfig: IntArray
      internal set
   private final val smartService: SmartGoHomeService
   private final var startTimer: Boolean
   private final var startWordCheckTimer: Boolean
   private final var stopFlag: Boolean
   private final var studyWords: List<StudyWord>
   private final var timingObserver: TimingObserver
   public final val viewModel: WordCheckViewModel
      public final get() {
         return null;
      }

   private final var voiceFlag: Int
   private final var waitSecond: Long
   private final var wordAdapter: WordCheckEnglishAdapter?
   private final var wordcheckBean: WordCheckBean?
   private final var words: MutableList<WordBean>?
   private final var wrongTime: Int


   @SuppressLint(["SetTextI18n"])
   private fun addTimerObserver() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun addWordCheckTimerObserver() {
   }

   private fun backplayCompleted() {
   }

   private fun fullScreenImmersive(view: View) {
   }

   private fun generateDensity() {
   }

   private fun getScreenSize(context: Context): IntArray {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-0`(var0: WordCheckActivity, var1: java.lang.Long) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: WordCheckActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: WordCheckActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: WordCheckActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: WordCheckActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7$lambda-6`(var0: WordCheckActivity, var1: Result) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-25`(var0: WordCheckActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-10`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-11`(var0: MilestoneTestDialog) {
   }

   private fun openBackAssetMusic() {
   }

   private fun registPlannerReceiver() {
   }

   private fun resetChineseView(adapter: WordCheckChineseAdapter?, position: Int) {
   }

   private fun resetEnglishView(adapter: WordCheckEnglishAdapter?, position: Int) {
   }

   private fun resetHideView() {
   }

   private fun resetWrongView() {
   }

   private fun showExitDialog() {
   }

   private fun startTiming() {
   }

   private fun startTimingWordCheck(totalTime: Long) {
   }

   private fun stopTiming() {
   }

   private fun stopWordCheckTiming() {
   }

   private fun timingRunning(): Boolean {
      return false;
   }

   private fun timingWordCheckRunning(): Boolean {
      return false;
   }

   private fun wordSettlement() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): WordCheckViewModel {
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

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected open fun onStop() {
   }

   public fun shakeAnimation(counts: Float): Animation {
      return null;
   }
}
