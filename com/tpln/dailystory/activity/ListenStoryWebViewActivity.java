package com.tpln.dailystory.activity

import android.annotation.SuppressLint
import android.content.Intent
import android.content.ServiceConnection
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.dailystory.databinding.ActivityStoryListenWebBinding
import com.tpln.dailystory.model.StoryInfoModel
import com.tpln.dailystory.model.StoryZanOrCaiModel
import com.tpln.dailystory.provider.TransferSkipProvider
import com.tpln.dailystory.serivce.DownLoadListener
import com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder
import com.tpln.dailystory.viewmodel.StoryViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.text.SimpleDateFormat

@Route(name = "每日故事主页", path = "/daily_stories/listen_story_webview")
class ListenStoryWebViewActivity : UiStateActivity<ActivityStoryListenWebBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val connection: ServiceConnection
   private final var currentPosition: Int
   public final val downLoadListener: DownLoadListener
   private final var educationOpinionID: String?
   private final var isBack: Boolean
   private final var isBackPlaying: Boolean
   private final var isLoadError: Boolean
   private final var isPlaying: Boolean
   private final var isPrepared: Boolean
   private final var isRead: Boolean
   private final var isText: Int
   private final var myBinder: MyBinder?
   private final var needUnbind: Boolean
   private final var nextId: String?
   private final var prevId: String?
   private final var simpleDateFormat: SimpleDateFormat?
   private final val transferProvider: TransferSkipProvider?
      private final get() {
         return null;
      }

   private final val viewModel: StoryViewModel
      private final get() {
         return null;
      }



   @SuppressLint(["SetJavaScriptEnabled"])
   private fun assignViews() {
   }

   @JvmStatic
   fun `assignViews$lambda-1`(var0: View): Boolean {
      return true;
   }

   @SuppressLint(["SetTextI18n"])
   private fun bindData(data: StoryInfoModel) {
   }

   @SuppressLint(["SetTextI18n"])
   private fun bindTextData(data: StoryInfoModel) {
   }

   private fun getStory() {
   }

   private fun getStoryWithText() {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: ListenStoryWebViewActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: ListenStoryWebViewActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: ListenStoryWebViewActivity, var1: Result) {
   }

   private fun initializeUI() {
   }

   private fun isPrepared() {
   }

   private fun playStory() {
   }

   private fun resetPlayer() {
   }

   private fun selectFavorite(i: Int) {
   }

   private fun selectListenOrSee(i: Int) {
   }

   private fun selectZanOrCai(i: Int, data: StoryZanOrCaiModel) {
   }

   private fun showError() {
   }

   private fun showNone() {
   }

   private fun showWeb() {
   }

   @JvmStatic
   fun `showWeb$lambda-2`(var0: ListenStoryWebViewActivity) {
   }

   private fun showWebError() {
   }

   private fun showWebNone() {
   }

   private fun toCai() {
   }

   private fun toFavorite() {
   }

   private fun toGetNext() {
   }

   private fun toGetPrev() {
   }

   private fun toZan() {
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

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onBackPressed() {
   }

   protected open fun onDestroy() {
   }
}
