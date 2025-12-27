package com.tpln.tpetplistening.activity

import android.annotation.SuppressLint
import android.os.Handler
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.bookview.fragment.BookViewFragment
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetplistening.databinding.ActivityAdvancedRetellingLayoutBinding
import com.tpln.tpetplistening.viewModel.CommonListenData
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel
import com.tpln.tpetplistening.viewModel.Recommend
import com.tpln.tpetplistening.viewModel.SettlementModel
import com.tpln.view.dialog.BaseLoadingDialog
import com.tpln.xsengine.interfaces.TPXsEngineListener

@Route(name = "高级复述", path = "/ETPListen/advanced_retelling")
class AdvancedRetellingActivity : UiStateActivity<ActivityAdvancedRetellingLayoutBinding> {
   private final var LISTEN_COUNTDOWN_TIME_KEY: String
   private final var bookListSize: Int
   private final var bookViewFragment: BookViewFragment?
   private final val bookViewListener: <unrepresentable>
   private final var clickStop: Boolean
   private final var failNum: Int
   public final val handler: Handler
   private final var isPlayJumpSentence: Boolean
   private final var isSettlement: Int
   private final var isTimePause: Boolean
   private final var loadingDialog: BaseLoadingDialog?
   private final var mPauseTime: Long
   private final val mTPXsEngineListener: TPXsEngineListener
   private final var mTimeLimit: Long
   private final var moveDownOrderPosition: Int
   private final var readFailNum: Int
   private final var readPassScore: Int
   private final var startRecordTime: Long
   private final var startTime: Long
   private final var startTimer: Boolean
   private final var startXSNum: Int
   private final var textTime: Long
   private final var timingObserver: TimingObserver
   private final val viewModel: ETPListenReadViewModel
   private final var wordTranslateIsShow: Boolean


   @SuppressLint(["SetTextI18n"])
   private fun addTimerObserver() {
   }

   private fun clickPlayBtn() {
   }

   @JvmStatic
   fun `clickPlayBtn$lambda-12`(var0: AdvancedRetellingActivity) {
   }

   @JvmStatic
   fun `clickStopBtn$lambda-13`(var0: AdvancedRetellingActivity) {
   }

   private fun dialogClickBack(type: Int) {
   }

   private fun getBookBranchType(recommend: Recommend) {
   }

   private fun getQuickestData(recommend: Recommend) {
   }

   private fun getRecommendData(recommend: Recommend?) {
   }

   private fun getSettlementTimer() {
   }

   private fun goneIvVoice() {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: AdvancedRetellingActivity, var1: SettlementModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: AdvancedRetellingActivity, var1: CommonListenData) {
   }

   private fun initXsEngine() {
   }

   private fun jumpCurrentSentence() {
   }

   private fun saveReadLog(validTime: Long, readPass: Boolean, currentSentence: Int, readSentenceNumCompleted: Int) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun setProgress() {
   }

   private fun setTitleContent() {
   }

   @JvmStatic
   fun `setTitleContent$lambda-16`(var0: AdvancedRetellingActivity) {
   }

   private fun showLoadDialog(string: String) {
   }

   private fun showReadFailHint() {
   }

   @JvmStatic
   fun `showReadFailHint$lambda-15`(var0: AdvancedRetellingActivity) {
   }

   private fun startTiming(timeLimit: Long) {
   }

   private fun startXS(content: String) {
   }

   private fun stopTiming() {
   }

   private fun stopXsEngineOutResult() {
   }

   private fun timingRunning(): Boolean {
      return false;
   }

   private fun updateFavoriteStatus() {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun clickStopBtn() {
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
}
