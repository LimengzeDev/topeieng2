package com.tpln.dub.video.activity

import android.view.View
import android.view.View.OnClickListener
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.OnScrollListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubPubActivity
import com.tpln.dub.databinding.DubActivityVideoRankBinding
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.video.adapter.SpokenAttentionListAdapter
import com.tpln.dub.video.adapter.SpokenIpeiyinRankAdapter
import com.tpln.dub.video.model.SpokenIpeiyinRankData
import com.tpln.dub.video.viewmode.VideoViewMode
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.lang.ref.WeakReference
import java.util.ArrayList

@Route(name = "i配音视频配音主页", path = "/dub/video/rank")
class VideoRankActivity : BaseDubPubActivity<DubActivityVideoRankBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var attentionCurrentPage: Int
      internal set
   private final var attentionHaveData: Boolean
   private final var attentionListData: ArrayList<SpokenIpeiyinRankModel>?
   private final var bookID: String?
   private final var bookName: String?
   private final var bookPath: String?
   private final var bookVersion: String?
   private final var coverUrl: String?
   private final var downloadPath: String?
   private final val guanzhu: Unit
      private final get() {
         return null;
      }

   private final var initTime: Long
   private final var isFirst: Boolean
   private final var isSlidingToLeft: Boolean
   private final var layoutManager: LinearLayoutManager?
   private final var listZanIndex: Int
   private final val mOnScrollListener: OnScrollListener
   private final val mViewModel: VideoViewMode
      private final get() {
         return null;
      }

   private final var oralName: String?
   private final var pwd: String?
   private final val rank: Unit
      private final get() {
         return null;
      }

   private final var rankTotalNum: Int
   private final var score: Int
   private final var spokenAttentionListAdapter: SpokenAttentionListAdapter?
   private final var spokenIpeiyinActivity: WeakReference<FragmentActivity>?
   private final var spokenIpeiyinRankAdapter: SpokenIpeiyinRankAdapter?
   private final var spokenIpeiyinRankResponseData: SpokenIpeiyinRankData?
   private final var wordNum: String?


   private fun assignViews() {
   }

   private fun bindAttention(data: ArrayList<SpokenIpeiyinRankModel>?) {
   }

   private fun bindRankAdapter(data: ArrayList<SpokenIpeiyinRankModel>) {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: VideoRankActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: VideoRankActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: VideoRankActivity, var1: Result) {
   }

   private fun initVideo() {
   }

   private fun loadData() {
   }

   private fun preData() {
   }

   private fun showAttention(isShow: Boolean) {
   }

   private fun showRank(isShow: Boolean, isSuccess: Boolean) {
   }

   private fun showVideo(isShow: Boolean) {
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

   public fun isVisibleLocal(target: View?): Boolean {
      return false;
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

   public fun showError() {
   }

   public fun showNone() {
   }

   public fun zan(studentEbookID: String, isThumbUp: String, studentID: String, itemIndex: Int) {
   }
}
