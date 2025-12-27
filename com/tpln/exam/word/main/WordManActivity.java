package com.tpln.exam.word.main

import android.content.Context
import android.content.res.Configuration
import android.content.res.Resources
import android.view.View
import android.view.ViewTreeObserver.OnGlobalLayoutListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.exam.databinding.ActivityWordMainBinding
import com.tpln.exam.word.dialog.MilestoneTestDialog
import com.tpln.exam.word.dialog.WordLearnSetDialog
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.network.entity.Result
import java.lang.ref.WeakReference

@Route(name = "单词首页", path = "/exam/word_main")
class WordManActivity : UiStateActivity<ActivityWordMainBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mOnGlobalLayoutListener: OnGlobalLayoutListener
   private final val mainWeak: WeakReference<WordManActivity>?
   private final var sizeConfig: IntArray
   private final val viewModel: WordMainViewModel
      private final get() {
         return null;
      }

   public final var wordLearnSetDialog: WordLearnSetDialog?
      internal set


   private fun generateDensity() {
   }

   private fun getScreenSize(context: Context): IntArray {
      return null;
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: WordManActivity, var1: Int) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: WordManActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: WordManActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-9$lambda-8`(var0: WordManActivity, var1: Result) {
   }

   @JvmStatic
   fun `mOnGlobalLayoutListener$lambda-10`(var0: WordManActivity) {
   }

   @JvmStatic
   fun `onResume$lambda-0`(var0: MilestoneTestDialog) {
   }

   @JvmStatic
   fun `onResume$lambda-1`(var0: MilestoneTestDialog) {
   }

   private fun showWordGuide() {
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
