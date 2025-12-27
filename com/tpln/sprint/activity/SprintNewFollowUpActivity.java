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
import com.tpln.readbook.fragment.ReadBookFragment
import com.tpln.readbook.model.ReadBookModel
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.databinding.SprintNewFollowUpActivityLayoutBinding
import com.tpln.sprint.viewmodel.SprintMainViewModel

@Route(name = "i突破新跟读界面", path = "/sprint/newfollowup")
class SprintNewFollowUpActivity : UiStateActivity<SprintNewFollowUpActivityLayoutBinding> {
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
   private final var isPassString: String
   private final var isReadAloudModel: Int
   private final var isShowTransient: Boolean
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
   private final var notPassNum: Int
   private final var playBtnStatus: Int
   public final var readBookFragment: ReadBookFragment?
      internal set
   private final var readFailNum: Int
   public final var sprintCourseId: String
      private set
   private final var startTime: Long
   private final var timingObserver: TimingObserver?


   private fun backDialogShow() {
   }

   private fun ctrlPlayBtnStatus() {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-18$lambda-15`(var0: SprintNewFollowUpActivityLayoutBinding) {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-18$lambda-17`(var0: SprintNewFollowUpActivity, var1: SprintNewFollowUpActivityLayoutBinding) {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-18$lambda-17$lambda-16`(var0: SprintNewFollowUpActivityLayoutBinding) {
   }

   private fun initFragment() {
   }

   private fun initIndex() {
   }

   @JvmStatic
   fun `initObserve$lambda-11`(var0: SprintNewFollowUpActivity, var1: SprintUpdateReturnBean) {
   }

   private fun initPassData() {
   }

   private fun isReadPass(readPass: Boolean) {
   }

   private fun isShowPrompt() {
   }

   @JvmStatic
   fun `isShowPrompt$lambda-14$lambda-13`(var0: SprintNewFollowUpActivity, var1: SprintNewFollowUpActivityLayoutBinding) {
   }

   private fun playAudio() {
   }

   @JvmStatic
   fun `playAudio$lambda-19`(var0: SprintNewFollowUpActivity) {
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
