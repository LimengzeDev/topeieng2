package com.tpln.grindingears.ui.activity

import android.view.View
import com.tpln.grindingears.bean.GEStudentConfigModel
import com.tpln.grindingears.bean.GEVideoInfo
import com.tpln.grindingears.bean.VideoSelectKindDateModel
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoClassBinding
import com.tpln.grindingears.databinding.ItemGrindingEarsVideoCategoryBinding
import com.tpln.grindingears.ui.fragment.FilmLabelManagerFragment
import com.tpln.grindingears.viewmodel.GEVideoClassViewModel
import com.tpln.mvvm.activity.PageSourceActivity
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import java.util.ArrayList

class GrindingEarsVideoClassActivity : PageSourceActivity<ActivityGrindingEarsVideoClassBinding, GEVideoInfo> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var filmLabelManagerFragment: FilmLabelManagerFragment?
   private final var isInit: Boolean
   private final var mCurrentPage: Int
   public final val madapter: BaseRVSimpleAdapter<GEVideoInfo, ItemGrindingEarsVideoCategoryBinding>
      public final get() {
         return null;
      }

   private final var pageType: Int
   private final var videoCategoryId: Long
   private final var videoCategoryName: String
   private final lateinit var videoList: ArrayList<GEVideoInfo>
   private final var videoSelectKindDateModels: MutableList<VideoSelectKindDateModel>
   private final val viewModel: GEVideoClassViewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-0`(var0: GrindingEarsVideoClassActivity, var1: java.util.List) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: GrindingEarsVideoClassActivity, var1: java.lang.String) {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: java.lang.String) {
   }

   @JvmStatic
   fun `initObserve$lambda-3`(var0: GrindingEarsVideoClassActivity, var1: GEStudentConfigModel) {
   }

   private fun initTab() {
   }

   private fun initVideoList() {
   }

   private fun showLabel() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): GEVideoClassViewModel {
      return null;
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      return null;
   }

   public open fun getDialogLoadingIcon(): Int {
      return 0;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isShowEmptyWithNoData(): Boolean {
      return false;
   }

   public open fun isShowProtection(): Boolean {
      return true;
   }

   public open fun onBackPressed() {
   }

   protected open fun onResume() {
   }

   public open fun resumeRemoteData() {
   }
}
