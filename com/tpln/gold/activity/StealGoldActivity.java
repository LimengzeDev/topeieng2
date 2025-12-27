package com.tpln.gold.activity

import android.annotation.SuppressLint
import android.app.Activity
import android.graphics.PathMeasure
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.gold.api.AnimationAction
import com.tpln.gold.api.AnimationActionImpl
import com.tpln.gold.databinding.ActivityStealGoldBinding
import com.tpln.gold.databinding.ItemStealGoldBinding
import com.tpln.gold.model.ListBean
import com.tpln.gold.model.StealAnswerModel
import com.tpln.gold.viewmodel.GoldViewModel
import com.tpln.gold.viewmodel.PageStealGoldViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView

@Route(name = "偷金币", path = "/goldcomponent/stealgold")
class StealGoldActivity : PageCustomActivity<ActivityStealGoldBinding, ListBean>, AnimationAction {
   private AnimationActionImpl $$delegate_0;
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val adapter: BaseRVSimpleAdapter<ListBean, ItemStealGoldBinding>
      private final get() {
         return null;
      }

   private final var currentIv: ImageView?
   private final var currentStealPosition: Int
   private final val goldModel: GoldViewModel
      private final get() {
         return null;
      }

   private final val mCurrentPosition: FloatArray
   private final val mLayoutManager: LinearLayoutManager
      private final get() {
         return null;
      }

   private final var mPathMeasure: PathMeasure?
   private final var mStealGoldNum: Long
   private final val viewModel: PageStealGoldViewModel
      private final get() {
         return null;
      }



   @SuppressLint(["SetTextI18n"])
   private fun analyzeStealData(data: StealAnswerModel) {
   }

   private fun assignViews() {
   }

   private fun hideStateView() {
   }

   private fun questionInfo() {
   }

   @SuppressLint(["SetTextI18n"])
   private fun refreshStealGoldNum() {
   }

   private fun reset() {
   }

   private fun startHandClickAnimation(startView: ImageView) {
   }

   private fun toSteal(studentID: String) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      return null;
   }

   public open fun checkLoadMore(list: List<ListBean>): Boolean {
      return false;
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

   public open fun startAnimation(startView: View, handView: View, target: TextView, activity: Activity, currentValue: Int, toValue: Int) {
   }
}
