package com.tpln.realexam.activity

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.ImageView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.question.entity.QuestionSilde
import com.tpln.realexam.adapter.RealExamPaperListAdapter
import com.tpln.realexam.booktest.BookTestViewModel
import com.tpln.realexam.databinding.TpRealexamActivityAnswerDetailLayoutBinding
import com.tpln.realexam.viewmodel.RealExamAnswerSheetViewModel

@Route(name = "答题详情页", path = "/realexam/answerdetail")
class RealExamPaperListActivity : StateLessActivity<TpRealexamActivityAnswerDetailLayoutBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;
   private Integer[] mCurrentJudgeScope;

   private final var audioIsComplete: Boolean
   private final val bookTestViewModel: BookTestViewModel
      private final get() {
         return null;
      }

   private final var currentPosition: Int
   private final var examPaperId: Long
   private final var isAnalysis: Boolean
   private final var isPlayed: Boolean
   private final var isTouched: Boolean
   private final var lastClickT: Long
   private final var lastPagePosition: Int
   private final var mAdapter: RealExamPaperListAdapter?
   private final val mCurrentJudgeScope: Array<Int>
   private final var mDateHasDestroyed: Boolean
   private final var mLeaveTime: Long
   private final val mQuestionSildeMap: MutableMap<Int, QuestionSilde>
   private final var mResumeCount: Int
   private final var mp3FilePath: String
   private final var playIsInit: Boolean
   private final var studentPaperId: Long
   private final var submitStatus: Int
   private final var timeRemaining: Int
   private final var toPageIndex: Int
   private final var totalTime: Int
   private final val viewModel: RealExamAnswerSheetViewModel
      private final get() {
         return null;
      }



   private fun activityDestroy() {
   }

   private fun autoToNext() {
   }

   private fun changeTitleBarState() {
   }

   private fun changeTitleNum(isFirstLoad: Boolean) {
   }

   private fun complete() {
   }

   private fun dealAudioProgress(progress: Int) {
   }

   private fun exitAnswer() {
   }

   private fun getParentPosition(): Int {
      return 0;
   }

   private fun initPlayer(toPlay: Boolean) {
   }

   private fun markQuestion(iv: ImageView) {
   }

   private fun nextPoint() {
   }

   private fun onPrepareAndContinue(duration: Int, toPlay: Boolean) {
   }

   private fun pause() {
   }

   private fun play() {
   }

   private fun postAllTabMarkChange() {
   }

   private fun seekToDuration(duration: Int, toPlay: Boolean) {
   }

   private fun setTabViewIsMark() {
   }

   private fun toPosition(pageNum: Int) {
   }

   private fun updateProgress(progress: Any) {
   }

   private fun updateTime(time: Any) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getStatusColor(): Int? {
      return null;
   }

   public fun hidSoftInput() {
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

   protected open fun onNewIntent(intents: Intent?) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun onSaveInstanceState(outState: Bundle, outPersistentState: PersistableBundle) {
   }

   protected open fun onStop() {
   }

   public fun showBookTestNotFinishAllDialog(unDoNum: Int, firstUnDOIndex: Int) {
   }
}
