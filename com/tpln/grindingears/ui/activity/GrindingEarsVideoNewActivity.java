package com.tpln.grindingears.ui.activity

import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.grindingears.bean.GEStudentConfigModel
import com.tpln.grindingears.bean.GEVideoInfo
import com.tpln.grindingears.bean.VideoSelectLevelModel
import com.tpln.grindingears.databinding.ActivityGrindingEarsVideoClassBinding
import com.tpln.grindingears.databinding.ItemGrindingEarsVideoCategoryBinding
import com.tpln.grindingears.ui.fragment.FilmLabelManagerNewFragment
import com.tpln.grindingears.viewmodel.GEVideoClassViewNewModel
import com.tpln.mvvm.activity.PageSourceActivity
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import java.util.ArrayList

@Route(name = "视频分类列表", path = "/GrindingEars/sort_list")
class GrindingEarsVideoNewActivity : PageSourceActivity<ActivityGrindingEarsVideoClassBinding, GEVideoInfo> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var filmLabelManagerFragment: FilmLabelManagerNewFragment?
   private final var isInit: Boolean
   public final val madapter: BaseRVSimpleAdapter<GEVideoInfo, ItemGrindingEarsVideoCategoryBinding>
      public final get() {
         return null;
      }

   private final var pageType: Int
   private final var videoCategoryId: Int
   private final var videoCategoryName: String
   private final lateinit var videoList: ArrayList<GEVideoInfo>
   private final var videoSelectKindDateModels: MutableList<VideoSelectLevelModel>
   private final val viewModel: GEVideoClassViewNewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-0`(var0: GrindingEarsVideoNewActivity, var1: java.util.List) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: GrindingEarsVideoNewActivity, var1: GEStudentConfigModel) {
   }

   private fun initTab() {
   }

   private fun initVideoList() {
   }

   private fun showLabel() {
   }

   private fun showVideoClassLogo(videoCategoryId: Int) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): GEVideoClassViewNewModel {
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

   protected open fun onDestroy() {
   }

   protected open fun onResume() {
   }

   public open fun resumeRemoteData() {
   }
}
