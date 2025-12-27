package com.tpln.dub.video.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.View.OnClickListener
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.net.NetChangeListener
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.databinding.DubActivityVideoVideoListBinding
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter
import com.tpln.dub.video.model.SpokenIpeiyinRankData
import com.tpln.dub.video.model.SpokenReadStatusModel
import com.tpln.dub.video.view.ReportIpeiyinDialog
import com.tpln.dub.video.viewmode.VideoViewMode
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.EnCommonTipsDialog
import java.lang.ref.WeakReference
import java.util.ArrayList

@Route(name = "配音组件视频i配音个人列表", path = "/dub/video/videolist")
class VideoListActivity : BaseDubPubActivity<DubActivityVideoVideoListBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var attentionCurrentPage: Int
      internal set
   private final var attentionHaveData: Boolean
   private final var attentionListData: ArrayList<SpokenIpeiyinRankModel>?
   public final var audioHour: String?
      internal set
   public final var audioMinute: String?
      internal set
   public final var audioSecond: String?
      internal set
   private final var bookKind: Int
   private final var bookPath: String?
   public final var coverUrl: String?
      internal set
   public final var ebookKind: String?
      internal set
   public final var ebookName: String?
      internal set
   private final var fReadParams: FReadParams?
   private final val guanzhu: Unit
      private final get() {
         return null;
      }

   private final var isActivityFront: Boolean
   private final var isAttention: String?
   public final var isFavorite: String?
      internal set
   private final var isSlidingToLeft: Boolean
   private final var isThumbUp: String?
   private final var itemAttention: SpokenIpeiyinRankModel?
   private final var itemCanClick: Boolean
   private final var itemRank: SpokenIpeiyinRankModel?
   private final var jumpFromStudyCicle: Boolean?
   private final var layoutManager: LinearLayoutManager?
   private final var listZanIndex: Int
   private final var listZanStudentId: String
   private final val mOnScrollListener: OnScrollListener
   private final val mViewModel: VideoViewMode
      private final get() {
         return null;
      }

   private final val netChangeListener: NetChangeListener
   private final var netTypeChangeDialog: EnCommonTipsDialog?
   private final var netWatchdog: NetChangeWatcher?
   private final var oralID: String?
   private final var playUrl: String?
   private final val rank: Unit
      private final get() {
         return null;
      }

   private final var rankTotalNum: Int
   public final var readNum: String?
      internal set
   private final var reportIpeiyinDialog: ReportIpeiyinDialog?
   private final var requestType: Int
   private final var spokenAttentionListAdapter: SpokenAttentionListAdapter?
   private final var spokenIpeiyinActivity: WeakReference<FragmentActivity>?
   private final var spokenIpeiyinRankAdapter: SpokenIpeiyinRankAdapter?
   private final var spokenIpeiyinRankResponseData: SpokenIpeiyinRankData?
   private final var studentEbookID: String?
   private final var studentID: String?
   public final var thumbUpNum: String?
      internal set
   public final val tryMax: Int
   public final var tryStartTime: Int
      internal set
   public final var wordNum: String?
      internal set


   private fun assignViews() {
   }

   private fun bindAttention(data: ArrayList<SpokenIpeiyinRankModel>?) {
   }

   private fun bindRankAdapter(data: ArrayList<SpokenIpeiyinRankModel>?) {
   }

   private fun deitailZan() {
   }

   private fun downloadBook(readStatusModel: SpokenReadStatusModel, bookId: String, bookVersion: String) {
   }

   private fun favorite() {
   }

   private fun getGuanzhu() {
   }

   private fun haveNoRoleSentence(): Boolean {
      return false;
   }

   private fun initInfo() {
   }

   private fun initListData() {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-17`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-20`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-24`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-25`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-26`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-27`(var0: VideoListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-28`(var0: VideoListActivity, var1: Result) {
   }

   private fun initUserInfo() {
   }

   private fun initVideoView() {
   }

   private fun jumpSettlementReading() {
   }

   private fun pauseVideo() {
   }

   private fun playVideo() {
   }

   private fun removeHadReadBookZIP(bookId: String, bookVersion: String) {
   }

   private fun showAttention(isShow: Boolean) {
   }

   private fun showNoRoleAlertDialog() {
   }

   private fun showRank(isShow: Boolean, isSuccess: Boolean) {
   }

   private fun showReportDialog() {
   }

   private fun startFollowRead() {
   }

   private fun startFollowReadForJump() {
   }

   private fun toMux(readStatusModel: SpokenReadStatusModel) {
   }

   private fun toNetSpokenList() {
   }

   private fun toReport(content: String?) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun getJumpParams(): Bundle {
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

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public fun isVisibleLocal(target: View?): Boolean {
      return false;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   public fun loadSegRes(segId: String) {
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   public open fun setTag(): String {
      return null;
   }

   public fun showError() {
   }

   public fun showNone() {
   }

   public fun zan(studentEbookID: String, isThumbUp: String, studentID: String, itemIndex: Int) {
   }
}
