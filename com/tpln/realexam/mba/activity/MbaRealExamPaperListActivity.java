package com.tpln.realexam.mba.activity

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.ImageView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.realexam.databinding.TpRealexamMbaActivityAnswerDetailLayoutBinding
import com.tpln.realexam.mba.adapter.MbaRealExamPaperListAdapter
import com.tpln.realexam.mba.viewmodel.MbaRealExamAnswerSheetViewModel
import com.tpln.realexam.viewmodel.RealExamHistoryViewModel

@Route(name = "MBA答题详情页", path = "/mbarealexam/answerdetail")
class MbaRealExamPaperListActivity : UiStateActivity<TpRealexamMbaActivityAnswerDetailLayoutBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var collectionIv: ImageView?
   private final var examPaperId: Long
   private final val historyViewModel: RealExamHistoryViewModel
      private final get() {
         return null;
      }

   private final var isAnalysis: Boolean
   private final lateinit var mAdapter: MbaRealExamPaperListAdapter
   private final var mLeaveTime: Long
   private final var mResumeCount: Int
   private final var submitStatus: Int
   private final var toPageIndex: Int
   private final var totalTime: Int
   private final val viewModel: MbaRealExamAnswerSheetViewModel
      private final get() {
         return null;
      }



   private fun autoToNext() {
   }

   private fun changeTitleBarState() {
   }

   private fun changeTitleNum(isFirstLoad: Boolean) {
   }

   private fun exitAnswer() {
   }

   private fun getParentPosition(): Int {
      return 0;
   }

   private fun initViewPager() {
   }

   private fun markQuestion(iv: ImageView) {
   }

   private fun postAllTabMarkChange() {
   }

   private fun setTabViewIsMark() {
   }

   private fun toPosition(pageNum: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getStatusColor(): Int {
      return null;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun onBackPressed() {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onNewIntent(intent: Intent?) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
   }
}
