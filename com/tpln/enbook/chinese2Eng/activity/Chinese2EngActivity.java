package com.tpln.enbook.chinese2Eng.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.View.OnClickListener
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil
import com.tpln.enbook.chinese2Eng.EnBookChineseViewModel
import com.tpln.enbook.chinese2Eng.bean.Question
import com.tpln.enbook.chinese2Eng.bean.TranslationSettlementData
import com.tpln.enbook.databinding.EnbookActivityChineseToEnglishBinding
import com.tpln.enbook.readBook.bean.QuestionInfo
import com.tpln.enbook.readBook.bean.SkipBookInfo
import com.tpln.enbook.readBook.dialog.ChineseToEnlishResultMenuDialog
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.EnCommonTipsDialog
import com.tpln.view.dialog.MedSkipDialog
import com.tpln.webview.HomeKeyReceiver
import com.tpln.xsengine.interfaces.TPXsEngineListener

class Chinese2EngActivity : UiStateActivity<EnbookActivityChineseToEnglishBinding>, OnClickListener {
   private final val MIN_CLICK_DELAY_TIME: Int
   private final var animationType: Int
   private final var bookJsonPath: String
   private final var bookPath: String
   private final var currentArr: MutableSet<Int>?
   private final var currentBookId: String
   private final var currentListeningReadSecond: Long
   private final var currentPlayIndex: Int
   private final var currentSentence: Int
   private final var englishVoicePath: String
   private final val errPath: String
   private final val errRunnable: Runnable
   private final var firstPassNum: Int
   private final var gLocalScore: Int
   private final var isAvGame: Int
   private final var isBeepMedia: Boolean
   private final var isFavorite: Int
   private final var isFirst: Boolean
   private final var isGuideMedia: Boolean
   private final var isInitOk: Boolean
   private final var isListenRead: Boolean
   private final var isPlayGuideMediaType: Int
   private final var isPlayRecordJson: Boolean
   private final var isPlayRightNotification: Boolean
   private final var isPlayWrongNotification: Boolean
   private final var isShowDialog: Boolean
   private final var isStartHint: Boolean
   private final var isTest: Int
   private final var isTranslateFinish: Boolean
   private final var jumpDialogShowing: Boolean
   private final var lastClickTime: Long
   private final var listData: MutableList<Question>?
   private final var listShowData: MutableList<Question>?
   private final var listeningPassIndex: StringBuilder
   private final var listeningReadSecond: Long
   private final var mAudioSource: String
   private final var mAvResourceType: Int?
   private final var mAvSeasonId: String?
   private final var mAvSeasonName: String?
   private final var mAvSeriesName: String?
   private final var mExitType: Int
   private final var mHomeKeyReceiver: HomeKeyReceiver?
   private final var mIsRecord: Boolean
   public final var mMedSkipDialog: MedSkipDialog?
      internal set
   private final var mMediaIsPlaying: Boolean
   private final var mNeedReplay: Boolean
   private final var mQuestionList: MutableList<Question>?
   private final var mSingleSkip: Int?
   private final var mSkipAll: Int?
   private final val mTPXsEngineListener: TPXsEngineListener
   private final var map: MutableMap<Int, Boolean>?
   private final var mediaPlayer: MediaPlayerUtil?
   private final var menuDialog: ChineseToEnlishResultMenuDialog?
   private final var optionsViews: MutableList<TextView>
   private final var passCnt: Int
   private final val receiver: BroadcastReceiver
   private final var selectItemNum: Int
   private final var selectTag: Int
   private final var showItemList: MutableList<Int>?
   private final var skipBook: Int
   private final var startRecordTime: Long
   private final var startTime: Long
   private final var startTranslateTime: Long
   private final var textTime: Long
   private final var totalNum: Int
   private final var translationPassIndex: StringBuilder
   private final var translationReadSecond: Long
   private final val viewModel: EnBookChineseViewModel
      private final get() {
         return null;
      }

   private final var xsText: String


   private fun backToMedHome() {
   }

   private fun beepMediaCompletion() {
   }

   private fun collectSensor() {
   }

   @JvmStatic
   fun `errRunnable$lambda-41`(var0: Chinese2EngActivity) {
   }

   private fun exitBindTrack() {
   }

   private fun generate40SettlementErrorDialog(context: Context, clickOk: () -> Unit, cancel: (() -> Unit)?): EnCommonTipsDialog {
      return null;
   }

   private fun getAnswerMapInfo(): List<QuestionInfo> {
      return null;
   }

   private fun getAudioDuration(filePath: String?): Long? {
      return null;
   }

   private fun getAvGradeTypeStr(): String {
      return null;
   }

   private fun getCurrentItemData() {
   }

   private fun getListDataSenContentEn(index: Int): String {
      return null;
   }

   private fun getRandomListData(): MutableSet<Int>? {
      return null;
   }

   private fun getRecordResult(score: Int) {
   }

   private fun getVoicePath(sentenceIndex: Int, isChinese: Boolean): String {
      return null;
   }

   private fun guideMediaCompletion() {
   }

   @JvmStatic
   fun `initObserve$lambda-13`(var0: Chinese2EngActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: Chinese2EngActivity, var1: Any) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: Chinese2EngActivity, var1: SkipBookInfo) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: Chinese2EngActivity, var1: TranslationSettlementData) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: Chinese2EngActivity, var1: Result) {
   }

   private fun initSysHomeListener() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-17$lambda-16`(var0: View) {
   }

   private fun initXsEngine() {
   }

   private fun isFastClick(): Boolean {
      return false;
   }

   private fun openAvSettlementPage(result: TranslationSettlementData?) {
   }

   private fun optionClickable(flag: Boolean) {
   }

   private fun pauseGame() {
   }

   private fun playChineseVoice() {
   }

   private fun playEnglishSentenceVoice() {
   }

   private fun playGuideMediaMp3(type: Int) {
   }

   private fun playJsonAnimation(type: Int) {
   }

   private fun playNotification(path: String) {
   }

   private fun playTryAgainVoice() {
   }

   private fun playVoicePath(voicePath: String) {
   }

   @JvmStatic
   fun `playVoicePath$lambda-28`(var0: Chinese2EngActivity, var1: java.lang.String) {
   }

   private fun resumeGame() {
   }

   private fun setClickEnabled(isEnabled: Boolean) {
   }

   private fun setStartReading() {
   }

   @SuppressLint(["UseCompatLoadingForDrawables"])
   private fun showAnswerOptionView() {
   }

   private fun showMedSkipDialog() {
   }

   private fun showProgress(current: Int?, total: Int?, right: Int?, wrong: Int?) {
   }

   private fun showSettlementRetryDialog() {
   }

   private fun startXsEngine() {
   }

   private fun stopXsEngineOutResult() {
   }

   private fun xsVolumeChange(volume: Int) {
   }

   public fun bindTrackMedSkipNew(trackCodeParam: String) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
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

   public fun insertTranslationEnglish() {
   }

   public open fun onBackPressed() {
   }

   @SuppressLint(["UseCompatLoadingForDrawables"])
   @SensorsDataInstrumented
   public open fun onClick(v: View?) {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected open fun onStop() {
   }

   public open fun resumeRemoteData() {
   }
}
