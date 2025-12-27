package com.tpln.mvvm.activity

import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.mvvm.R
import com.tpln.mvvm.bean.PageState
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import com.tpln.view.widget.xrecyclerview.XRecyclerView.LoadingListener
import kotlin.jvm.internal.Intrinsics

abstract class PageSourceActivity<T extends ViewDataBinding, Data> : UiStateActivity<T> {
   public final var pageViewModel: PageViewModel<*>?
      internal final set(value) {
         var var2: PageViewModel = this.pageViewModel;
         if (this.pageViewModel != null) {
            if (this.pageViewModel.getMData().get("page_key") != null) {
               var2.getMData().remove("page_key");
            }

            var var3: MutableLiveData = new MutableLiveData();
            var2.getMData().put("page_key", var3);
            var3.removeObservers(this);
         }

         if (this.pageViewModel != null) {
            this.pageViewModel.removeLiveData("page_key");
         }

         this.pageViewModel = var1;
         this.setBaseViewModel(var1);
         var2 = this.pageViewModel;
         if (this.pageViewModel != null) {
            if (this.pageViewModel.getMData().get("page_key") != null) {
               var2.getMData().remove("page_key");
            }

            var var4: MutableLiveData = new MutableLiveData();
            var2.getMData().put("page_key", var4);
            var4.observe(this, new Observer<T>(this) {
               final PageSourceActivity this$0;

               public final void onChanged(T var1) {
               }
            });
         }
      }


   private fun doMore(list: List<Any>) {
      var var5: PageViewModel = this.pageViewModel;
      if (this.pageViewModel != null) {
         var var2: Boolean = Intrinsics.b(this.pageViewModel.getPageState(), PageState.Refresh.INSTANCE);
         var var3: BaseRVSimpleAdapter = null;
         if (var2) {
            this.bindXRecyclerView().refreshComplete();
            var var8: Adapter = this.bindXRecyclerView().getAdapter();
            if (var8 is BaseRVSimpleAdapter) {
               var3 = var8 as BaseRVSimpleAdapter;
            }

            if (var3 != null) {
               var3.setData(var1);
            }
         } else {
            this.bindXRecyclerView().loadMoreComplete();
            var var6: Adapter = this.bindXRecyclerView().getAdapter();
            var3 = null;
            if (var6 is BaseRVSimpleAdapter) {
               var3 = var6 as BaseRVSimpleAdapter;
            }

            if (var3 != null) {
               var3.addMoreData(this.checkData(var1));
            }
         }

         if (var1.size() >= var5.getPageSize()) {
            this.bindXRecyclerView().setNoMore(false);
            this.increaseIndex();
         } else {
            this.bindXRecyclerView().setNoMore(true);
         }

         this.doSomeThing(var1);
      }
   }

   private fun doStart(list: List<Any>) {
      this.bindXRecyclerView().refreshComplete();
      if (var1.isEmpty() xor true) {
         var var3: Adapter = this.bindXRecyclerView().getAdapter();
         var var6: BaseRVSimpleAdapter;
         if (var3 is BaseRVSimpleAdapter) {
            var6 = var3 as BaseRVSimpleAdapter;
         } else {
            var6 = null;
         }

         if (var6 != null) {
            var6.setData(var1);
         }

         var var2: Int = var1.size();
         var var4: PageViewModel = this.pageViewModel;
         Intrinsics.d(this.pageViewModel);
         if (var2 >= var4.getPageSize()) {
            this.bindXRecyclerView().setNoMore(false);
            this.increaseIndex();
         } else {
            this.bindXRecyclerView().setNoMore(true);
         }
      } else if (this.isShowEmptyWithNoData()) {
         var var5: FrameLayout = this.getContent();
         Intrinsics.f(var5, "content");
         var5.setVisibility(8);
         this.showEmpty(this.getEmptyText(), this.getEmptyImage());
      }
   }

   private fun increaseIndex() {
      if (this.pageViewModel != null) {
         this.pageViewModel.setPageIndex(this.pageViewModel.getPageIndex() + 1);
      }
   }

   public override fun bindAction() {
      this.setPageViewModel(this.bindVm() as PageViewModel<?>);
   }

   public abstract fun bindXRecyclerView(): XRecyclerView {
   }

   public open fun checkData(list: List<Any>): List<Any> {
      Intrinsics.g(var1, "list");
      return var1;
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
      if (this.pageViewModel != null) {
         this.pageViewModel.setPageIndex(1);
      }

      if (this.pageViewModel != null) {
         this.pageViewModel.startLoad(R.string.laoding, this.getEmptyText(), this.getEmptyImage());
      }
   }

   public open fun initView() {
      this.bindXRecyclerView().setLoadingListener(new LoadingListener(this) {
         final PageSourceActivity<T, Data> this$0;

         public void onLoadMore() {
         }

         public void onRefresh() {
         }
      });
   }

   protected open fun onDestroy() {
      super.onDestroy();
      this.bindXRecyclerView().destroy();
   }
}
