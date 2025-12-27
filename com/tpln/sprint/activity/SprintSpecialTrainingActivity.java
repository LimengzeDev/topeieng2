package com.tpln.sprint.activity

import android.annotation.SuppressLint
import android.view.MotionEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.question.callback.OnFinishQuestionCallback
import com.tpln.question.entity.ExamPaperEntity
import com.tpln.question.entity.ExplanationItemEntity
import com.tpln.question.entity.QuestionEntity
import com.tpln.question.entity.QuestionTrainingEntity
import com.tpln.question.entity.StuAnswer
import com.tpln.question.view.drag.DragQuestionView
import com.tpln.sprint.databinding.SprintSpecialTrainingActivityLayoutBinding
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity
import java.util.HashMap

@Route(name = "专项训练", path = "/sprint/specialTraining")
class SprintSpecialTrainingActivity : SprintSpecialTrainingBaseActivity<SprintSpecialTrainingActivityLayoutBinding>, OnFinishQuestionCallback {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var dragview: DragQuestionView?
   private final var isAllRight: Boolean
   private final var isFinishAnswer: Boolean
   private final var isFinishMark: Boolean
   private final var isMarkRight: Boolean
   private final var questionTrainingEntity: QuestionTrainingEntity?


   private fun changeNextQuestion(isNext: Boolean) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun changeProgressBtnStatus() {
   }

   private fun getComprehensionExamPaperEntity(): ExamPaperEntity? {
      return null;
   }

   private fun getCurrentQuestionData(): QuestionEntity? {
      return null;
   }

   private fun initQuestionData() {
   }

   private fun isSkill(): Boolean {
      return false;
   }

   private fun leftChooseMenu(): MutableList<DoubleScrollListItemEntity<String>> {
      return null;
   }

   private fun lookForDetail(questionEntity: QuestionEntity?) {
   }

   private fun rightChooseMenu(): HashMap<String, MutableList<DoubleScrollListItemEntity<QuestionEntity>>> {
      return null;
   }

   private fun showMenuContent(explanation: ExplanationItemEntity?, type: Int) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun showProgressTitle(segment: String?, segmentSequence: Int?) {
   }

   private fun submitAnswer() {
   }

   private fun submitMarkData() {
   }

   private fun updateQuestionData(list: List<ExamPaperEntity>?, offset: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun calculateMenuPosition() {
   }

   public open fun getDefaultQuestionData(): QuestionEntity? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isUploadTime(): Boolean {
      return false;
   }

   public open fun limitTime() {
   }

   public override fun onAnswerCallback(answer: StuAnswer) {
   }

   public open fun onBackClick() {
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   public open fun onRightClick() {
   }

   public open fun onTouchEvent(event: MotionEvent?): Boolean {
      return false;
   }

   public open fun timeOver() {
   }
}
