package com.tpln.dub.studycircle.fragment

import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubFragment
import com.tpln.dub.databinding.DubFragmentEbookListOtherBinding
import com.tpln.dub.studycircle.adapter.OtherWorkListAdapter
import com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder.OnSpecialClickListener
import com.tpln.dub.studycircle.model.EBookSepicallModel
import com.tpln.dub.studycircle.model.EbookBookListPublishModel
import com.tpln.dub.studycircle.model.EbookTitleModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.dub.view.PeiYinTabView.ITabViewSelect
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

class OtherWorkListFragment : BaseDubFragment<DubFragmentEbookListOtherBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var currentPageNum: Int
   private final var ebookTitleModel: EbookTitleModel?
   private final var ebookType: Int
   public final var fragmentIsCreated: Boolean
      internal set
   private final var isSort: Int
   private final var mLastFirstPostion: Int
   private final var mLastFirstTop: Int
   private final val mSortListener: ITabViewSelect
   private final val mSpecialListener: OnSpecialClickListener
   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final var otherWorkListAdapter: OtherWorkListAdapter?
   private final val pageSize: Int
   private final var spokenIpeiyinRankModel: SpokenIpeiyinRankModel?
   private final var studentEbookID: String?
   private final var studentID: String?


   private fun assignViews() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-1$lambda-0`(var0: OtherWorkListFragment, var1: View) {
   }

   private fun getJingPin() {
   }

   private fun getList() {
   }

   private fun initAdapter(list: ArrayList<EbookBookListPublishModel>) {
   }

   private fun initListData() {
   }

   @JvmStatic
   fun `initObserve$lambda-6`(var0: OtherWorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: OtherWorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: OtherWorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: OtherWorkListFragment, var1: Result) {
   }

   private fun loadMore() {
   }

   private fun showData() {
   }

   private fun showEmpty() {
   }

   private fun showError() {
   }

   private fun toDetail(item: EBookSepicallModel?) {
   }

   private fun toDetail(item: EbookBookListPublishModel?) {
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

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public fun setTag(): String {
      return null;
   }
}
