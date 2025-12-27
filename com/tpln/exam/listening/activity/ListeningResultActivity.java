package com.tpln.exam.listening.activity

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.exam.databinding.ActivityListeningAnswerBinding
import com.tpln.exam.listening.bean.Answer
import com.tpln.exam.listening.bean.NextCourse
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result

@Route(name = "听力结果页面", path = "/exam/listeningResult")
class ListeningResultActivity : UiStateActivity<ActivityListeningAnswerBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var answers: List<Answer>?
   private final var errorDialog: TipsTwoBtnDialog?
   private final var ivContinue: ImageView?
   private final var ivGoHome: ImageView?
   private final var ivRecommendContinue: ImageView?
   private final var jumpType: String?
   private final var listeningId: String?
   private final val mStatisticService: StatisticService
   private final var nextCourse: NextCourse?
   private final var resourcesType: String?
   private final var resultPram: String?
   private final val smartService: SmartGoHomeService
   private final var tvAccuracyRate: TextView?
   private final var tvUseTime: TextView?
   public final val viewModel: ListeningAnswerViewModel
      public final get() {
         return null;
      }



   private fun clickContinue() {
   }

   private fun clickGoHome() {
   }

   private fun goWhere() {
   }

   @JvmStatic
   fun `initObserve$lambda-4$lambda-2`(var0: ListeningResultActivity, var1: Result) {
   }

   @JvmStatic
   fun `initObserve$lambda-4$lambda-3`(var0: ListeningResultActivity, var1: Result) {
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

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
