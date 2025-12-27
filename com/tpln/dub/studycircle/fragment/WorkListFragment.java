package com.tpln.dub.studycircle.fragment

import android.view.View
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubFragment
import com.tpln.dub.databinding.DubFragmentEbookListDetailBinding
import com.tpln.dub.studycircle.adapter.WorkListListAdapter
import com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder.OnSpecialClickListener
import com.tpln.dub.studycircle.model.EBookSepicallModel
import com.tpln.dub.studycircle.model.EbookBookListPublishModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.dub.view.PeyinMorePopWorkWindow
import com.tpln.dub.view.PeiYinTabView.ITabViewSelect
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

class WorkListFragment : BaseDubFragment<DubFragmentEbookListDetailBinding> {
   @JvmStatic
   public WorkListFragment.Companion Companion = new WorkListFragment.Companion(null);
   @JvmStatic
   public java.lang.String EXTRA_EBOOK_SHEET = "sheetType";
   @JvmStatic
   public java.lang.String EXTRA_EBOOK_TYPE = "ebookType";
   @JvmStatic
   public java.lang.String EXTRA_UP_STUDENTID = "extra_up_studentId";
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var currentPageNum: Int
   private final var ebookType: Int
   private final var isJumpWeb: Boolean
   private final var isSort: Int
   private final var mLastFirstPostion: Int
   private final var mLastFirstTop: Int
   private final var mPopWindow: PeyinMorePopWorkWindow?
   private final val mPublishListener: ITabViewSelect
   private final val mSortListener: ITabViewSelect
   private final val mSpecialListener: OnSpecialClickListener
   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final val pageSize: Int
   private final var removeID: String?
   private final var sheetType: Int
   private final var spokenIpeiyinRankModel: SpokenIpeiyinRankModel?
   private final var studentEbookId: String?
   private final var studentId: String?
   private final var upStudentId: String?
   private final var workListListAdapter: WorkListListAdapter?


   private fun getJingPin() {
   }

   private fun getList() {
   }

   private fun getViewByPositon(position: Int): View? {
      return null;
   }

   private fun initAdapter(list: ArrayList<EbookBookListPublishModel>?) {
   }

   @JvmStatic
   fun `initObserve$lambda-10`(var0: WorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-12`(var0: WorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: WorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: WorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: WorkListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-9`(var0: WorkListFragment, var1: Result) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-3`(var0: WorkListFragment, var1: View) {
   }

   private fun loadMore() {
   }

   private fun showData() {
   }

   private fun showDialog(studentEbookID: String, isDelete: Boolean, isPublish: Boolean) {
   }

   private fun showError() {
   }

   private fun showPeiyinPopWindow(studentEbookID: String, position: Int, isMatch: Boolean) {
   }

   private fun showWorkNone() {
   }

   private fun toDelete(studentEbookID: String) {
   }

   private fun toDetailPage(item: EBookSepicallModel) {
   }

   private fun toDetailPage(item: EbookBookListPublishModel?) {
   }

   private fun toPublish(studentEbookID: String) {
   }

   private fun toVideoDetail() {
   }

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun dismissPopWindow() {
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

   public open fun isShowProtection(): Boolean {
      return true;
   }

   public override fun loadData() {
   }

   public open fun onResume() {
   }

   public fun setTag(): String {
      return null;
   }

   companion object Companion private constructor() {
      public const val EXTRA_EBOOK_SHEET: String
      public const val EXTRA_EBOOK_TYPE: String
      public const val EXTRA_UP_STUDENTID: String

   }
}
