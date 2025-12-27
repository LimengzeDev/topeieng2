package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.media.MediaPlayer
import android.view.KeyEvent
import android.view.View
import androidx.annotation.RequiresApi
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.readbook.fragment.ReadBookIntegratedFragment
import com.tpln.readbook.model.PassScoreAndErrorTimesBean
import com.tpln.readbook.model.ReadBookModel
import com.tpln.sprint.bean.RepeatInfo
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.databinding.SprintIntegratedFollowUpActivityLayoutBinding
import com.tpln.sprint.viewmodel.SprintMainViewModel
import java.util.ArrayList

@Route(name = "i突破整合后的跟读界面", path = "/sprint/integratedfollowup")
class SprintIntegratedFollowUpActivity : UiStateActivity<SprintIntegratedFollowUpActivityLayoutBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var bookList: List<ReadBookModel>?
   private final var currentReadFailTime: Long
   private final var currentReadTime: Long
   private final var currentSentence: Int
   public final var homekeyBroadcastReceiver: BroadcastReceiver?
      internal set
   private final var isErrorModel: Boolean
   private final var isNeedFinish: Boolean
   private final var isNeedUpdate: Boolean
   private final var isPassList: MutableList<Int>?
   private final var isReadAloudModel: Int
   private final var isShowTransient: Boolean
   private final var jumpPassNum: Int
   public final var ldsqData: String
      private set
   private final var mIsRecord: Boolean
   private final val mScreenStatusListener: ScreenStatusListener
      private final get() {
         return null;
      }

   private final val mStatisticService: StatisticService?
   private final val mainViewModel: SprintMainViewModel
      private final get() {
         return null;
      }

   private final var mediaPlayer: MediaPlayer?
   private final var mparagraphNoList: ArrayList<Int>?
   public final var readBookFragment: ReadBookIntegratedFragment?
      internal set
   public final var readingInfo: PassScoreAndErrorTimesBean?
      internal set
   public final var spprintIntegratedConfiguration: RepeatInfo?
      private set
   public final var sprintCourseId: String
      private set
   public final var sprintDataType: Int
      internal set
   private final var startTime: Long
   private final var timingObserver: TimingObserver?


   private fun backDialogShow() {
   }

   private fun checkIsReadIndex() {
   }

   private fun getBookReadDate(sprintDataType: Int): MutableList<ReadBookModel>? {
      return null;
   }

   private fun initCurrentIndex() {
   }

   private fun initFragment() {
   }

   @JvmStatic
   fun `initObserve$lambda-11`(var0: SprintIntegratedFollowUpActivity, var1: SprintUpdateReturnBean) {
   }

   private fun initPassData(isFist: Boolean, isPassString: String) {
   }

   private fun initShowPrompt() {
   }

   @JvmStatic
   fun `initShowPrompt$lambda-14$lambda-13`(var0: SprintIntegratedFollowUpActivityLayoutBinding, var1: SprintIntegratedFollowUpActivity) {
   }

   private fun initTitleDes() {
   }

   private fun playAudio() {
   }

   private fun playClick() {
   }

   private fun playNextSentence(readPass: Boolean) {
   }

   private fun removeLdbus() {
   }

   private fun setPlayStatus(playBtnStatus: Int) {
   }

   @JvmStatic
   fun `setPlayStatus$lambda-16$lambda-15`(var0: SprintIntegratedFollowUpActivity, var1: SprintIntegratedFollowUpActivityLayoutBinding) {
   }

   private fun stopXsEngineOutResult() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun getCurrentSentenceIndex(): Int {
      return 0;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   @SuppressLint(["SetTextI18n"])
   @RequiresApi(23)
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

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   public open fun resumeRemoteData() {
   }
}
