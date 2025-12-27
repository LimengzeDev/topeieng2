package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.ScreenStatusListener
import com.tpln.core.utils.timing.TimingObserver
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.question.entity.QuestionEntity
import com.tpln.question.entity.StuAnswer
import com.tpln.sprint.bean.SprintUpdateReturnBean
import com.tpln.sprint.databinding.EnsprintActivityNewLongDifficultSentenceQuestionBinding
import com.tpln.sprint.view.StarView.StarState
import com.tpln.sprint.view.dialog.StepGuideStartDialog
import com.tpln.sprint.viewmodel.SprintLongDifficultSentenceViewModel

@Route(name = "长难句2.0做题", path = "/difficultsentencenew/drill")
class EnsprintNewLongDifficultSentenceQuestionActivity : UiStateActivity<EnsprintActivityNewLongDifficultSentenceQuestionBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final val FIRST_NEW_LONG_SENTENCE_MMKV_KEY: String
   public final var entityJson: String
      private set
   public final val errortimingObserver: TimingObserver
   private final var isError: Boolean
   private final var isShowDialog: Boolean
   private final var isShowTipsDialog: Boolean
   private final var ldsqData: QuestionEntity?
   private final val mScreenStatusListener: ScreenStatusListener
      private final get() {
         return null;
      }

   private final val mStatisticService: StatisticService?
   private final var oktimes: MutableMap<String, Long>
   public final var selectorIndex: Int
      private set
   public final var selectorMaxIndex: Int
      private set
   public final var sprintCourseId: String
      private set
   private final var stepGuideStartDialog: StepGuideStartDialog?
   private final var steptimes: MutableMap<String, Long>
   private final var stuAnswer: StuAnswer?
   private final var times: MutableMap<String, Long>
   private final val viewModel: SprintLongDifficultSentenceViewModel
      private final get() {
         return null;
      }



   @SuppressLint(["SuspiciousIndentation"])
   private fun back() {
   }

   private fun dialogGudieTipsDismiss() {
   }

   private fun getSeentenceQuestionTime(): Long {
      return 0L;
   }

   private fun getStepKey(): String {
      return null;
   }

   private fun goDescriptionPage(isFistShow: Boolean) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: EnsprintNewLongDifficultSentenceQuestionActivity, var1: SprintUpdateReturnBean) {
   }

   private fun initQuestion() {
   }

   @JvmStatic
   fun `initView$lambda-4$lambda-2`(var0: EnsprintNewLongDifficultSentenceQuestionActivity, var1: View, var2: MotionEvent): Boolean {
      return false;
   }

   private fun setBtnSubmitEnable(enable: Boolean) {
   }

   private fun showErrorTips(submitNumber: Int, lookSilkBagNumber: Int) {
   }

   private fun showTipShow() {
   }

   private fun submit() {
   }

   private fun tipShow(starState: StarState, submitNumber: Int, lookSilkBagNumber: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun getFirstNewLongSentence(): Boolean {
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

   @SuppressLint(["ClickableViewAccessibility"])
   public open fun initView() {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onRestart() {
   }

   protected open fun onResume() {
   }

   protected open fun onStart() {
   }

   public fun setFirstNewLongSentence() {
   }

   public fun setStartTime() {
   }

   public fun stopTimer() {
   }
}
