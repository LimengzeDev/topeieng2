package com.tpln.message.activity

import android.view.View
import android.view.View.OnClickListener
import androidx.databinding.ViewDataBinding
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.message.fragment.EmptyFragment
import com.tpln.message.fragment.NetErrorFragment
import com.tpln.mvvm.activity.UiStateActivity

abstract class BaseMessageActivity<T extends ViewDataBinding> : UiStateActivity<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mEmptyFragment: EmptyFragment
      private final get() {
         return null;
      }

   private final val mNetErrorFragment: NetErrorFragment
      private final get() {
         return null;
      }

   protected final var parentOnClickListener: OnClickListener
      internal set

   @SensorsDataInstrumented
   @JvmStatic
   fun `parentOnClickListener$lambda-0`(var0: BaseMessageActivity, var1: View) {
   }

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun hide() {
   }

   protected open fun onDestroy() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected fun showEmpty(res: Int, bgColor: Int, emptyDesc: String?, emptyType: Int, emptyRes: Int) {
   }

   public open fun showNetError(res: Int, bgColor: Int, parentOnClickListener: OnClickListener?) {
   }
}
