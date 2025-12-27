package com.tpln.mailbox.activity

import android.view.View
import androidx.databinding.ViewDataBinding
import com.tpln.mvvm.activity.UiStateActivity

abstract class BaseLetterBoxActivity<T extends ViewDataBinding> : UiStateActivity<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun hide() {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }
}
