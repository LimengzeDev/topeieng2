package com.tpln.dub.seg.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Intent
import android.os.Handler
import android.view.View
import android.view.View.OnClickListener
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.ProgressBar
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.tts.TextToSpeechProxy
import com.tpln.dub.BaseDubActivity
import com.tpln.dub.databinding.DubActivityVideoMainBinding
import com.tpln.dub.evaluationengine.IEvaluationEngine
import com.tpln.dub.evaluationengine.IEvaluationEngineCallback
import com.tpln.dub.evaluationengine.WordsInfoModel
import com.tpln.dub.seg.adapter.DubSegAdapter
import com.tpln.dub.seg.adapter.ModePortraitAdapter
import com.tpln.dub.seg.mode.DubSegStatisticsBean
import com.tpln.dub.seg.mode.EpisodeSegmentModel
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.seg.mode.ModePortModel
import com.tpln.dub.seg.mode.SegDubResModel
import com.tpln.dub.seg.mode.SegItemViewBean
import com.tpln.dub.seg.util.AutoGuide
import com.tpln.dub.seg.util.HomeKeyReceiver
import com.tpln.dub.seg.viewmode.SegViewMode
import com.tpln.dub.view.CommonDialog
import com.tpln.dub.view.NoScrollListView
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.MedSkipDialog
import kotlin.jvm.internal.Ref.ObjectRef
import kotlinx.coroutines.Job

abstract class SegDubBaseHomeActivity
   : BaseDubActivity<DubActivityVideoMainBinding>,
   NoScrollListView.onScrollListener,
   OnClickListener,
   IEvaluationEngine,
   IEvaluationEngineCallback {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var autoGuide: AutoGuide?
   private final var autoSkip: Boolean
   private final var bookId: String?
   public final var clickSkipGame: Boolean
      internal set
   private final var coverUrl: String?
   private final var currentPosition: Int
   private final var currentSegmentMode: EpisodeSegmentModel?
   private final var exitType: Int
   private final var fReadParams: FReadParams?
   private final var hasKipSentence: Boolean
   private final var homeKeyReceiver: HomeKeyReceiver?
   private final val idVolume: IntArray
   private final var initTime: Long
   private final var isCorrecting: Boolean
   private final var isDataPrepared: Boolean
   private final var isEnginePrepared: Boolean
   private final var isFirst: Boolean
   private final var isInitOk: Boolean
   private final var isJumpNext: Boolean
   private final var isMerging: Boolean
   private final var isPlayingBack: Boolean
   private final var isRunning: Boolean
   private final val isSeventyPercent: Boolean
      private final get() {
         return false;
      }

   private final var ivRecordHalo: ImageView?
   private final var lastRecordPos: Int
   private final var mBuriedPointStudySeconds: Int
   private final var mEngineRemoved: Boolean
   private final val mHanler: Handler
   public final var mMedSkipDialog: MedSkipDialog?
      internal set
   public final var mModePortDatas: MutableList<ModePortModel>
      internal set
   private final var mPassDialog: CommonDialog?
   private final var mPosition: Int
   private final var mSegHasNoContent: Boolean
   private final var mSingleSkip: Int?
   private final var mSkipAll: Int?
   private final var mSourceType: Int?
   private final val mViewModel: SegViewMode
      private final get() {
         return null;
      }

   public final var mergeDialog: CommonDialog?
      internal set
   private final val modePortAdapter: ModePortraitAdapter
      private final get() {
         return null;
      }

   private final var mp4Path: String?
   public final var noPassSentenceIndexs: String
      internal set
   private final var oralName: String?
   private final var playVideoMode: Int
   private final val receiver: BroadcastReceiver
   private final var recordAnimation: Animation?
   private final val runnablePlayVideoOne: Runnable
   private final val runnableRecord: Runnable
   private final val runnableToPlay: Runnable
   private final var segResMode: SegDubResModel?
   private final var segUserPath: String?
   private final var segZipPath: String?
   private final var sentenceNum: Int
   private final var spokenIpeiyinAdapter: DubSegAdapter?
   private final var srtAllList: MutableList<SegItemViewBean>
   private final val staList: MutableList<DubSegStatisticsBean>
   private final var textToSpeechProxy: TextToSpeechProxy?
   private final var theLastIvPlay: ImageView?
   private final var theLastIvPlayRecord: ImageView?
   private final var theLastIvRecord: ImageView?
   private final var time: Int
   private final val timeDelay: Int
   private final var valueAnimRecord: Job?
   private final var videoPath: String?

   private fun addModePortData() {
   }

   private fun assignViews() {
   }

   private fun backToMedHome() {
   }

   private fun checkIsAllRead(): Boolean {
      return false;
   }

   private fun checkPlayFinished(position: Int): Boolean {
      return false;
   }

   private fun checkPreRead(position: Int): Boolean {
      return false;
   }

   private fun continuePlay() {
   }

   private fun exitBindTrack() {
   }

   private fun getCurrStudySeconds(): Long {
      return 0L;
   }

   private fun getSrtBean(): SegItemViewBean? {
      return null;
   }

   @SuppressLint(["InflateParams"])
   private fun initAdapter() {
   }

   private fun initAdapterListener() {
   }

   private fun initMergeDialog() {
   }

   @JvmStatic
   fun `initObserve$lambda-56`(var0: SegDubBaseHomeActivity, var1: ObjectRef, var2: Result) {
   }

   private fun initVideo() {
   }

   private fun isDubFinished(): Boolean {
      return false;
   }

   private fun isDubPre(): Boolean {
      return false;
   }

   private fun jumpNextSentence(delayTime: Long) {
   }

   private fun listItemScrollMode(newPosition: Int) {
   }

   @JvmStatic
   fun `listItemScrollMode$lambda-48$lambda-47`(var0: DubActivityVideoMainBinding, var1: Int, var2: SegDubBaseHomeActivity) {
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
   fun `runnablePlayVideoOne$lambda-23`(var0: SegDubBaseHomeActivity) {
   }

   @JvmStatic
   fun `runnableRecord$lambda-20`(var0: SegDubBaseHomeActivity) {
   }

   @JvmStatic
   fun `runnableToPlay$lambda-24`(var0: SegDubBaseHomeActivity) {
   }

   private fun seekRecordVideo(position: Int) {
   }

   private fun setMuxEnable() {
   }

   private fun setRunning() {
   }

   private fun settlementReading() {
   }

   private fun showData() {
   }

   @JvmStatic
   fun `showData$lambda-7$lambda-6`(var0: SegDubBaseHomeActivity) {
   }

   private fun showError(s: String) {
   }

   private fun showExitDialog() {
   }

   private fun showMedSkipDialog() {
   }

   private fun showNoSegContent(s: String) {
   }

   private fun showNone() {
   }

   private fun showPassDialog(staBean: DubSegStatisticsBean) {
   }

   private fun startVideo(position: Int) {
   }

   private fun stopPlayBack() {
   }

   @SuppressLint(["SoonBlockedPrivateApi"])
   private fun stopScroll() {
   }

   private fun toPreview(path: String?, dataJson: String?) {
   }

   private fun updateItemPlayButton() {
   }

   private fun updateListItem() {
   }

   private fun writeSpokenScoreTime(duration: Int) {
   }

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun autoPlay() {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun cancelRecordAnimation() {
   }

   public override fun computeSpeed(contentEn: String?, duration: Int?): Int? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   protected fun getStaBean(): DubSegStatisticsBean? {
      return null;
   }

   public override fun handlingInitFailed() {
   }

   public override fun handlingInitSuccess() {
   }

   public override fun handlingPlayCompleted() {
   }

   public override fun handlingRecordBegin() {
   }

   public override fun handlingRecordError(code: Int, msg: String) {
   }

   public override fun handlingRecordLengthOut() {
   }

   public override fun handlingRecordScore(result: WordsInfoModel) {
   }

   public override fun handlingStartInit() {
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public override fun initView() {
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

   protected override fun onDestroy() {
   }

   public override fun onItemClick(position: Int): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public override fun onScroll(flag: Int) {
   }

   protected open fun onStop() {
   }

   public fun pauseDub() {
   }

   public open fun setTag(): String {
      return null;
   }

   public fun uploadSegOperations(skipType: Int?, uploadData: Boolean?, callback: ((String) -> Unit)?) {
   }
}
