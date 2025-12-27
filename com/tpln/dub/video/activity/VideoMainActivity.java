package com.tpln.dub.video.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Intent
import android.os.Handler
import android.view.View
import android.view.View.OnClickListener
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.ProgressBar
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.tts.TextToSpeechProxy
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.book.model.DubStatisticsBean
import com.tpln.dub.databinding.DubActivityVideoMainBinding
import com.tpln.dub.video.adapter.SpokenIpeiyinAdapter
import com.tpln.dub.video.model.SpokenIpeiyinModel.SentenceListBean
import com.tpln.dub.video.viewmode.VideoViewMode
import com.tpln.dub.view.CommonDialog
import com.tpln.dub.view.NoScrollListView.onScrollListener
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.xsengine.interfaces.TPXsEngineListener
import java.util.ArrayList
import kotlinx.coroutines.Job

@Route(name = "配音组件视频i配音主页面", path = "/dub/video/main")
class VideoMainActivity : BaseDubPubActivity<DubActivityVideoMainBinding>, onScrollListener, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var bookID: String?
   private final var bookPath: String?
   private final var bookVersion: String?
   private final var coverUrl: String?
   private final var currentPosition: Int
   private final var downloadPath: String?
   private final val idVolume: IntArray
   private final var initTime: Long
   private final val isAlreadyMuxList: ArrayList<Boolean>
   private final var isDataPrepared: Boolean
   private final var isEnginePrepared: Boolean
   private final var isFirst: Boolean
   private final var isMerging: Boolean
   private final var isPlayingBack: Boolean
   private final var isRunning: Boolean
   private final val isSeventyPercent: Boolean
      private final get() {
         return false;
      }

   private final var ivRecordHalo: ImageView?
   private final var loopDuration: Int
   private final val mHanler: Handler
   private final var mPosition: Int
   private final val mTPXsEngineListener: TPXsEngineListener
   private final val mViewModel: VideoViewMode
      private final get() {
         return null;
      }

   public final var mergeDialog: CommonDialog?
      internal set
   private final var oralName: String?
   private final var playVideoMode: Int
   private final var pwd: String?
   public final var receiver: BroadcastReceiver
      internal set
   private final var recordAnimation: Animation?
   private final val runnablePlayVideoOne: Runnable
   private final val runnableRecord: Runnable
   private final val runnableToPlay: Runnable
   private final var saveResId: String?
   private final var score: Int
   private final var sentenceNum: Int
   private final var spokenIpeiyinAdapter: SpokenIpeiyinAdapter?
   private final var srtList: MutableList<SentenceListBean?>?
   private final val staList: MutableList<DubStatisticsBean>
   private final var textToSpeechProxy: TextToSpeechProxy?
   private final var theLastIvPlay: ImageView?
   private final var theLastIvPlayRecord: ImageView?
   private final var theLastIvRecord: ImageView?
   private final var time: Int
   private final val timeDelay: Int
   private final val timeList: ArrayList<Int>
   private final var valueAnimRecord: Job?
   private final var wordNum: String?


   private fun assignViews() {
   }

   private fun checkIsAllMux(): Boolean {
      return false;
   }

   private fun downloadBook() {
   }

   private fun getSentenceNum(strWord: String): Int {
      return 0;
   }

   private fun getSrtList(path: String?): MutableList<SentenceListBean?>? {
      return null;
   }

   private fun getTime(i: Int): Int {
      return 0;
   }

   @SuppressLint(["InflateParams"])
   private fun initAdapter() {
   }

   private fun initAdapterListener() {
   }

   private fun initMergeDialog() {
   }

   private fun initVideo() {
   }

   private fun listItemScrollMode(postion: Int) {
   }

   @JvmStatic
   fun `listItemScrollMode$lambda-32$lambda-31`(var0: DubActivityVideoMainBinding, var1: Int) {
   }

   private fun loadData() {
   }

   private fun mergeVideo() {
   }

   private fun pauseVideo() {
   }

   private fun playVideoLoop(position: Int) {
   }

   private fun playVideoNormal(position: Int) {
   }

   private fun preData() {
   }

   private fun progressBarAnim(duration: Int?, pb: ProgressBar?) {
   }

   private fun reflashItem() {
   }

   @JvmStatic
   fun `runnablePlayVideoOne$lambda-13`(var0: VideoMainActivity) {
   }

   @JvmStatic
   fun `runnableRecord$lambda-12`(var0: VideoMainActivity) {
   }

   @JvmStatic
   fun `runnableToPlay$lambda-14`(var0: VideoMainActivity) {
   }

   private fun setMuxEnable() {
   }

   private fun setRunning() {
   }

   private fun showData() {
   }

   private fun showError(s: String) {
   }

   private fun showExitDialog() {
   }

   private fun showNone() {
   }

   private fun startVideo(position: Int) {
   }

   private fun stopEngineWithOutResult() {
   }

   private fun stopPlayBack() {
   }

   @SuppressLint(["SoonBlockedPrivateApi"])
   private fun stopScroll() {
   }

   private fun writeSpokenScoreTime(duration: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun canClickWords(): Boolean {
      return false;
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

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected open fun onDestroy() {
   }

   public open fun onItemClick(position: Int): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun onScroll(flag: Int) {
   }

   public open fun setTag(): String {
      return null;
   }
}
