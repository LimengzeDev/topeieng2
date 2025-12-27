package com.tpln.sprint.activity

import android.content.Intent
import android.view.KeyEvent
import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.LexiconProvider
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.sprint.bean.SprintITAnswerNewBean
import com.tpln.sprint.bean.SprintITResultNewBean
import com.tpln.sprint.databinding.EnsprintActivityIntegratedTrainingNewResultBinding
import com.tpln.sprint.databinding.SprintItemIntegratedTrainingNewResultBinding
import com.tpln.sprint.view.SprintBottomButtonView.ButtonFunctionType
import com.tpln.sprint.viewmodel.SprintIntegratedTrainingResultViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter

@Route(name = "新综合训练结果页", path = "/sprint/integrated/newtraining")
class EnsprintIntegratedTrainingNewResultActivity : UiStateActivity<EnsprintActivityIntegratedTrainingNewResultBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var dataPath: String
      private set
   public final var itResultBean: SprintITResultNewBean?
      internal set
   public final var ldsqData: String
      private set
   private final var lexiconProvider: LexiconProvider?
   public final var onClickListener: (ButtonFunctionType) -> Unit
      internal set
   private final val viewModel: SprintIntegratedTrainingResultViewModel
      private final get() {
         return null;
      }



   private fun back() {
   }

   private fun clearCache() {
   }

   private fun initRvRightOrWrong(itResultBean: SprintITResultNewBean?) {
   }

   @JvmStatic
   fun `initRvRightOrWrong$lambda-2`(var0: Lazy<<unrepresentable>>): BaseRVSimpleAdapter<SprintITAnswerNewBean, SprintItemIntegratedTrainingNewResultBinding> {
      return null;
   }

   private fun isAllRight(): Boolean {
      return false;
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

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
