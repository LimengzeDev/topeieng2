package com.tpln.message.activity

import android.annotation.SuppressLint
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import android.view.View.OnClickListener
import androidx.databinding.ViewDataBinding
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.message.fragment.EmptyFragment
import com.tpln.message.fragment.NetErrorFragment
import com.tpln.mvvm.activity.PageSourceActivity

abstract class PageMessageActivity<T extends ViewDataBinding, Data> : PageSourceActivity<T, Data> {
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

   @SuppressLint(["DiscouragedPrivateApi"])
   private fun callUpActivity() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `parentOnClickListener$lambda-0`(var0: PageMessageActivity, var1: View) {
   }

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun applyOverrideConfiguration(overrideConfiguration: Configuration?) {
   }

   public open fun hide() {
   }

   protected fun hideStateView() {
   }

   @SuppressLint(["SourceLockedOrientationActivity"])
   protected open fun onCreate(savedInstanceState: Bundle?) {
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
