package com.tpln.mvvm.fragment

import androidx.databinding.ViewDataBinding
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.view.widget.xrecyclerview.XRecyclerView

abstract class PageSourceFragment<T extends ViewDataBinding, Data> : UiStateFragment<T> {
   public final var pageViewModel: PageViewModel<*>?
      internal final set(value) {
      }


   private fun doMore(list: List<Any>) {
   }

   private fun doStart(list: List<Any>) {
   }

   private fun increaseIndex() {
   }

   public override fun bindAction() {
   }

   public abstract fun bindXRecyclerView(): XRecyclerView {
   }

   public open fun checkData(list: List<Any>): List<Any> {
      return null;
   }

   public open fun doSomeThing(t: Any?) {
   }

   public open fun getEmptyImage(): Int {
      return 0;
   }

   public open fun getEmptyText(): Int {
      return 0;
   }

   public open fun initData() {
   }

   public open fun initView() {
   }

   public open fun onDestroy() {
   }

   public override fun showNoNet(isShowDialog: Boolean) {
   }
}
