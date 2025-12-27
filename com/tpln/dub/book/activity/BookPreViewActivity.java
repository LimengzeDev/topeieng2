package com.tpln.dub.book.activity

import android.annotation.SuppressLint
import android.app.Activity
import android.content.ServiceConnection
import android.view.View
import android.view.View.OnClickListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.book.model.DubAuthModel
import com.tpln.dub.book.model.DubIpeiyinGoldModel
import com.tpln.dub.book.model.TotalStatisticsInfo
import com.tpln.dub.book.viewmode.DubBookViewMode
import com.tpln.dub.databinding.DubActivityBookPreviewBinding
import com.tpln.dub.utils.PlayStoryMP3Service.MyBinder
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.text.SimpleDateFormat
import java.util.ArrayList

@Route(name = "配音组件书籍配音预览", path = "/dub/book/preview")
class BookPreViewActivity : BaseDubPubActivity<DubActivityBookPreviewBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var bookID: String?
      internal set
   private final var bookName: String?
   private final val connection: ServiceConnection
   private final val currentPosition: Int
   private final val gold: Unit
      private final get() {
         return null;
      }

   private final val hTMLPath: Unit
      private final get() {
         return null;
      }

   private final var initTime: Long
   private final var isBack: Boolean
   private final var isBackPlaying: Boolean
   private final var isClick: Boolean
   private final var isLoadError: Boolean
   private final var isPlaying: Boolean
   private final var isPrepared: Boolean
   private final var mActivity: Activity?
   private final val mViewModel: DubBookViewMode
      private final get() {
         return null;
      }

   private final var myBinder: MyBinder?
   private final var needUnbind: Boolean
   private final var playProgress: String?
   public final var playUrl: String?
      internal set
   private final var simpleDateFormat: SimpleDateFormat?
   private final var studentEbookId: String?
   private final val textList: ArrayList<String>
   private final var totalStatisticsInfo: TotalStatisticsInfo?
   private final var totalTime: Int
   private final var userId: String?


   @SuppressLint(["SetTextI18n", "SetJavaScriptEnabled"])
   private fun assignViews() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-3$lambda-0`(var0: BookPreViewActivity, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-3$lambda-2`(var0: BookPreViewActivity, var1: View) {
   }

   @JvmStatic
   fun `assignViews$lambda-3$lambda-2$lambda-1`(var0: BookPreViewActivity) {
   }

   private fun finshUpLoad(RESULT: Int) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: BookPreViewActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: BookPreViewActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: BookPreViewActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: BookPreViewActivity, var1: Result) {
   }

   @SuppressLint(["SetJavaScriptEnabled"])
   private fun initWebViewSettigns() {
   }

   @JvmStatic
   fun `initWebViewSettigns$lambda-5$lambda-4`(var0: View): Boolean {
      return true;
   }

   @SuppressLint(["SetTextI18n"])
   private fun isPrepared() {
   }

   private fun play() {
   }

   private fun putEbookFile(data: DubAuthModel) {
   }

   private fun putReadStatus(json: String?) {
   }

   private fun showExitDialog() {
   }

   private fun showGoldDialog(model: DubIpeiyinGoldModel?) {
   }

   private fun showWeb() {
   }

   private fun showWebError() {
   }

   private fun toNext(result: Int) {
   }

   private fun uploadAuth() {
   }

   private fun uploadResult(mp3ObjectKey: String) {
   }

   private fun uploadStudyStatus() {
   }

   @JvmStatic
   fun `uploadStudyStatus$lambda-9`() {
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

   @SuppressLint(["SimpleDateFormat"])
   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View?) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }
}
