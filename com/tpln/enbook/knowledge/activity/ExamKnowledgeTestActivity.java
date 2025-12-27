package com.tpln.enbook.knowledge.activity

import android.annotation.SuppressLint
import android.os.Handler
import android.view.View
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.enbook.databinding.EnbookActivityExamTestBinding
import com.tpln.enbook.knowledge.adapter.ExamTestAdapter2
import com.tpln.enbook.knowledge.adapter.ExamTestFragmentAdapter
import com.tpln.enbook.knowledge.bean.ExamTestModel1
import com.tpln.enbook.knowledge.bean.ExamTestModel1.ExerciseListBean
import com.tpln.enbook.knowledge.dialog.SentenceHintDialog
import com.tpln.enbook.knowledge.fragment.ExamTestTabFragment
import com.tpln.enbook.knowledge.helper.DefaultItemTouchHelper
import com.tpln.enbook.readBook.EnBookViewModel
import com.tpln.enbook.readBook.dialog.DialogInterface
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.text.SimpleDateFormat
import java.util.ArrayList
import java.util.Timer
import java.util.TimerTask

@SuppressLint(["SimpleDateFormat", "SetTextI18n"])
@Route(name = "知识详情习题", path = "/enbook/examknowledgetest")
class ExamKnowledgeTestActivity : UiStateActivity<EnbookActivityExamTestBinding> {
   private final val TAG: String
   private final var bookBranch: String?
   private final var bookID: String?
   private final var bookLevel: String?
   private final val choiseList: MutableList<Int>
   private final var examKind: Int
   private final var examTestAdapter2: ExamTestAdapter2?
   private final var examTestModel1: ExamTestModel1?
   private final var exerciseKind: Int
   private final var exerciseList: MutableList<ExerciseListBean>
   private final var fragments: ArrayList<ExamTestTabFragment>
   private final var handler_wl: Handler
   private final var headerView: View?
   private final var isOptional: Int
   private final var isShowAnalyze: Boolean
   private final var itemTouchHelper: DefaultItemTouchHelper?
   private final var mSentenceHintDialog: SentenceHintDialog?
   private final var mViewModel: EnBookViewModel?
   private final var personalFragmentAdapter: ExamTestFragmentAdapter?
   private final var questionIDs: ArrayList<Long>
   private final var rightAnswers: ArrayList<Int>
   private final var rightNum: Int
   private final var sdf: SimpleDateFormat?
   private final var studentTaskBookID: String?
   private final var studentTaskID: String?
   private final var task: TimerTask?
   private final var testID: String?
   private final var time: Int
   private final var timeCast: String?
   private final var timer: Timer?
   private final var totalCastTime: Int
   private final var totalTime: Int
   private final var tvTestContentAnalyze: TextView?
   private final var tvTestCountText: String?


   private fun AnalyzeAnswer(): String {
      return null;
   }

   private fun bindData(model: ExamTestModel1) {
   }

   private fun bindKnowledgeData(model: ExamTestModel1) {
   }

   @SuppressLint(["InternalInsetResource"])
   private fun getStatusBarHeight(): Int {
      return 0;
   }

   private fun initAdapter1(model: ExamTestModel1) {
   }

   private fun initAdapter2(model: ExamTestModel1) {
   }

   private fun initHeader(model: ExamTestModel1) {
   }

   private fun initKnowledgeHeader(model: ExamTestModel1) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: ExamKnowledgeTestActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: ExamKnowledgeTestActivity, var1: Result) {
   }

   private fun makePaixuTabView(position: Int): View? {
      return null;
   }

   private fun makeTabView(position: Int): View? {
      return null;
   }

   private fun requestMeasure() {
   }

   @SuppressLint(["NotifyDataSetChanged"])
   private fun showAnalyzeResult() {
   }

   @JvmStatic
   fun `showAnalyzeResult$lambda-20`(var0: ExamKnowledgeTestActivity) {
   }

   @JvmStatic
   fun `showAnalyzeResult$lambda-20$lambda-19`(var0: ExamKnowledgeTestActivity) {
   }

   private fun showData(test: String) {
   }

   private fun showError() {
   }

   private fun showExitDialog() {
   }

   @JvmStatic
   fun `showExitDialog$lambda-24`(var0: Any, var1: DialogInterface) {
   }

   @JvmStatic
   fun `showExitDialog$lambda-25`(var0: ExamKnowledgeTestActivity, var1: Any, var2: DialogInterface) {
   }

   @JvmStatic
   fun `showExitDialog$lambda-26`(var0: Any, var1: DialogInterface) {
   }

   @JvmStatic
   fun `showExitDialog$lambda-27`(var0: ExamKnowledgeTestActivity, var1: Any, var2: DialogInterface) {
   }

   private fun showKnowledgeData(test: String) {
   }

   private fun showNone() {
   }

   private fun showResultDialog(goldNum: Int, rightRate: Int, passCondition: Int, nextPart: Boolean, nextPartName: String?) {
   }

   private fun stopTimer() {
   }

   private fun timeCast() {
   }

   private fun toGetTestInfo() {
   }

   private fun toUpdate() {
   }

   private fun updateTabView(view: View, position: Int, choiseID: Int, isShowAnalyze: Boolean) {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public fun firstInit() {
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

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public fun showDialogOne(typeName: String, isDismissDialog: Boolean) {
   }

   public fun showDialogTwo(typeName: String, isDismissDialog: Boolean) {
   }
}
