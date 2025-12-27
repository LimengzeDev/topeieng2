package com.tpln.dub.studycircle.activity

import android.view.View
import android.view.View.OnClickListener
import android.widget.AdapterView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubActivity
import com.tpln.dub.databinding.DubActivityEbookFollowListBinding
import com.tpln.dub.studycircle.adapter.FollowListAdapter
import com.tpln.dub.studycircle.model.EbookGuanzhuModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

@Route(name = "EBook关注列表", path = "/dub/circle/ebookfollowlist")
class EbookFollowListActivity : BaseDubActivity<DubActivityEbookFollowListBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var currentPageNum: Int
   private final var currentTotal: Int?
   private final var currentTv: TextView?
   private final var followListAdapter: FollowListAdapter?
   private final val list: Unit
      private final get() {
         return null;
      }

   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final var model: EbookGuanzhuModel?
   private final val pageSize: Int
   private final var strAttentionId: String?


   private fun assignViews() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-2$lambda-1`(var0: EbookFollowListActivity, var1: AdapterView, var2: View, var3: Int, var4: Long) {
   }

   private fun initAdapter(list: ArrayList<EbookGuanzhuModel>) {
   }

   private fun initListData() {
   }

   @JvmStatic
   fun `initObserve$lambda-7`(var0: EbookFollowListActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-8`(var0: EbookFollowListActivity, var1: Result) {
   }

   private fun loadMore() {
   }

   private fun showData() {
   }

   private fun showEmpty() {
   }

   private fun showError() {
   }

   private fun showTotalNum(total: Int) {
   }

   private fun toDetail(item: EbookGuanzhuModel) {
   }

   private fun toGuanzhu(model: EbookGuanzhuModel?) {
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

   @SensorsDataInstrumented
   public open fun onClick(v: View) {
   }

   public open fun setTag(): String {
      return null;
   }
}
