package com.tpln.exam.word.activity

import android.content.Context
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import com.tpln.exam.databinding.ActivityWordsRankingBinding
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.viewmodel.StudyWordsViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

class WordsRankingActivity : UiStateActivity<ActivityWordsRankingBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final var sizeConfig: IntArray
   public final val viewModel: StudyWordsViewModel
      public final get() {
         return null;
      }



   private fun generateDensity() {
   }

   private fun getScreenSize(context: Context): IntArray {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-1$lambda-0`(var0: WordsRankingActivity, var1: Result) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-5`(var0: WordsRankingActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-3`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-4`(var0: MilestoneTestDialog) {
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

   public open fun getResources(): Resources {
      return null;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
