package com.tpln.evaluation.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.view.View
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.evaluation.adapter.EvaluationSentenceAdapter
import com.tpln.evaluation.databinding.ActivityEvaluationSentenceBinding
import com.tpln.evaluation.output.ReviewsSentencesOutput
import com.tpln.evaluation.output.SentenceQuestionOutput
import com.tpln.evaluation.output.UploadExitResult
import com.tpln.evaluation.view.StageLevelDialogFragment.EveryLevelBean
import com.tpln.evaluation.viewmodels.EvaluationViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.xsengine.interfaces.TPXsEngineAllListener

class EvaluationSentencesActivity : EvaluationBaseActivity<ActivityEvaluationSentenceBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var isCanEvaluation: Boolean
   private final var isFinishEvaluation: Boolean
   private final var isLevelRepeat: Boolean
   private final var isMediaPlayerError: Boolean
   private final var isNotigyMediaPlayer: Boolean
   private final var isPlayVolumeAnim: Boolean
   private final var isRepeatEvaluation: Boolean
   private final var isXsEngineError: Boolean
   private final var mAdapter: EvaluationSentenceAdapter?
   private final var mCurrentData: ReviewsSentencesOutput?
   private final var mData: SentenceQuestionOutput?
   private final var mExitResult: UploadExitResult?
   private final var mLastVolume: Int
   private final var mMediaPlayerUtil: MediaPlayerUtil?
   private final val mTPXsEngineAllListener: TPXsEngineAllListener
   private final val mViewModel: EvaluationViewModel
      private final get() {
         return null;
      }

   private final var result: String
   private final var wordScoreModelList: MutableList<EveryLevelBean>


   private fun calculateTotalSentences(): EveryLevelBean {
      return null;
   }

   private fun changeVolume(volume: Int) {
   }

   private fun eSentencesResult(data: SentenceQuestionOutput) {
   }

   private fun getPromptPlayUrl(): String {
      return null;
   }

   private fun getScoreSdd(): Int {
      return 0;
   }

   private fun initMediaPlayer() {
   }

   private fun initMockData(isPlay: Boolean, saveBean: SentenceQuestionOutput?, currentPos: Int) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: EvaluationSentencesActivity, var1: java.lang.String) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: EvaluationSentencesActivity, var1: SentenceQuestionOutput) {
   }

   private fun onClickStartXs() {
   }

   private fun playNotify() {
   }

   private fun playSentence() {
   }

   private fun playVolumeAnim(volume: Int) {
   }

   private fun reEvaluationOpen() {
   }

   private fun repeatOrReviewSentence(isRepeat: Boolean) {
   }

   private fun resetQuestion(isPlay: Boolean, currentIndex: Int) {
   }

   @SuppressLint(["NotifyDataSetChanged"])
   private fun setAdapterData() {
   }

   private fun showAudioPrompt() {
   }

   private fun showNextQuestion(isPlay: Boolean, currentIndex: Int) {
   }

   private fun showRealEvaluationStartDialog() {
   }

   private fun showWithFragment(): Boolean {
      return false;
   }

   private fun startDialog() {
   }

   private fun startVolumeAnimation() {
   }

   private fun startXs() {
   }

   private fun stopVolumeAnimation() {
   }

   private fun stopXs() {
   }

   private fun userVersionString(): Int? {
      return null;
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun backSureClick() {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun doNext() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public fun initRealData(isPlay: Boolean, data: SentenceQuestionOutput?, currentIndex: Int) {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun leaveActivity() {
   }

   public open fun onScreenOff() {
   }

   public open fun pauseStatue() {
   }

   public open fun reEvaluation() {
   }

   public open fun resumeStatue() {
   }

   public open fun showNoNet(isShowDialog: Boolean) {
   }

   public open fun start(intent: Intent?) {
   }

   public fun toGuideOrMain() {
   }
}
