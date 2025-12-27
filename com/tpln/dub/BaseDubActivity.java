package com.tpln.dub

import android.view.View
import androidx.databinding.ViewDataBinding
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.view.dialog.EnCommonTipsDialog

abstract class BaseDubActivity<T extends ViewDataBinding> : UiStateActivity<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final val isFromMath: Boolean
      public final get() {
         return false;
      }

   private final var mNetChangeWatcher: NetChangeWatcher?
   public final var mNetWifiDialog: EnCommonTipsDialog?
      internal set

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun initView() {
   }

   protected open fun onDestroy() {
   }
}
