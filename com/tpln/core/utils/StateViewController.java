package com.tpln.core.utils

interface StateViewController {
   public abstract fun showEmpty(emptyText: Int?, emptyImage: Int?) {
   }

   public abstract fun showError(code: Long, message: String?) {
   }

   public abstract fun showLoading(showLoading: Int?, isShowDialog: Boolean) {
   }

   public abstract fun showNoNet(isShowDialog: Boolean) {
   }

   public abstract fun <T> showSuccess(t: T) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
