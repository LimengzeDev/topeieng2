package com.tpln.dub

import android.view.View
import androidx.databinding.ViewDataBinding
import com.tpln.mvvm.fragment.UiStateFragment

abstract class BaseDubFragment<T extends ViewDataBinding> : UiStateFragment<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final val isFromMath: Boolean
      public final get() {
         return false;
      }


   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun loadData() {
   }
}
