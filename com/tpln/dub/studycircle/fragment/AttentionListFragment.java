package com.tpln.dub.studycircle.fragment

import android.annotation.SuppressLint
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubFragment
import com.tpln.dub.databinding.DubFragmentEbookGuanzhuListBinding
import com.tpln.dub.studycircle.adapter.AttenionListAdapter
import com.tpln.dub.studycircle.model.EbookGuanZhuListModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

open class AttentionListFragment : BaseDubFragment<DubFragmentEbookGuanzhuListBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var attenionListAdapter: AttenionListAdapter?
   private final var currentIndex: Int
   private final var currentIvZan: ImageView?
   private final var currentPageNum: Int
   private final var currentTvZan: TextView?
   public final var fragmentIsCreated: Boolean
      internal set
   private final var itemClickTag: Boolean
   private final val list: Unit
      private final get() {
         return null;
      }

   protected final val mViewModel: StudyCircleViewMode
      protected final get() {
         return null;
      }

   private final val pageSize: Int
   private final var spokenIpeiyinRankModel: SpokenIpeiyinRankModel?
   private final var studentEbookID: String?
   private final var studentId: String?


   private fun assignViews() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-9$lambda-8`(var0: AttentionListFragment, var1: View) {
   }

   private fun getListData() {
   }

   private fun getRegistrationTimeToSignStatus() {
   }

   private fun initAdapter(list: ArrayList<EbookGuanZhuListModel>) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: AttentionListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: AttentionListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: AttentionListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4`(var0: AttentionListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-5`(var0: AttentionListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: AttentionListFragment, var1: Result) {
   }

   private fun showEmpty() {
   }

   private fun toDetail(item: EbookGuanZhuListModel) {
   }

   private fun toUserHomePage(item: EbookGuanZhuListModel?) {
   }

   private fun toZan(item: EbookGuanZhuListModel) {
   }

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   @SuppressLint(["SetTextI18n"])
   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isShowItemHeadImage(): Boolean {
      return false;
   }

   public open fun isShowProtection(): Boolean {
      return true;
   }

   public override fun loadData() {
   }

   public open fun loadMore() {
   }

   public open fun onGetListData(params: MutableMap<String, Any>) {
   }

   public open fun onGetRegisterTime() {
   }

   public fun setTag(): String {
      return null;
   }

   protected fun showData() {
   }

   protected fun showError() {
   }
}
