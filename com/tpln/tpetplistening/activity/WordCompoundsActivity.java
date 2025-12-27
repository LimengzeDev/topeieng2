package com.tpln.tpetplistening.activity

import android.annotation.SuppressLint
import android.app.Activity
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.question.view.conjunction.OptionOrderItem
import com.tpln.tpetplistening.adapter.CharacterMotherAdapter
import com.tpln.tpetplistening.adapter.TopTagFlowLayoutAdapter
import com.tpln.tpetplistening.databinding.ActivityWordCompoundsLayoutBinding
import com.tpln.tpetplistening.viewModel.CommonListenData
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel
import com.tpln.tpetplistening.viewModel.Recommend
import com.tpln.tpetplistening.viewModel.SettlementModel
import com.tpln.tpetplistening.viewModel.WordItem
import java.util.ArrayList
import java.util.concurrent.ScheduledExecutorService

class WordCompoundsActivity : UiStateActivity<ActivityWordCompoundsLayoutBinding> {
   @JvmStatic
   public WordCompoundsActivity.Companion Companion = new WordCompoundsActivity.Companion(null);

   private final var defaultSelectIndex: Int
   private final var isAllRight: Boolean
   private final var isSettlement: Int
   private final var lockTime: Long
   private final var mAdapterTop: TopTagFlowLayoutAdapter?
   private final var mCurrentSentenceWords: Int
   private final var mExitDialogIsShow: Boolean
   private final var mImagePath: ArrayList<String>
   private final var mJsonUrl: String?
   private final var mMp3Path: String?
   private final var mSentenceCount: Int
   private final var mSentenceIndex: Int
   private final var mSentenceStr: String?
   private final val mViewModel: ETPListenReadViewModel
   private final var mediaIsDelay: Boolean
   private final var mediaIsPlaying: Boolean
   private final var mediaPlayer: MediaPlayerUtil?
   private final lateinit var scheduler: ScheduledExecutorService
   private final var settlementNum: Int
   private final var startTime: Long
   private final var totalLockDuration: Long
   private final var totalTime: Long
   private final var wordSpellingAdapter: CharacterMotherAdapter?
   private final val wordSpellingList: MutableList<WordItem>


   private fun assembleGameData(questionStr: String) {
   }

   private fun dealGameResources() {
   }

   private fun dialogClickBack(type: Int) {
   }

   private fun downLoadErr() {
   }

   private fun fillTopData(optionOrderList: MutableList<OptionOrderItem>?) {
   }

   @JvmStatic
   fun `fillTopData$lambda-30`(var0: WordCompoundsActivity) {
   }

   private fun findNextNeedAnswerItem(lastPosition: Int) {
   }

   private fun getBookBranchType(recommend: Recommend) {
   }

   private fun getData() {
   }

   private fun getQuickestData(recommend: Recommend) {
   }

   private fun getRecommendData(recommend: Recommend?) {
   }

   private fun getServiceJson(jsonUrl: String?) {
   }

   private fun getSettlement(readPass: Boolean) {
   }

   private fun getUserSelectWordValidTime(): Long {
      return 0L;
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: WordCompoundsActivity, var1: SettlementModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: WordCompoundsActivity, var1: CommonListenData) {
   }

   private fun isActivityFinish(): Boolean {
      return false;
   }

   private fun isAllSentenceFinished(): Boolean {
      return false;
   }

   private fun isScreenLocked(): Boolean {
      return false;
   }

   private fun pauseAudio() {
   }

   private fun playAudio(rePlay: Boolean) {
   }

   private fun retryPlayMp3() {
   }

   @JvmStatic
   fun `retryPlayMp3$lambda-23`(var0: WordCompoundsActivity) {
   }

   private fun showBottomPassAnim() {
   }

   @JvmStatic
   fun `showBottomPassAnim$lambda-17$lambda-16`(var0: WordCompoundsActivity, var1: ActivityWordCompoundsLayoutBinding) {
   }

   @JvmStatic
   fun `showBottomPassAnim$lambda-17$lambda-16$lambda-15`(var0: ActivityWordCompoundsLayoutBinding) {
   }

   private fun showBottomUnPassAnim() {
   }

   @JvmStatic
   fun `showBottomUnPassAnim$lambda-21$lambda-20`(var0: WordCompoundsActivity, var1: ActivityWordCompoundsLayoutBinding) {
   }

   @JvmStatic
   fun `showBottomUnPassAnim$lambda-21$lambda-20$lambda-19`(var0: ActivityWordCompoundsLayoutBinding, var1: WordCompoundsActivity) {
   }

   private fun showFirstResultAnim(pass: Boolean) {
   }

   private fun showSecondResultAnim(pass: Boolean) {
   }

   private fun showThirdResultAnim(pass: Boolean) {
   }

   @SuppressLint(["Recycle"])
   private fun showTopNotice(currentIndex: Int) {
   }

   private fun showTopPassAnim() {
   }

   @JvmStatic
   fun `showTopPassAnim$lambda-14$lambda-13`(var0: ActivityWordCompoundsLayoutBinding) {
   }

   private fun showUserAnswer() {
   }

   private fun showWrongNotice() {
   }

   private fun skipSentence() {
   }

   private fun updateDeleteBtnStyle(text: String) {
   }

   private fun updatePlayStatus() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun updateProgress(progress: String) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   @SuppressLint(["NotifyDataSetChanged"])
   public open fun initView() {
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   companion object Companion private constructor() {
      public fun startActivity(
         context: Activity,
         jsonUrl: String?,
         sentenceStr: String?,
         sentenceIndex: Int,
         totalSentence: Int,
         mp3Path: String,
         progress: String,
         imagePath: ArrayList<String>
      ) {
      }
   }
}
