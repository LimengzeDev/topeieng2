package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.graphics.Typeface
import android.media.MediaPlayer
import android.view.KeyEvent
import android.view.View
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.sprint.bean.SprintShowListBean
import com.tpln.sprint.bean.SprintTvClickBean
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.databinding.SprintFollowUpActivityLayoutBinding
import com.tpln.sprint.databinding.SprintItemFollowUpBinding
import com.tpln.sprint.viewmodel.SprintMainViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.xsengine.interfaces.TPXsEngineListener
import java.util.ArrayList

@Route(name = "i冲刺跟读界面", path = "/sprint/followup")
class SprintFollowUpActivity : UiStateActivity<SprintFollowUpActivityLayoutBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var XSText: String
   private final var currentParagraph: Int
   private final var currentReadFailTime: Long
   private final var currentReadTime: Long
   private final var currentSentence: Int
   private final var examPaperId: String
   public final var homekeyBroadcastReceiver: BroadcastReceiver?
      internal set
   private final var isHaveTitle: Boolean
   private final var isNeedFinish: Boolean
   private final var isNeedUpdate: Boolean
   private final var isPass: ArrayList<Boolean>
   private final var isPassString: String
   private final var isReadAloudModel: Int
   private final var isShowHintDialog: Boolean
   private final var layoutManager: LinearLayoutManager?
   public final var ldsqData: String
      private set
   private final var lexiconProvider: LexiconProvider?
   private final var lexiconText: String
   private final var mIsRecord: Boolean
   private final val mStatisticService: StatisticService?
   private final val mTPXsEngineListener: TPXsEngineListener
   private final val mainViewModel: SprintMainViewModel
      private final get() {
         return null;
      }

   private final var mediaPlayer: MediaPlayer?
   private final var notPassNum: Int
   private final var playBtnStatus: Int
   private final var readFailNum: Int
   private final var readList: ArrayList<SprintTvClickBean>
   private final var readShowList: ArrayList<SprintShowListBean>?
   private final var screenHeight: Int
   private final var scrollY: Int
   private final val serverName: String
   public final var sprintCourseId: String
      private set
   private final val sprintFollowUpAdapter: BaseRVSimpleAdapter<SprintShowListBean, SprintItemFollowUpBinding>
      private final get() {
         return null;
      }

   private final var startTime: Long
   private final var timingObserver: TimingObserver?
   private final var typeFace: Typeface?


   private fun backDialogShow() {
   }

   private fun ctrlPlayBtnStatus() {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-17$lambda-13`(var0: SprintFollowUpActivityLayoutBinding) {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-17$lambda-14`(var0: SprintFollowUpActivity) {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-17$lambda-16`(var0: SprintFollowUpActivity, var1: SprintFollowUpActivityLayoutBinding) {
   }

   @JvmStatic
   fun `ctrlPlayBtnStatus$lambda-17$lambda-16$lambda-15`(var0: SprintFollowUpActivityLayoutBinding) {
   }

   private fun getCurrentParagraph() {
   }

   private fun getCurrentReadSentence(tvContent: TextView, position: Int) {
   }

   private fun getReadFailSentence(tvContent: TextView, sprintShowListBean: SprintShowListBean) {
   }

   @JvmStatic
   fun `initData$lambda-6$lambda-5$lambda-4$lambda-3`(var0: SprintFollowUpActivity, var1: View, var2: Int, var3: Int, var4: Int, var5: Int) {
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: SprintFollowUpActivity, var1: SprintUpdateReturnBean) {
   }

   private fun isNeedScroll() {
   }

   private fun isReadPass(readPass: Boolean) {
   }

   private fun isShowPrompt() {
   }

   private fun isTfYs(): Boolean {
      return false;
   }

   private fun playAudio(index: Int) {
   }

   @JvmStatic
   fun `playAudio$lambda-26$lambda-22`(var0: SprintFollowUpActivity) {
   }

   @JvmStatic
   fun `playAudio$lambda-26$lambda-23`(var0: SprintFollowUpActivity, var1: MediaPlayer, var2: MediaPlayer) {
   }

   @JvmStatic
   fun `playAudio$lambda-26$lambda-24`(var0: SprintFollowUpActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playAudio$lambda-26$lambda-25`(var0: SprintFollowUpActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun playBeep() {
   }

   @JvmStatic
   fun `playBeep$lambda-37$lambda-34`(var0: MediaPlayer, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playBeep$lambda-37$lambda-35`(var0: SprintFollowUpActivity, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `playBeep$lambda-37$lambda-36`(var0: SprintFollowUpActivity, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   private fun startEvaluation() {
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
