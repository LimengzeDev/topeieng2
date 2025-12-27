package com.readapp.its.activity

import android.os.Handler
import android.text.SpannableStringBuilder
import android.view.View
import android.view.View.OnClickListener
import com.readapp.its.model.ItsExamMode
import com.readapp.its.viewmodel.ItsViewModel
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.databinding.ActivityExamBinding
import java.util.ArrayList

class ExamActivityKt : UiStateActivity<ActivityExamBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val STATUS_MONI_KAOSHI_END: Int
   private final val STATUS_MONI_KAOSHI_START: Int
   private final val STATUS_MONI_LIANXI_CONTINUE: Int
   private final val STATUS_MONI_LIANXI_END: Int
   private final val STATUS_MONI_LIANXI_START: Int
   private final val STATUS_XUNLIAN_KAOSHI_END: Int
   private final val STATUS_XUNLIAN_KAOSHI_START: Int
   private final val STATUS_XUNLIAN_LIANXI_CONTINUE: Int
   private final val STATUS_XUNLIAN_LIANXI_END: Int
   private final val STATUS_XUNLIAN_LIANXI_START: Int
   private final var examLianxiStatus: Int
   private final var examMoniStatus: Int
   private final var isNeedRefreshPaper: Boolean
   private final var isReSet: Boolean
   private final var itsModeKaoshi: ItsExamMode?
   private final var itsModeLianxi: ItsExamMode?
   private final var itsModeRefresh: ItsExamMode?
   private final val itsModel: ItsViewModel
      private final get() {
         return null;
      }

   private final var list: ArrayList<ItsExamMode>?
   private final val listener: OnClickListener
   private final val mHandlers: Handler


   private fun checkPermissions() {
   }

   private fun conversionSingleLineSize(fistText: String, sendText: String, firstSize: Int, secondSize: Int): SpannableStringBuilder? {
      return null;
   }

   private fun fullOthers() {
   }

   @JvmStatic
   fun `initObserve$lambda-14`(var0: ExamActivityKt, var1: ArrayList) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `listener$lambda-5`(var0: ExamActivityKt, var1: View) {
   }

   private fun loadData() {
   }

   private fun requestGetStudentPaper() {
   }

   private fun showKaoshiEnd() {
   }

   private fun showLianxi() {
   }

   private fun showLianxiEnd() {
   }

   private fun showMoniKaoshiStart() {
   }

   private fun showMoniLianxiContinue() {
   }

   private fun showMoniLianxiStart() {
   }

   private fun showNetDialog(textContent: String?) {
   }

   private fun showXunlianLianxiContinue() {
   }

   private fun showXunlianLianxiStart() {
   }

   private fun showkaoshi() {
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

   protected open fun onPause() {
   }

   public open fun showEmpty(showEmpty: Int?, drawable: Int?) {
   }
}
