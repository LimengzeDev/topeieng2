package com.tpln.mvvm.activity

import androidx.databinding.ViewDataBinding
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.RecyclerView.Adapter
import com.tpln.core.exts.UIExtsKt
import com.tpln.mvvm.R
import com.tpln.mvvm.bean.PageState
import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import com.tpln.view.widget.xrecyclerview.XRecyclerView.LoadingListener
import kotlin.jvm.internal.Intrinsics

abstract class PageSourceBarActivity<T extends ViewDataBinding, Data> : UiBarStateActivity<T> {
   public final var pageViewModel: PageViewModel<List<Any>>?
      internal final set(value) {
         var var3: PageViewModel = this.pageViewModel;
         if (this.pageViewModel != null) {
            if (this.pageViewModel.getMData().get("page_key") != null) {
               var3.getMData().remove("page_key");
            }

            var var2: MutableLiveData = new MutableLiveData();
            var3.getMData().put("page_key", var2);
            var2.removeObservers(this);
         }

         if (this.pageViewModel != null) {
            this.pageViewModel.removeLiveData("page_key");
         }

         this.pageViewModel = var1;
         this.setBaseViewModel(var1);
         var var6: PageViewModel = this.pageViewModel;
         if (this.pageViewModel != null) {
            if (this.pageViewModel.getMData().get("page_key") != null) {
               var6.getMData().remove("page_key");
            }

            var var4: MutableLiveData = new MutableLiveData();
            var6.getMData().put("page_key", var4);
            var4.observe(this, new Observer<T>(this) {
               final PageSourceBarActivity this$0;

               public final void onChanged(T var1) {
               }
            });
         }
      }


   public override fun bindAction() {
      this.setPageViewModel(this.bindVm() as PageViewModel<java.util.List<Data>>);
   }

   public abstract fun bindXRecyclerView(): XRecyclerView {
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
         this.pageViewModel.startLoad(R.string.laoding, this.getEmptyText(), this.getEmptyImage());
      }
   }

   public open fun initView() {
      this.bindXRecyclerView().setLoadingListener(new LoadingListener(this) {
         final PageSourceBarActivity<T, Data> this$0;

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

   public override fun showEmpty(emptyText: Int?, emptyImage: Int?) {
      var var9: PageState;
      if (this.pageViewModel != null) {
         var9 = this.pageViewModel.getPageState();
      } else {
         var9 = null;
      }

      var var5: PageState.Start = PageState.Start.INSTANCE;
      if (Intrinsics.b(var9, PageState.Start.INSTANCE)) {
         super.showEmpty(var1, var2);
      } else {
         var var6: PageState = null;
         if (this.pageViewModel != null) {
            var6 = this.pageViewModel.getPageState();
         }

         if (Intrinsics.b(var6, PageState.Refresh.INSTANCE)) {
            this.bindXRecyclerView().refreshComplete();
         } else {
            this.bindXRecyclerView().loadMoreComplete();
         }
      }

      if (this.pageViewModel != null) {
         this.pageViewModel.setPageState(var5);
      }
   }

   public override fun showError(code: Long, message: String?) {
      var var9: PageState;
      if (this.pageViewModel != null) {
         var9 = this.pageViewModel.getPageState();
      } else {
         var9 = null;
      }

      var var6: PageState.Start = PageState.Start.INSTANCE;
      if (Intrinsics.b(var9, PageState.Start.INSTANCE)) {
         super.showError(var1, var3);
      } else {
         var var7: PageState = null;
         if (this.pageViewModel != null) {
            var7 = this.pageViewModel.getPageState();
         }

         if (Intrinsics.b(var7, PageState.Refresh.INSTANCE)) {
            this.bindXRecyclerView().refreshComplete();
         } else {
            this.bindXRecyclerView().loadMoreComplete();
         }

         UIExtsKt.toast(this, R.string.load_error);
      }

      if (this.pageViewModel != null) {
         this.pageViewModel.setPageState(var6);
      }
   }

   public override fun showLoading(showLoading: Int?, isShowDialog: Boolean) {
      var var4: PageState;
      if (this.pageViewModel != null) {
         var4 = this.pageViewModel.getPageState();
      } else {
         var4 = null;
      }

      if (Intrinsics.b(var4, PageState.Start.INSTANCE)) {
         super.showLoading(var1, var2);
      }
   }

   public override fun <T> showSuccess(t: T) {
      var var7: PageViewModel = this.pageViewModel;
      if (this.pageViewModel != null) {
         super.showSuccess(var1);
         var var3: PageState = var7.getPageState();
         var var6: PageState.Start = PageState.Start.INSTANCE;
         var var2: Boolean = Intrinsics.b(var3, PageState.Start.INSTANCE);
         var var9: BaseRVSimpleAdapter = null;
         if (var2) {
            if (var1 != null && var1 is java.util.List) {
               var var14: Adapter = this.bindXRecyclerView().getAdapter();
               var var10: BaseRVSimpleAdapter = null;
               if (var14 is BaseRVSimpleAdapter) {
                  var10 = var14 as BaseRVSimpleAdapter;
               }

               if (var10 != null) {
                  var10.setData(var1 as java.util.List);
               }

               if ((var1 as java.util.List).size() >= var7.getPageSize()) {
                  this.bindXRecyclerView().setNoMore(false);
                  var7.inCreaseIndex();
               } else {
                  this.bindXRecyclerView().setNoMore(true);
               }
            }
         } else if (var1 is java.util.List) {
            if (Intrinsics.b(var7.getPageState(), PageState.Refresh.INSTANCE)) {
               this.bindXRecyclerView().refreshComplete();
               var var12: Adapter = this.bindXRecyclerView().getAdapter();
               var var11: BaseRVSimpleAdapter = null;
               if (var12 is BaseRVSimpleAdapter) {
                  var11 = var12 as BaseRVSimpleAdapter;
               }

               if (var11 != null) {
                  var11.setData(var1 as java.util.List);
               }
            } else {
               this.bindXRecyclerView().loadMoreComplete();
               var var13: Adapter = this.bindXRecyclerView().getAdapter();
               if (var13 is BaseRVSimpleAdapter) {
                  var9 = var13 as BaseRVSimpleAdapter;
               }

               if (var9 != null) {
                  var9.addMoreData(var1 as java.util.List);
               }
            }

            if ((var1 as java.util.List).size() >= var7.getPageSize()) {
               this.bindXRecyclerView().setNoMore(false);
               var7.inCreaseIndex();
            } else {
               this.bindXRecyclerView().setNoMore(true);
            }
         }

         if (this.pageViewModel != null) {
            this.pageViewModel.setPageState(var6);
         }
      }
   }
}
