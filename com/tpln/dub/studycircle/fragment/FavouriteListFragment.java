package com.tpln.dub.studycircle.fragment

import android.view.View
import android.widget.AdapterView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.BaseDubFragment
import com.tpln.dub.databinding.DubFragmentEbookListFavouriteDetailBinding
import com.tpln.dub.studycircle.adapter.FavouriteListAdapter
import com.tpln.dub.studycircle.model.EbookFavouriteListModel
import com.tpln.dub.studycircle.model.SpokenIpeiyinRankModel
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.dub.view.PeyinMorePopFavoriteWindow
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import java.util.ArrayList

class FavouriteListFragment : BaseDubFragment<DubFragmentEbookListFavouriteDetailBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var currentPageNum: Int
   private final var ebookType: Int
   private final lateinit var favouriteListAdapter: FavouriteListAdapter
   private final val list: Unit
      private final get() {
         return null;
      }

   private final var mPopWindow: PeyinMorePopFavoriteWindow?
   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final val pageSize: Int
   private final var removeID: String?
   private final var spokenIpeiyinRankModel: SpokenIpeiyinRankModel?
   private final var studentEbookId: String?
   private final var studentId: String?


   private fun getViewByPositon(position: Int): View? {
      return null;
   }

   private fun initAdapter(list: ArrayList<EbookFavouriteListModel>) {
   }

   @JvmStatic
   fun `initObserve$lambda-13`(var0: FavouriteListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: FavouriteListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-15`(var0: FavouriteListFragment, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-16`(var0: FavouriteListFragment, var1: Result) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-6$lambda-4`(var0: FavouriteListFragment, var1: AdapterView, var2: View, var3: Int, var4: Long) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-6$lambda-5`(var0: FavouriteListFragment, var1: View) {
   }

   private fun loadMore() {
   }

   private fun removeFavData() {
   }

   private fun showData() {
   }

   private fun showError() {
   }

   private fun showNone() {
   }

   private fun showPeiyinPopWindow(studentEbookID: String?, position: Int) {
   }

   private fun toDelete(studentEbookID: String) {
   }

   private fun toDetail(item: EbookFavouriteListModel) {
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

   public fun setTag(): String {
      return null;
   }

   public fun showFavDialog(studentEbookID: String?) {
   }
}
