package com.tpln.sprint.activity

import android.app.Dialog
import android.view.View
import android.view.View.OnClickListener
import android.widget.ImageView
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.sprint.bean.SprintRankBean
import com.tpln.sprint.bean.StudentRankVo
import com.tpln.sprint.databinding.SprintItemRankBinding
import com.tpln.sprint.databinding.SprintLayoutRankBinding
import com.tpln.sprint.viewmodel.SprintRankViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter

@Route(name = "i冲刺排行榜", path = "/sprint/rank")
class SprintRankActivity : UiStateActivity<SprintLayoutRankBinding>, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val adapter: BaseRVSimpleAdapter<StudentRankVo, SprintItemRankBinding>
      private final get() {
         return null;
      }

   private final lateinit var dialog: Dialog
   public final val dp10: Int?
   public final val dp39: Int?
   public final val dp4: Int?
   private final val sprintRankViewModel: SprintRankViewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-3`(var0: SprintRankActivity, var1: SprintRankBean) {
   }

   private fun loadMedalImage(rank: Int): Int {
      return 0;
   }

   private fun loadTopThreeImgWithBorder(ivHead: ImageView, headUrl: String?, rank: Int) {
   }

   private fun setIconCommonSchool(sprintIvRankingHighschool: ImageView, studySection: Int) {
   }

   private fun sprintShowInstructionsDialog() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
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
   public open fun onClick(v: View?) {
   }
}
