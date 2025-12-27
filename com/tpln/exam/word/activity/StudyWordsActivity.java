package com.tpln.exam.word.activity

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.exam.databinding.ActivityStudyWordsBinding
import com.tpln.exam.listening.callback.ScreenObserver
import com.tpln.exam.listening.callback.ScreenStateListener
import com.tpln.exam.listening.dialog.DownloadFailDialog
import com.tpln.exam.listening.widget.WordsTimerDialog
import com.tpln.exam.word.adapter.WordItemAdapter
import com.tpln.exam.word.bean.StudyWord
import com.tpln.exam.word.bean.WordsEntity
import com.tpln.exam.word.callback.OnDialogDismiss
import com.tpln.exam.word.callback.OnItemClickCallback
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.dialog.WordsCommonDialog
import com.tpln.exam.word.viewmodel.StudyWordsViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.LoadingDialog

@Route(name = "单词学习环节", path = "/exam/StudyWordsActivity")
class StudyWordsActivity : UiStateActivity<ActivityStudyWordsBinding>, OnItemClickCallback, OnDialogDismiss, ScreenStateListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var controls: Int
   private final var currentPosition: Int
   private final var currentTime: String
   private final var dialogShowTime: Long
   private final var dialogUseTime: Long
   private final var difficult: Int
   private final var errorDialog: DownloadFailDialog?
   private final var exitDialog: WordsCommonDialog?
   private final var intentFeedbackStartTime: Long
   private final var intentFeedbackUseTime: Long
   private final var isDownloadFinish: Boolean
   private final var isIntentFeedback: Boolean
   private final var isOnStop: Boolean
   private final var isPlayedMusic: Boolean
   private final var lastOne: Int
   private final val loadingDialog: LoadingDialog
      private final get() {
         return null;
      }

   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final var mScreenObserver: ScreenObserver?
   private final val mStatisticService: StatisticService
   private final var mediaPlayerUtil: MediaPlayerUtil
   private final var playPosition: Int
   private final var screenStartTime: Long
   private final var screenUseTime: Long
   private final var showDialog: Boolean
   private final var sizeConfig: IntArray
   private final val smartService: SmartGoHomeService
   private final var startTime: Long
   private final var studyWordDtos: List<StudyWord>?
   private final var timerDialog: WordsTimerDialog?
   private final var translateDialogShowing: Boolean
   public final val viewModel: StudyWordsViewModel
      public final get() {
         return null;
      }

   private final var wordsEntity: WordsEntity?


   private fun backFinish() {
   }

   private fun backPresse() {
   }

   private fun generateDensity() {
   }

   private fun getScreenSize(context: Context): IntArray {
      return null;
   }

   private fun goOnMusic() {
   }

   @JvmStatic
   fun `initObserve$lambda-4$lambda-2`(var0: StudyWordsActivity, var1: StudyWordsViewModel, var2: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4$lambda-2$lambda-1`(var0: StudyWordsActivity) {
   }

   @JvmStatic
   fun `initObserve$lambda-4$lambda-3`(var0: StudyWordsActivity, var1: Result) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-10`(var0: StudyWordsActivity) {
   }

   private fun onCompleteListener() {
   }

   @JvmStatic
   fun `onResume$lambda-7`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-8`(var0: MilestoneTestDialog) {
   }

   private fun playMp3AndChangeView() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getDialogLoadingIcon(): Int {
      return 0;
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

   public open fun onDismiss() {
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

   protected open fun onStop() {
   }

   public open fun onUserPresent() {
   }
}
