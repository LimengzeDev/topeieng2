package com.tpln.dub.seg.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.os.Bundle
import android.view.View
import android.view.View.OnClickListener
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.databinding.DubActivityVideoRankBinding
import com.tpln.dub.seg.mode.FReadParams
import com.tpln.dub.seg.mode.SegDubResModel
import com.tpln.dub.seg.util.HomeKeyReceiver
import com.tpln.dub.seg.viewmode.SegViewMode
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter
import com.tpln.dub.video.model.SpokenIpeiyinRankData
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.lang.ref.WeakReference
import java.util.ArrayList

@Route(name = "i配音片段配音主页", path = "/dubbing/seg/main")
class SegDubMainActivity : BaseDubPubActivity<DubActivityVideoRankBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var attentionCurrentPage: Int
      internal set
   private final var attentionHaveData: Boolean
   private final var attentionListData: ArrayList<SpokenIpeiyinRankModel>?
   private final var bookID: String?
   private final var bookName: String?
   private final var bookPath: String?
   private final var coverUrl: String?
   private final var exitType: Int
   private final var fReadParams: FReadParams?
   private final val guanzhu: Unit
      private final get() {
         return null;
      }

   private final var homeKeyReceiver: HomeKeyReceiver?
   private final var initTime: Long
   private final var isFirst: Boolean
   private final var isInitOk: Boolean
   private final var isSlidingToLeft: Boolean
   private final var layoutManager: LinearLayoutManager?
   private final var listZanIndex: Int
   private final var llEmpty: View?
   private final var mLocalFullPath: String?
   private final val mOnScrollListener: OnScrollListener
   private final val mViewModel: SegViewMode
      private final get() {
         return null;
      }

   private final var oralName: String?
   private final val rank: Unit
      private final get() {
         return null;
      }

   private final var rankTotalNum: Int
   private final val receiver: BroadcastReceiver
   private final var segId: String?
   private final var segResMode: SegDubResModel?
   private final var spokenAttentionListAdapter: SpokenAttentionListAdapter?
   private final var spokenIpeiyinActivity: WeakReference<FragmentActivity>?
   private final var spokenIpeiyinRankAdapter: SpokenIpeiyinRankAdapter?
   private final var spokenIpeiyinRankResponseData: SpokenIpeiyinRankData?
   public final val tryMax: Int
   public final var tryStartTime: Int
      internal set
   private final var videoPath: String?
   private final var wordNum: String?


   private fun assignViews() {
   }

   private fun bindAttention(data: ArrayList<SpokenIpeiyinRankModel>?) {
   }

   private fun bindRankAdapter(data: ArrayList<SpokenIpeiyinRankModel>) {
   }

   private fun exitBindTrack() {
   }

   private fun haveNoRoleSentence(): Boolean {
      return false;
   }

   @JvmStatic
   fun `initObserve$lambda-18`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-19`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-21`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-22`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-25`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-26`(var0: SegDubMainActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-28`(var0: SegDubMainActivity, var1: Result) {
   }

   private fun initVideo() {
   }

   private fun jumpSettlementReading() {
   }

   private fun loadData() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun preData() {
   }

   private fun showAttention(isShow: Boolean) {
   }

   private fun showExitDialog() {
   }

   private fun showNoRoleAlertDialog() {
   }

   private fun showRank(isShow: Boolean, isSuccess: Boolean) {
   }

   private fun showVideo(isShow: Boolean) {
   }

   private fun startFollowRead() {
   }

   private fun startFollowReadForJump() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun checkParams(): Boolean {
      return false;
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

   public fun loadSegRes() {
   }

   public open fun onBackPressed() {
   }

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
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
