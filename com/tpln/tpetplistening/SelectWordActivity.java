package com.tpln.tpetplistening

import android.annotation.SuppressLint
import android.app.Activity
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetplistening.databinding.ActivitySelectwordGameBinding
import com.tpln.tpetplistening.viewModel.CommonListenData
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel
import com.tpln.tpetplistening.viewModel.Recommend
import com.tpln.tpetplistening.viewModel.SettlementModel
import java.util.ArrayList
import java.util.concurrent.ScheduledExecutorService

class SelectWordActivity : UiStateActivity<ActivitySelectwordGameBinding> {
   @JvmStatic
   public SelectWordActivity.Companion Companion = new SelectWordActivity.Companion(null);

   private final var isSettlement: Int
   private final var mCurrentSentenceWords: Int
   private final var mExitDialogIsShow: Boolean
   private final val mGameEventListener: <unrepresentable>
   private final var mImagePath: ArrayList<String>
   private final var mIsAllRight: Boolean
   private final var mJsonUrl: String?
   private final var mMp3Path: String?
   private final var mSentenceCount: Int
   private final var mSentenceIndex: Int
   private final var mSentenceStr: String?
   private final var mSettingDialogIsShow: Boolean
   private final val mViewModel: ETPListenReadViewModel
   private final lateinit var scheduler: ScheduledExecutorService


   private fun assembleGameData(questionStr: String) {
   }

   private fun dealGameResources() {
   }

   private fun dialogClickBack(type: Int) {
   }

   private fun downLoadErr() {
   }

   private fun fullScreen() {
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
   fun `initObserve$lambda-2`(var0: SelectWordActivity, var1: SettlementModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: SelectWordActivity, var1: CommonListenData) {
   }

   private fun isActivityFinish(): Boolean {
      return false;
   }

   private fun isAllSentenceFinished(): Boolean {
      return false;
   }

   private fun resetBottomBarHeight() {
   }

   @JvmStatic
   fun `resetBottomBarHeight$lambda-1`(var0: SelectWordActivity) {
   }

   private fun setNavigationBarMode(isBlack: Boolean) {
   }

   private fun showBottomPassAnim() {
   }

   @JvmStatic
   fun `showBottomPassAnim$lambda-18$lambda-17`(var0: SelectWordActivity, var1: ActivitySelectwordGameBinding) {
   }

   @JvmStatic
   fun `showBottomPassAnim$lambda-18$lambda-17$lambda-16`(var0: ActivitySelectwordGameBinding) {
   }

   private fun showBottomUnPassAnim() {
   }

   @JvmStatic
   fun `showBottomUnPassAnim$lambda-21$lambda-20`(var0: SelectWordActivity, var1: ActivitySelectwordGameBinding) {
   }

   @JvmStatic
   fun `showBottomUnPassAnim$lambda-21$lambda-20$lambda-19`(var0: ActivitySelectwordGameBinding) {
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
   fun `showTopPassAnim$lambda-15$lambda-14`(var0: ActivitySelectwordGameBinding) {
   }

   private fun showWrongNotice() {
   }

   private fun skipSentence() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun updateProgress(progress: String) {
   }

   private fun updateSubmitBtStatus(enable: Boolean) {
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
