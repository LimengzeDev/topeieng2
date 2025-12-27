package com.tpln.dub

import android.view.View
import androidx.databinding.ViewDataBinding
import com.tpln.view.dialog.LoadingDialog

abstract class BaseDubPubActivity<T extends ViewDataBinding> : BaseDubActivity<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var mLoadingDialog: LoadingDialog?

   override fun `_$_clearFindViewByIdCache`() {
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   protected fun dismissPubLoading() {
   }

   public override fun initView() {
   }

   protected fun showPubLoading(stringId: Int, isCancelable: Boolean) {
   }

   protected fun showPubLoading(string: String, isCancelable: Boolean) {
   }

   protected fun updateProgressDialog(progress: String, isCancelable: Boolean) {
   }
}
