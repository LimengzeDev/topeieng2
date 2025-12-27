package com.readapp.its.activity

import android.os.Handler
import android.os.Message
import android.view.View
import com.readapp.its.viewmodel.ItsViewModel
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.databinding.ActivitySimulateExamBinding
import java.util.ArrayList

class SimulateExamActivityKt : UiStateActivity<ActivitySimulateExamBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val itsHandler: Handler
   private final val itsModel: ItsViewModel
      private final get() {
         return null;
      }



   @JvmStatic
   fun `initObserve$lambda-1`(var0: SimulateExamActivityKt, var1: ArrayList) {
   }

   private fun loadAll(msg: Message) {
   }

   @JvmStatic
   fun `onDestroy$lambda-0`() {
   }

   private fun requestPaperList() {
   }

   private fun showNetErrorDialog() {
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

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isShowProtection(): Boolean {
      return false;
   }

   protected open fun onDestroy() {
   }
}
