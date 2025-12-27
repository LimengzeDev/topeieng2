package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.view.KeyEvent
import android.view.MotionEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.question.callback.OnFinishQuestionCallback
import com.tpln.question.entity.QuestionEntity
import com.tpln.question.entity.QuestionItemEntity
import com.tpln.question.entity.StuAnswer
import com.tpln.sprint.bean.SprintITAnswerErrorNewBean
import com.tpln.sprint.bean.SprintITAnswerNewBean
import com.tpln.sprint.bean.SprintITResultNewBean
import com.tpln.sprint.bean.SprintShowAnswerCouresBean
import com.tpln.sprint.databinding.EnsprintActivityCompsiteQuestionNewBinding
import com.tpln.sprint.view.SprintBottomButtonView.ButtonFunctionType
import com.tpln.sprint.viewmodel.SprintQuestionViewModel
import java.util.ArrayList
import kotlin.jvm.internal.Ref.BooleanRef

@Route(name = "新冲刺综合训练答题", path = "/sprint/tcnewcompsoiteQuestion")
class EnsprintTcCompositeQuestionNewActivity : UiStateActivity<EnsprintActivityCompsiteQuestionNewBinding>, OnFinishQuestionCallback {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var compCourseStatus: Int
   private final var compMasterCourseId: String
   private final var compShowList: MutableList<SprintShowAnswerCouresBean>
   private final var currencAnswer: MutableList<SprintITAnswerNewBean>
   private final var dataPath: String
   private final var defaultSelectIndex: Int
   private final var errorQuestionFinish: Int
   private final var isErrorQuestion: Boolean
   private final var isQuestionOnlyOne: Boolean
   private final var isShowDialog: Boolean
   private final var learnList: ArrayList<String>?
   private final var lexiconProvider: LexiconProvider?
   private final var misAnalysis: Boolean
   private final var oldAnswerList: MutableList<SprintITAnswerErrorNewBean>
   public final var onClickListener: (ButtonFunctionType) -> Unit
      internal set
   private final var pushRecommendInfoId: String
   private final var questionData: QuestionEntity?
   private final var questionDataJson: String
   private final var questionMode: Int
   private final var questionType: Int
   private final var resultBean: SprintITResultNewBean?
   private final var studentQuestionErrorInfoId: String
   private final var time: Long
   private final var totalTime: Long
   private final var usedTime: Long
   private final val viewModel: SprintQuestionViewModel
      private final get() {
         return null;
      }



   private fun back() {
   }

   private fun contentBackfilling(questionData: QuestionEntity?, delQuestionItemEntity: QuestionItemEntity) {
   }

   private fun dealSubmitResult(result: SprintITResultNewBean) {
   }

   private fun getSeentenceQuestionTime(): Long {
      return 0L;
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: EnsprintTcCompositeQuestionNewActivity, var1: SprintITResultNewBean) {
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: EnsprintTcCompositeQuestionNewActivity, var1: SprintITResultNewBean) {
   }

   private fun initQuestion(isAnalysis: Boolean) {
   }

   private fun initQuestionData() {
   }

   private fun initUploadData() {
   }

   private fun isAllRight(): Boolean {
      return false;
   }

   private fun isErrorQuestionOk(): Boolean {
      return false;
   }

   @JvmStatic
   fun `onGlobalLayoutListener$lambda-0`(var0: View, var1: EnsprintTcCompositeQuestionNewActivity, var2: BooleanRef) {
   }

   private fun subDate() {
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

   public open fun initData() {
   }

   @SuppressLint(["StringFormatInvalid"])
   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public override fun onAnswerCallback(answer: StuAnswer) {
   }

   protected open fun onDestroy() {
   }

   public fun onGlobalLayoutListener() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected open fun onStart() {
   }

   protected open fun onStop() {
   }

   public open fun onTouchEvent(event: MotionEvent?): Boolean {
      return false;
   }

   public fun setStartTime() {
   }

   public fun stopTimer() {
   }

   enum class AnswerMode {
      @JvmStatic
      ANSWER_RESULTS(4),
      @JvmStatic
      ANSWER_SUBMIT(1),
      @JvmStatic
      REDO_MISTAKES(3),
      @JvmStatic
      VIEW_PARSING(2);

      @JvmStatic
      private EnsprintTcCompositeQuestionNewActivity.AnswerMode[] $VALUES = $values();

      public final val type: Int

      init {
         this.type = var3;
      }
   }
}
