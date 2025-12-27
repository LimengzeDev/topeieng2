package com.tpln.tpetplistening.activity

import com.tpln.bookview.fragment.BookViewFragment
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetplistening.adapter.ListenImageListDataAdapter
import com.tpln.tpetplistening.adapter.ListenProgressAdapter
import com.tpln.tpetplistening.bean.ETPListenProgressBean
import com.tpln.tpetplistening.databinding.ActivityListenEtplisteningBinding
import com.tpln.tpetplistening.viewModel.ETPListenReadViewModel
import com.tpln.tpetplistening.viewModel.Recommend
import java.util.ArrayList
import java.util.HashMap
import java.util.concurrent.ScheduledExecutorService

class ListenActivity : UiStateActivity<ActivityListenEtplisteningBinding> {
   private final val LISTEN_COUNTDOWN_TIME_KEY: String
   private final var bookContentList: ArrayList<HashMap<String, String>>?
   private final var bookList: ArrayList<String>
   private final var bookViewFragment: BookViewFragment?
   private final val bookViewListener: <unrepresentable>
   private final var completeOnce: Boolean
   private final var displayContentList: MutableList<Map<String, String>>?
   private final var imageAllList: ArrayList<String>
   private final var imageIndex: Int
   private final var imageList: ArrayList<String>
   private final var imageListAdapter: ListenImageListDataAdapter?
   private final var imageListSize: Int
   private final var imgPath: String
   private final var imgPosition: Int
   private final var indexInList: Int
   private final var initSentenceIndex: Int
   private final var isLoop: Boolean
   private final var isPlaying: Boolean
   private final var isShowText: Boolean
   private final var isTimePause: Boolean
   private final var itemWidth: Int
   private final var lastImgPath: String
   private final var listIndex: Int
   private final var mCountTime: Long
   private final var mPauseTime: Long
   private final var mp3Duration: Long
   private final var progressAdapter: ListenProgressAdapter?
   private final var progressList: ArrayList<ETPListenProgressBean>
   private final lateinit var scheduler: ScheduledExecutorService
   private final var startTimer: Boolean
   private final var timingObserver: TimingObserver
   private final val viewModel: ETPListenReadViewModel


   private fun addTimerObserver() {
   }

   private fun getImageListData() {
   }

   @JvmStatic
   fun `getImageListData$lambda-8`(var0: ListenActivity) {
   }

   @JvmStatic
   fun `getImageListData$lambda-8$lambda-7`(var0: ListenActivity) {
   }

   @JvmStatic
   fun `getImageListData$lambda-8$lambda-7$lambda-6`(var0: ListenActivity) {
   }

   private fun getRecommendData(recommend: Recommend?) {
   }

   @JvmStatic
   fun `initData$lambda-5$lambda-3`(var0: ListenActivity, var1: ActivityListenEtplisteningBinding) {
   }

   @JvmStatic
   fun `initData$lambda-5$lambda-3$lambda-2`(var0: ActivityListenEtplisteningBinding) {
   }

   private fun setProgressRecyclerView() {
   }

   @JvmStatic
   fun `setProgressRecyclerView$lambda-10`(var0: ListenActivity) {
   }

   private fun setStartReading(playStatus: Boolean) {
   }

   private fun startTiming() {
   }

   private fun stopTiming() {
   }

   private fun timingRunning(): Boolean {
      return false;
   }

   private fun toAdvancedRetellingActivity() {
   }

   private fun updateFavoriteStatus() {
   }

   private fun updateProgressPosition(showImgPosition: Int) {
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
}
