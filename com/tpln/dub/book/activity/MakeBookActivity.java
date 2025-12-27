package com.tpln.dub.book.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Intent
import android.media.MediaPlayer
import android.os.Handler
import android.view.View
import android.view.View.OnClickListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.tts.TextToSpeechProxy
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.book.adapter.StudyCenterListViewAdapter
import com.tpln.dub.book.adapter.StudyCenterListViewAdapter.GetLongClickListener
import com.tpln.dub.book.model.DubStatisticsBean
import com.tpln.dub.book.viewmode.DubBookViewMode
import com.tpln.dub.databinding.DubActivityMakeBookBinding
import com.tpln.dub.utils.OnFileZipListener
import com.tpln.dub.view.CommonDialog
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.xsengine.interfaces.TPXsEngineListener
import io.reactivex.ObservableEmitter
import java.io.File
import java.io.FileInputStream
import java.util.Timer
import kotlin.jvm.functions.Function0

@Route(name = "i配音书籍配音主页", path = "/dub/book/make")
class MakeBookActivity : BaseDubPubActivity<DubActivityMakeBookBinding>, OnClickListener, GetLongClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val TAG: String
   private final var bIsReading: Boolean
   private final var bookContentList: MutableList<MutableMap<String, String?>>?
   private final var bookName: String?
   private final var bookPwd: String?
   private final var bookTaskType: Int
   private final var bookVersion: String?
   private final var cacheSentenceContent: String?
   private final var cacheSentenceIndex: Int
   private final var color: Int
   private final var currentIdx: Int
   private final var currentReadTimeTotal: Long
   private final var currentSentence: Int
   private final var currentTime: Long
   private final var displayContentList: MutableList<MutableMap<String, Any?>>?
   private final var downPath: String?
   private final var duration: Long
   private final var endIndex: Int
   private final var file: File?
   private final var firstScore: Int
   private final var fis: FileInputStream?
   private final var gLocalScoreThrNum: Int
   private final var getCurrentBookId: String?
   private final var getIsFavorite: Int
   private final var getLocalScoreThr: Int
   private final val handler: Handler
   private final var height: Int
   private final var hideColor: Int
   private final var iStartTime: Long
   private final val idVolume: IntArray
   private final var imageType: String?
   private final var initTime: Long
   private final var isCacheOverstep: Boolean
   private final var isCanTry: Boolean
   private final var isComplate: Boolean
   private final var isLastSenNum: Boolean
   private final var isMiddleShow: Boolean
   private final var isPlaying: Boolean
   private final var kPassScore: Int
   private final var lastMoveDistance: Int
   private final var lastcontent: Int
   private final var level: Int
   private final var mFirstSenText: String?
   private final var mReadingText: String?
   private final val mTPXsEngineListener: TPXsEngineListener
   private final val mViewModel: DubBookViewMode
      private final get() {
         return null;
      }

   private final var mediaPlayer: MediaPlayer?
   private final var passCnt: Int
   private final var passDialog: CommonDialog?
   public final var playProgressStringBuilder: StringBuilder?
      internal set
   private final var previousPosition: Int
   private final var readedTime: Long
   public final var receiver: BroadcastReceiver
   private final val requestCode: Int
   private final var resolveCount: Int
   private final val runnableRecord: Runnable
   private final var secondScore: Int
   private final var sentenceIndexList: MutableList<Int>
   private final val staList: MutableList<DubStatisticsBean>
   private final var startTime: Long
   private final var studentTaskBookID: String?
   private final var studentTaskID: String?
   private final var studyAdapter: StudyCenterListViewAdapter?
   private final var textNum: Int
   private final var textTime: Long
   private final var textToSpeechProxy: TextToSpeechProxy?
   private final var timer: Timer?
   private final var toNext: Boolean
   private final var unBookPath: String?
   private final var userId: String?
   private final var wordFrequency: Int


   private fun calculateStrNumAndTime(str: String?) {
   }

   private fun checkCacheIndex() {
   }

   private fun downloadBook(downPath: String?, bookId: String?, bookVersion: String?, level: Int, bookName: String?, bookPwd: String?) {
   }

   @SuppressLint(["DefaultLocale"])
   private fun getFiles(filepath: String): Int {
      return 0;
   }

   private fun getReadBookPath(
      bookId: String?,
      bookVersion: String?,
      bookPwd: String?,
      downPath: String?,
      level: Int,
      bookName: String?,
      onFileZipListener: OnFileZipListener
   ) {
   }

   @SuppressLint(["DefaultLocale"])
   private fun getSentenceNum(strWord: String?, start: Int, text: String?, sentencesIndex: String?): Int {
      return 0;
   }

   @JvmStatic
   fun `initData$lambda-3`(var0: MakeBookActivity) {
   }

   private fun largeNeedScroll(indexInList: Int?, scrolltimes: Double, height: Int?) {
   }

   @JvmStatic
   fun `largeNeedScroll$lambda-13`(var0: MakeBookActivity, var1: Int) {
   }

   @JvmStatic
   fun `largeNeedScroll$lambda-13$lambda-12`(var0: MakeBookActivity, var1: Int) {
   }

   private fun loadDataBook() {
   }

   private fun play() {
   }

   @JvmStatic
   fun `play$lambda-19`(var0: MakeBookActivity, var1: java.lang.String, var2: ObservableEmitter) {
   }

   @JvmStatic
   fun `play$lambda-29$lambda-27`(var0: MakeBookActivity, var1: java.lang.String, var2: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-29$lambda-28`(var0: MakeBookActivity, var1: java.lang.String, var2: MediaPlayer, var3: Int, var4: Int): Boolean {
      return false;
   }

   @SuppressLint(["ObjectAnimatorBinding"])
   private fun playFavoriteAnim(isFavorite: Boolean) {
   }

   private fun playNotification(hintPath: String, block: () -> Unit) {
   }

   @JvmStatic
   fun `playNotification$lambda-30`(var0: MakeBookActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-31`(var0: MakeBookActivity, var1: Function0, var2: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-32`(var0: MakeBookActivity, var1: Function0, var2: MediaPlayer, var3: Int, var4: Int): Boolean {
      return false;
   }

   private fun positionHide(readingText1: String?, position: Int?, color: Int) {
   }

   private fun procReadOver(isCacheOverstep: Boolean) {
   }

   @SuppressLint(["StaticFieldLeak"])
   private fun readUserAgreementFromAsset(assetName: String, bookPath: String?, bookVersion: String?) {
   }

   @JvmStatic
   fun `readUserAgreementFromAsset$lambda-7`(var0: java.lang.String, var1: MakeBookActivity) {
   }

   private fun recogniseVolumeCallback(volume: Int) {
   }

   private fun removeReadedBook(bookVersion: String?): Int {
      return 0;
   }

   private fun removeReadedBookZIP(bookVersion: String?): Int {
      return 0;
   }

   @JvmStatic
   fun `runnableRecord$lambda-0`(var0: MakeBookActivity) {
   }

   private fun setFavoriteStatus() {
   }

   private fun showExitDialog() {
   }

   private fun showPassDialog() {
   }

   private fun startXS(strGrammar1: String?) {
   }

   private fun stopXsEngineOutResult() {
   }

   private fun timerTaskUpdate() {
   }

   private fun timerTaskUpdateCancel() {
   }

   private fun updateDataReadStatus(currentSentence1: Int) {
   }

   private fun updateReadStatusByTimer() {
   }

   private fun updateReadStatusNow() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun allSentence(allstr: String?) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun finish() {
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

   public open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun setStartReading(bIsStart: Boolean) {
   }

   public open fun setTag(): String {
      return null;
   }
}
