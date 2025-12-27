package com.tpln.mailbox.activity

import android.os.Bundle
import android.view.View
import android.view.View.OnClickListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mailbox.databinding.LetterActivityBoxBinding
import com.tpln.mailbox.databinding.LetterItemBoxBinding
import com.tpln.mailbox.fragment.EmptyShowFragment
import com.tpln.mailbox.model.ContactBean
import com.tpln.mailbox.viewmodel.MailBoxViewModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter

@Route(name = "信箱", path = "/letterbox/mail/main")
class LetterboxActivity : BaseLetterBoxActivity<LetterActivityBoxBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mAdapter: BaseRVSimpleAdapter<ContactBean, LetterItemBoxBinding>
      private final get() {
         return null;
      }

   private final val mEmptyFragment: EmptyShowFragment
      private final get() {
         return null;
      }

   private final var mLayoutManager: LinearLayoutManager?
   private final val mOnClickListener: OnClickListener
   private final val viewModel: MailBoxViewModel
      private final get() {
         return null;
      }



   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-1$lambda-0`(var0: LetterboxActivity, var1: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-2`(var0: LetterboxActivity, var1: View) {
   }

   private fun showEmpty(res: Int, bgColor: Int, emptyDesc: String?, emptyType: Int, emptyRes: Int) {
   }

   private fun showExitDialog() {
   }

   private fun <T> startActivity(c: Class<T>?, bundle: Bundle?) {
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

   public fun init() {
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
}
