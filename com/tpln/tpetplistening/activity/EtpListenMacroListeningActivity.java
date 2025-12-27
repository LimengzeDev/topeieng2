package com.tpln.tpetplistening.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.view.KeyEvent
import androidx.annotation.RequiresApi
import androidx.lifecycle.MutableLiveData
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetplistening.bean.EtpListenMacroRepeatLoopItem
import com.tpln.tpetplistening.bean.EtpListenMacroTimingStopItem
import com.tpln.tpetplistening.bean.ReadBookModel
import com.tpln.tpetplistening.databinding.ActivityEtplistenMacroListeningLayoutBinding
import com.tpln.tpetplistening.dialog.EtpListenMacroListDialog
import com.tpln.tpetplistening.dialog.EtpListenMacroRepeatLoopDialog
import com.tpln.tpetplistening.dialog.EtpListenMacroRightTopSetDialog
import com.tpln.tpetplistening.dialog.EtpListenMacroStopPlaySetDialog
import com.tpln.tpetplistening.dialog.EtpListenMacroVocabularyMarkDialog
import com.tpln.tpetplistening.dialog.EtpListenMacroVocabularyMarkDialog.MarkState
import com.tpln.tpetplistening.fragment.EtpListenMacroListeningFragment
import com.tpln.tpetplistening.view.SentenceModelView.SentenceModelState
import com.tpln.tpetplistening.viewModel.CollectionModel
import com.tpln.tpetplistening.viewModel.ETPListenMacroViewModel
import com.tpln.tpetplistening.viewModel.ExamLevels
import com.tpln.tpetplistening.viewModel.ModelShow
import com.tpln.tpetplistening.viewModel.ResourceInfo
import com.tpln.tpetplistening.viewModel.SettlementModel
import com.tpln.view.dialog.BaseLoadingDialog

@Route(name = "泛听首页", path = "/app/macrolistening")
class EtpListenMacroListeningActivity : UiStateActivity<ActivityEtplistenMacroListeningLayoutBinding> {
   private final var bookList: MutableList<ReadBookModel>?
   private final var currentSentence: Int
   private final var dataPath: String
   private final var enterInfo: Int
   private final var etpListenMacroListDialog: EtpListenMacroListDialog?
   private final var etpListenMacroRepeatLoopDialog: EtpListenMacroRepeatLoopDialog?
   private final var etpListenMacroRightTopSetDialog: EtpListenMacroRightTopSetDialog?
   private final var etpListenMacroStopPlaySetDialog: EtpListenMacroStopPlaySetDialog?
   private final var etpListenMacroVocabularyMarkDialog: EtpListenMacroVocabularyMarkDialog?
   public final var homekeyBroadcastReceiver: BroadcastReceiver?
      internal set
   private final var initbookList: MutableList<ReadBookModel>?
   private final var isFirstLoadData: Boolean
   private final var isUpataSunccess: Boolean
   private final var listenSourceId: String
   private final var listenSourceType: String
   private final var listenSourceTypeIndex: String
   private final var loadingDialog: BaseLoadingDialog?
   private final val mScreenStatusListener: ScreenStatusListener
      private final get() {
         return null;
      }

   public final val mSmartGoHomeService: SmartGoHomeService?
      public final get() {
         return null;
      }

   public final val mStatisticService: StatisticService?
      public final get() {
         return null;
      }

   private final var mTabInfoList: List<ModelShow>?
   private final var mainViewModel: ETPListenMacroViewModel?
   private final var mresourceInfoIndex: Int
   private final var mresourceInfoList: List<ResourceInfo>?
   private final var mresourceInfoListLoop: MutableList<EtpListenMacroRepeatLoopItem>?
   private final var mresourceInfoLoopListIndex: Int
   private final var noUpdataTimeNumber: Long
   private final var pageNo: Long
   private final var pageSize: Long
   public final var readBookFragment: EtpListenMacroListeningFragment?
      internal set
   private final var startIndex: Int
   private final var timeStart: Int
   private final var timingObserver: TimingObserver?
   private final var timingStopItem: EtpListenMacroTimingStopItem?
   private final var vocabularyMarkModel: MutableLiveData<MarkState>


   private fun backDialogShow() {
   }

   private fun closeModelView() {
   }

   private fun closeSpeedView() {
   }

   private fun getCollectionData(collectionModel: CollectionModel?, isFistLoad: Boolean) {
   }

   private fun getInfoLoopData(): EtpListenMacroRepeatLoopItem? {
      return null;
   }

   private fun getListenSource(resourceId: String, resourceVersion: String, downloadPath: String, pwd: String, resourceType: String, isAutoPlay: Boolean) {
   }

   private fun getRecentLearningListData(collectionModel: CollectionModel?, isFistLoad: Boolean) {
   }

   private fun getRecentPlayData(resourceList: List<ResourceInfo>?) {
   }

   private fun initBookReadDate(dataPath: String, onSuccess: () -> Unit) {
   }

   private fun initFragment() {
   }

   private fun initLastData(last: SentenceModelState) {
   }

   private fun initPageData() {
   }

   private fun lastArticle() {
   }

   private fun nextArticle(isAutoPlay: Boolean) {
   }

   private fun noUpdataTime(isLast: Boolean, isUpArticle: Boolean) {
   }

   private fun playClick() {
   }

   private fun playLongtimeClick() {
   }

   private fun preArticle(isAutoPlay: Boolean) {
   }

   private fun setPlayStatus(playBtnStatus: Int) {
   }

   private fun showLoadDialog(string: String) {
   }

   private fun showLoopSetDialog(resourceList: MutableList<EtpListenMacroRepeatLoopItem>) {
   }

   private fun showModelView() {
   }

   private fun showRightTopSetDialog() {
   }

   private fun showVocabularyMarkDialog(data: ExamLevels?) {
   }

   private fun updataMacroTimeLiveData(settlementModel: SettlementModel?, isLast: Boolean, isUpArticle: Boolean, isNextPlay: Boolean) {
   }

   private fun updataTime(isLast: Boolean, isUpArticle: Boolean, isNextPlay: Boolean, onSuccess: () -> Unit) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun getCurrentSentenceIndex(): Int {
      return 0;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun getVocabularyData(isFistLoad: Boolean, onSuccess: (MutableList<String>) -> Unit) {
   }

   public open fun initArgus() {
   }

   @SuppressLint(["SetTextI18n"])
   @RequiresApi(23)
   public open fun initData() {
   }

   public open fun initObserve() {
   }

   @SuppressLint(["ClickableViewAccessibility"])
   public open fun initView() {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   public fun resetPlayComplete() {
   }

   public open fun resumeRemoteData() {
   }
}
