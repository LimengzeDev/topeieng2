package com.tpln.sprint.activity

import android.view.KeyEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.sprint.activity.image.LocalMediaImg
import com.tpln.sprint.databinding.EnsprintActivityWriteResultBinding
import com.tpln.sprint.databinding.SprintItemPic2Binding
import com.tpln.sprint.viewmodel.SprintMainViewModel
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter
import com.tpln.view.adapter.adapterHelper.viewholder.BaseDataBindingHolder
import java.util.ArrayList

@Route(name = "i冲刺 听写，范文默写，知识拓展 结果页", path = "/sprint/write/skills")
class EnsprintWriteResultActivity : UiStateActivity<EnsprintActivityWriteResultBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mViewModel: SprintMainViewModel
      private final get() {
         return null;
      }

   public final var matchInfo: MutableList<String>?
      internal set
   public final var matchInfoJson: String?
      private set
   public final var matchInfoSample: MutableList<String>
      internal set
   public final var picList: ArrayList<LocalMediaImg>?
      internal set
   public final var picListJson: String?
      private set
   public final var secondCourseId: String?
      private set
   private final val sprintPicAdapter: BaseQuickAdapter<LocalMediaImg, BaseDataBindingHolder<SprintItemPic2Binding>>
      private final get() {
         return null;
      }

   public final var sptrintWriteStatusType: Int
      private set


   private fun back(type: Int) {
   }

   private fun initAdapter() {
   }

   @JvmStatic
   fun `initAdapter$lambda-9$lambda-8`(var0: EnsprintWriteResultActivity, var1: BaseQuickAdapter, var2: View, var3: Int) {
   }

   private fun initMatchInfoSample() {
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: EnsprintWriteResultActivity, var1: Any) {
   }

   private fun initParams() {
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

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }
}
