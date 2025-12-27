package com.tpln.exam.word.activity

import android.app.Activity
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.exam.databinding.ActivityWordLoadingBinding
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.main.WordMainViewModel
import com.tpln.exam.word.receiver.MTimeChangeReceiver
import com.tpln.mvvm.activity.UiStateActivity

@Route(name = "i突破单词训练加载页", path = "/exam/Word_Training_Loading")
class WordLoadingActivity : UiStateActivity<ActivityWordLoadingBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final var mTimeChangeReceiver: MTimeChangeReceiver?
   private final var nextLink: Int
   private final var unit: Int
   private final val viewModel: WordMainViewModel
      private final get() {
         return null;
      }



   private fun generateDensity() {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-4`(var0: WordLoadingActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-2`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-3`(var0: MilestoneTestDialog) {
   }

   private fun setFullScreenWithOutNav(context: Activity?) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): WordMainViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getResources(): Resources {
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

   public open fun onConfigurationChanged(newConfig: Configuration) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
