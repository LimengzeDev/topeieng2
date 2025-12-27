package com.tpln.exam.word.milestone

import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import com.tpln.exam.databinding.ActivityMilestoneBinding
import com.tpln.exam.databinding.ExamItemWordRecordBinding
import com.tpln.exam.word.bean.InThirtyDay
import com.tpln.exam.word.bean.StudyWordBean
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.network.entity.Result
import com.tpln.view.adapter.BaseRVSimpleAdapter

class MilestoneActivity : UiStateActivity<ActivityMilestoneBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mBaseAdapter: BaseRVSimpleAdapter<InThirtyDay, ExamItemWordRecordBinding>
      private final get() {
         return null;
      }

   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   public final var type: Int
      internal set
   private final val viewModel: MilestoneViewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-1`(var0: MilestoneActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: MilestoneActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: MilestoneActivity, var1: StudyWordBean) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-6`(var0: MilestoneActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-4`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-5`(var0: MilestoneTestDialog) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): MilestoneViewModel {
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

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
