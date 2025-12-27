package com.tpln.deepread.fragment

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.Context
import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.text.SpannableStringBuilder
import android.view.View
import android.view.View.OnClickListener
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.basecommon.database.PutReadStatusModel
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.AddAndDeleLabelModel
import com.tpln.deepread.bean.ReadStatusModel
import com.tpln.deepread.bean.TranslateModel
import com.tpln.deepread.bean.UnderlineWord
import com.tpln.deepread.bean.LabelListResponse.DataBean
import com.tpln.deepread.common.adapter.StudyCenterListViewNewAdapter
import com.tpln.deepread.databinding.FragmentDeepreadStudyBinding
import com.tpln.deepread.dialog.AutoHVDialog
import com.tpln.deepread.model.DeepReadStudyViewModel
import com.tpln.deepread.olddialog.LookUpDialog
import com.tpln.deepread.provider.ReadProvider
import com.tpln.deepread.utilsremote.tts.TextToSpeechProxy
import com.tpln.deepread.viewtoremote.DictContentDialog
import com.tpln.deepread.viewtoremote.popwindow.CollectPopupWindow
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result.Error
import com.tpln.xsengine.interfaces.TPXsEngineListener
import io.realm.RealmResults
import java.io.File
import java.io.FileInputStream
import java.util.HashMap
import java.util.Timer
import me.jessyan.autosize.internal.CancelAdapt

@Route(name = "精读书籍听读", path = "/deepread/deepreadstudy")
class DeepReadStudyFragment : UiStateFragment<FragmentDeepreadStudyBinding>, CancelAdapt, OnClickListener, StudyCenterListViewNewAdapter.getLongClickListener {
   @JvmStatic
   public DeepReadStudyFragment.Companion Companion = new DeepReadStudyFragment.Companion(null);
   @JvmStatic
   private long SPECIAL_CODE = -100L;
   @JvmStatic
   private java.lang.String TAG = "DeepReadStudyFragment";

   private final var HIDE_COLOR: Int
   public final val ID_VOLUME: IntArray
   private final val KIsAddFavorite: Int
   private final val KIsDeleteFavorite: Int
   private final val KOneString: String
   private final var KPassScore: Int
   private final val KReadingModelFour: Int
   private final val KReadingModelOne: Int
   private final val KReadingModelThree: Int
   private final val KReadingModelTwo: Int
   private final val KReadingModelZero: Int
   private final var XSText: String?
   public final val YouDaoDoctype: String
   public final val YouDaoKey: String
   public final val YouDaoType: String
   private final var allcontent: String?
   private final var bIsReading: Boolean
   private final var bofang: Int
   private final var bookContentList: MutableList<MutableMap<String, String?>>?
   private final var bookPath: String?
   private final var color: Int
   private final var curReadCount: Int
   private final var currentBookId: String?
      private final get() {
         return null;
      }

   private final var currentReadTimeTotal: Long
   private final var currentSentence: Int
   private final var dictContentDialog: DictContentDialog?
   private final var dictDialog: LookUpDialog?
   private final var displayContentList: MutableList<MutableMap<String, Any?>>?
   private final var endIndex: Int
   private final var endSentence: String?
   private final var endSentenceIndex: Int
   private final var file: File?
   private final var firstScore: Int
   private final var fis: FileInputStream?
   public final var footerView: View?
      internal set
   private final var gLocalScoreThr: Int
   private final var gLocalScoreThrNum: Int
   private final var getIsFavorite: Int
   private final var handler: Handler?
   private final var hasInitView: Boolean
   private final var height: Int
   private final var iStartTime: Long
   private final var imageType: String?
   private final var isCanNull: Boolean
   private final var isCanTry: Boolean
   private final var isComplate: Boolean
   private final var isHaveStop: Boolean
   private final var isHiddenBar: Boolean
   private final var isHiddenHere: Boolean
   private final var isLoad: Boolean
   private final var isMiddleShow: Boolean
   private final var isPlaying: Boolean
   private final var isSetBg: Boolean
   private final var isSilentReading: Boolean
   public final var isTranslate: Boolean
      internal set
   private final var isXKBEntrance: Boolean
   private final var lastMoveDistance: Int
   private final var lastVisibleItem: Int
   private final var lastcontent: Int
   private final var mAddAndDeleLabel: AddAndDeleLabelModel?
   private final var mBuild: SpannableStringBuilder?
   private final var mColor: Int
   private final var mEntrance: Boolean
   private final var mIsRecord: Boolean
   private final var mItemContent: String?
   private final var mListLabels: MutableList<DataBean>?
   private final val mMapLabel: HashMap<Int, Boolean>?
   public final var mModel: TranslateModel?
      internal set
   private final var mPopup: CollectPopupWindow?
   private final var mReadStatusModel: ReadStatusModel?
   private final var mReadingText: String?
   private final val mRetainContent: String
   public final var mRunnable1: Runnable
      internal set
   public final var mRunnableFavorite: Runnable
      internal set
   private final val mTPXsEngineListener: TPXsEngineListener
   private final var mTaskBookType: Int
   private final var mTv: TextView?
   public final lateinit var mcontext: Context
      internal set
   private final var md5base: String?
   private final var mediaPlayer: MediaPlayer?
   private final var passCnt: Int
   private final var passDialog: AutoHVDialog?
   public final val passKey: String
   private final var previousPosition: Int
   private final var readPass: Boolean
   public final var readProvider: ReadProvider?
      internal set
   private final var readedTime: Long
   private final var receiver: BroadcastReceiver
   private final var reportText: String
   private final var resolveCount: Int
   private final var secondScore: Int
   public final var selectDialog: Dialog?
      internal set
   private final var selectsentence: String?
   private final var selectsentenceIndex: Int
   public final var sentenceNum: Int
      internal set
   private final var startSentence: String?
   public final var startTime: Long
      internal set
   private final val strTeacherTaskID: String
   public final var strWord: String?
      internal set
   private final var studentTaskBookID: String?
   private final var studentTaskID: String?
   private final var study_adapter: StudyCenterListViewNewAdapter?
   public final var textNum: Int
      internal set
   public final var textTime: Long
      internal set
   private final var textToSpeechProxy: TextToSpeechProxy?
   private final var timer: Timer?
   private final var toNext: Boolean
   public final val viewModel: DeepReadStudyViewModel
      public final get() {
         return null;
      }

   private final var wordFrequency: Int


   private fun UpdateReadStatusByTimer() {
   }

   private fun aboutErroStatus(result: Error<*>) {
   }

   private fun assignViews() {
   }

   private fun calculateStrNumAndTime(str: String?) {
   }

   private fun cancelPlay() {
   }

   private fun deepReadNext() {
   }

   private fun disPross() {
   }

   private fun errorFor31And150() {
   }

   private fun firstinitdata() {
   }

   @JvmStatic
   fun `firstinitdata$lambda-10`(var0: DeepReadStudyFragment) {
   }

   private fun getReadData(iSilentReading: Boolean) {
   }

   private fun getReadDataErr() {
   }

   private fun getSentenceNum(strWord: String?, start: Int, text: String?, sentencesIndex: String?): Int {
      return 0;
   }

   private fun hidOrShowTranShowBotBg(show: Boolean) {
   }

   @JvmStatic
   fun `hidOrShowTranShowBotBg$lambda-51`(var0: DeepReadStudyFragment) {
   }

   private fun initLiveDataListener() {
   }

   private fun initReadAll() {
   }

   private fun initReadData(): Boolean {
      return false;
   }

   private fun itemShowAll(indexInList: Int, currentContent: String) {
   }

   @JvmStatic
   fun `itemShowAll$lambda-33`(var0: DeepReadStudyFragment, var1: Int) {
   }

   @JvmStatic
   fun `mRunnable1$lambda-3`(var0: DeepReadStudyFragment) {
   }

   @JvmStatic
   fun `mRunnableFavorite$lambda-16`(var0: DeepReadStudyFragment) {
   }

   private fun needScrollToPosition(indexInList: Int, currentContent: String) {
   }

   @JvmStatic
   fun `needScrollToPosition$lambda-32`(var0: DeepReadStudyFragment, var1: Int, var2: java.lang.String) {
   }

   @JvmStatic
   fun `onPause$lambda-13`(var0: DeepReadStudyFragment) {
   }

   private fun play() {
   }

   @JvmStatic
   fun `play$lambda-25$lambda-22`(var0: DeepReadStudyFragment, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-25$lambda-23`(var0: DeepReadStudyFragment, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-25$lambda-24`(var0: DeepReadStudyFragment, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   @JvmStatic
   fun `play$lambda-30$lambda-27`(var0: DeepReadStudyFragment, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-30$lambda-28`(var0: DeepReadStudyFragment, var1: java.lang.String, var2: MediaPlayer) {
   }

   @JvmStatic
   fun `play$lambda-30$lambda-29`(var0: DeepReadStudyFragment, var1: java.lang.String, var2: MediaPlayer, var3: Int, var4: Int): Boolean {
      return false;
   }

   @JvmStatic
   fun `play$lambda-31`(var0: DeepReadStudyFragment) {
   }

   @SuppressLint(["ObjectAnimatorBinding"])
   private fun playFavoriteAnim(isFavorite: Boolean) {
   }

   private fun playNotification(path: String) {
   }

   @JvmStatic
   fun `playNotification$lambda-37$lambda-34`(var0: DeepReadStudyFragment, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-37$lambda-35`(var0: DeepReadStudyFragment, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playNotification$lambda-37$lambda-36`(var0: DeepReadStudyFragment, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun procReadOver() {
   }

   private fun putReadStatus(putReadStatusModel: RealmResults<PutReadStatusModel>?, hasDialog: Boolean) {
   }

   private fun readUserAgreementFromAsset(assetName: String, bookPath: String?, iSilentReading: Boolean) {
   }

   private fun resetPlayer() {
   }

   private fun selectSilentReading() {
   }

   private fun sendTranDialogStatusChangeMsg(show: Boolean) {
   }

   private fun setEnd() {
   }

   private fun setFavoriteStatus() {
   }

   private fun setStart() {
   }

   private fun setStartWL() {
   }

   @JvmStatic
   fun `showPopup$lambda-1`(var0: DeepReadStudyFragment) {
   }

   private fun showProgressDialog(resource: Int?) {
   }

   private fun showReport(type: String) {
   }

   private fun showUnderLineWord(mUnderlineWord: UnderlineWord?) {
   }

   @JvmStatic
   fun `showUnderLineWord$lambda-15`(var0: UnderlineWord, var1: DeepReadStudyFragment) {
   }

   @JvmStatic
   fun `showUnderLineWord$lambda-15$lambda-14`(var0: DeepReadStudyFragment) {
   }

   private fun startXS(text: String?) {
   }

   private fun timerTaskUpdate() {
   }

   private fun timerTaskUpdateCancel() {
   }

   private fun translateWord() {
   }

   private fun translateWordResponse(id: Int) {
   }

   private fun updateReadLog() {
   }

   private fun updateStudyStatus() {
   }

   public override fun allSentence(allstr: String?, view: TextView?, itemContent: String?, builder: SpannableStringBuilder?) {
   }

   public fun allSentenceDisBg() {
   }

   public fun allSentenceShowBg(viewHere: TextView?, itemContent: String?, builder: SpannableStringBuilder?) {
   }

   public fun allWordDisBg() {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun getSentenceLabel() {
   }

   public fun getStartAndEndIndex() {
   }

   public fun getTranslateModel(bundle: Bundle?, type: Int): TranslateModel? {
      return null;
   }

   public open fun initArgus() {
   }

   public fun initBefore() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public open fun onDestroy() {
   }

   public open fun onDestroyView() {
   }

   public open fun onDetach() {
   }

   public open fun onPause() {
   }

   public open fun onResume() {
   }

   public fun positionHide(readingText: String?, position: Int, color: Int) {
   }

   public fun recognise_volume_callback(volume: Int) {
   }

   public fun reflash() {
   }

   public fun scrollToPosition() {
   }

   public fun setStartReading(bIsStart: Boolean) {
   }

   public fun showPassDialog() {
   }

   public fun showPopup(allstr: String?, viewHere: TextView?) {
   }

   public fun stopXsEngineOutResult() {
   }

   public fun translateSentenceResponse(id: Int) {
   }

   public fun translateStop() {
   }

   public fun updateReadStatus(currentSentence: Int, isPass: Boolean) {
   }

   companion object Companion private constructor() {
      public final val SPECIAL_CODE: Long
      public final val TAG: String

   }
}
