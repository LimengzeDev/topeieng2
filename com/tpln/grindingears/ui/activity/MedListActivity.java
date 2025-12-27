package com.tpln.grindingears.ui.activity

import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.grindingears.bean.GEHotTypeItem
import com.tpln.grindingears.bean.GEVideoInfo
import com.tpln.grindingears.bean.GeBaseListDataModel
import com.tpln.grindingears.databinding.ActivityMedListBinding
import com.tpln.grindingears.viewmodel.GEMainViewModel
import com.tpln.mvvm.activity.UiStateActivity

@Route(name = "视频列表", path = "/GrindingEars/list")
class MedListActivity : UiStateActivity<ActivityMedListBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var mLayoutManager: LinearLayoutManager?
   private final val viewModel: GEMainViewModel
      private final get() {
         return null;
      }



   private fun initHotVideoClass(hotVideoList: MutableList<GEHotTypeItem>) {
   }

   @JvmStatic
   fun `initObserve$lambda-0`(var0: MedListActivity, var1: GeBaseListDataModel) {
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: MedListActivity, var1: java.util.List) {
   }

   private fun initVideoHistory(videoList: MutableList<GEVideoInfo>) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): GEMainViewModel {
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

   protected open fun onDestroy() {
   }

   protected open fun onResume() {
   }

   public open fun resumeRemoteData() {
   }
}
