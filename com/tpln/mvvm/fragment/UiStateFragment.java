package com.tpln.mvvm.fragment

import android.content.Context
import android.view.View
import android.widget.FrameLayout
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import com.tpln.core.base.ui.fragment.BaseFragment
import com.tpln.core.base.widget.state.StatusView
import com.tpln.core.base.widget.state.StatusView.OnRetryListener
import com.tpln.core.databinding.ActivityFullStateLayoutBinding
import com.tpln.core.databinding.ActivityRootStateLayoutBinding
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FooterController
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.L
import com.tpln.core.utils.MyUtilsKt
import com.tpln.core.utils.StateViewController
import com.tpln.mvvm.R
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.view.dialog.LoadingDialog
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

abstract class UiStateFragment<T extends ViewDataBinding> : BaseFragment<T>, StateViewController {
   public final var baseViewModel: BaseViewModel?
      internal final set(value) {
         this.dismissLoadingDialog();
         var var3: BaseViewModel = this.baseViewModel;
         if (this.baseViewModel != null) {
            if (this.baseViewModel.getMData().get("state_livedata_key") != null) {
               var3.getMData().remove("state_livedata_key");
            }

            var var2: MutableLiveData = new MutableLiveData();
            var3.getMData().put("state_livedata_key", var2);
            var2.removeObservers(this);
         }

         if (this.baseViewModel != null) {
            this.baseViewModel.removeLiveData("state_livedata_key");
         }

         this.baseViewModel = var1;
         this.getStateView().setOnRetryListener(new OnRetryListener(this) {
            final UiStateFragment<T> this$0;

            {
               this.this$0 = var1;
            }

            public void onRetry(@Nullable View var1) {
               this.this$0.initData();
            }
         });
         var var6: BaseViewModel = this.baseViewModel;
         if (this.baseViewModel != null) {
            if (this.baseViewModel.getMData().get("state_livedata_key") != null) {
               var6.getMData().remove("state_livedata_key");
            }

            var var4: MutableLiveData = new MutableLiveData();
            var6.getMData().put("state_livedata_key", var4);
            var4.observe(this, new Observer<T>(this) {
               final UiStateFragment this$0;

               {
                  this.this$0 = var1;
               }

               public final void onChanged(T var1) {
                  var1 = var1;
                  if (var1 is Result.Loading) {
                     this.this$0.showLoading((var1 as Result.Loading).getShowLoading(), (var1 as Result.Loading).isShowDialog());
                  } else if (var1 is Result.Success) {
                     var var5: Result.Success = var1 as Result.Success;
                     if ((var1 as Result.Success).isDismissLoading()) {
                        this.this$0.showSuccess(var5.getData());
                     }
                  } else if (var1 is Result.NoData) {
                     this.this$0.showEmpty((var1 as Result.NoData).getText(), (var1 as Result.NoData).getDrawable());
                  } else if (var1 is Result.Error) {
                     this.this$0.showError((var1 as Result.Error).getCode(), (var1 as Result.Error).getMessage());
                  } else if (var1 is Result.NoNet) {
                     this.this$0.showNoNet((var1 as Result.NoNet).isShowDialog());
                  }
               }
            });
         }
      }

   public final val content: FrameLayout
      public final get() {
         return this.content$delegate.getValue() as FrameLayout;
      }

   private final val loadingDialog: LoadingDialog by LazyKt.b(new Function0<LoadingDialog>(this) {
      final UiStateFragment<T> this$0;

      {
         super(0);
         this.this$0 = var1;
      }

      @NotNull
      public final LoadingDialog invoke() {
         var var2: Context = this.this$0.requireContext();
         Intrinsics.f(var2, "requireContext()");
         var var1: Int;
         if (this.this$0.getDialogLoadingIcon() != -1) {
            var1 = this.this$0.getDialogLoadingIcon();
         } else {
            var1 = null;
         }

         var var3: LoadingDialog = new LoadingDialog(var2, var1, new Function0<Unit>(this.this$0) {
            final UiStateFragment<T> this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final void invoke() {
               var var1: BaseViewModel = this.this$0.getBaseViewModel();
               if (var1 != null) {
                  var1.cancel();
               }
            }
         });
         var3.setFitSystemWindow(this.this$0.isLoadingDialogFitWindow());
         return var3;
      }
   })
      private final get() {
         return this.loadingDialog$delegate.getValue() as LoadingDialog;
      }

   public final val stateView: StatusView by LazyKt.b(new Function0<StatusView>(this) {
      final UiStateFragment<T> this$0;

      {
         super(0);
         this.this$0 = var1;
      }

      @NotNull
      public final StatusView invoke() {
         var var1: UiStateFragment = this.this$0;
         var var2: StatusView;
         if (this.this$0 !is HeaderController && this.this$0 !is FooterController) {
            var2 = (this.this$0.getRootBinding() as ActivityFullStateLayoutBinding).stateView;
         } else {
            var2 = (this.this$0.getRootBinding() as ActivityRootStateLayoutBinding).stateView;
         }

         return var2;
      }
   })
      public final get() {
         return this.stateView$delegate.getValue() as StatusView;
      }


   open fun UiStateFragment() {
      this.content$delegate = LazyKt.b(new Function0<FrameLayout>(this) {
         final UiStateFragment<T> this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         @NotNull
         public final FrameLayout invoke() {
            var var1: UiStateFragment = this.this$0;
            var var2: FrameLayout;
            if (this.this$0 !is HeaderController && this.this$0 !is FooterController) {
               var2 = (this.this$0.getRootBinding() as ActivityFullStateLayoutBinding).content;
            } else {
               var2 = (this.this$0.getRootBinding() as ActivityRootStateLayoutBinding).content;
            }

            return var2;
         }
      });
   }

   private fun showLoadingDialog(showLoading: Int?) {
      L.dl("tp-mvvm", "显示loading");
      this.getLoadingDialog().setShowLoading(var1);
   }

   private fun showStateError(message: String?) {
      if (this.isShowRetryButton()) {
         if (this.getErrorIcon() != -1) {
            this.getStateView().showError(var1, this.getErrorIcon(), true, this.setShowErrorText(), new Function0<Unit>(this) {
               final UiStateFragment<T> this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.showErrorToDo();
               }
            });
         } else {
            var var2: StatusView = this.getStateView();
            Intrinsics.f(var2, "stateView");
            StatusView.showError$default(var2, var1, 0, true, this.setShowErrorText(), new Function0<Unit>(this) {
               final UiStateFragment<T> this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  this.this$0.showErrorToDo();
               }
            }, 2, null);
         }
      } else if (this.getErrorIcon() != -1) {
         var var3: StatusView = this.getStateView();
         Intrinsics.f(var3, "stateView");
         StatusView.showError$default(var3, var1, this.getErrorIcon(), false, null, null, 28, null);
      } else {
         var var4: StatusView = this.getStateView();
         Intrinsics.f(var4, "stateView");
         StatusView.showError$default(var4, var1, 0, false, null, null, 30, null);
      }
   }

   public open fun bindAction() {
      this.setBaseViewModel(this.bindVm());
   }

   public abstract fun bindVm(): BaseViewModel? {
   }

   public open fun checkToLogin(code: Long, message: String?): Boolean {
      return MyUtilsKt.clearToLogin(var1, var3);
   }

   protected fun dismissLoadingDialog() {
      L.dl("tp-mvvm", "隐藏loading");
      this.getLoadingDialog().dismiss();
   }

   public open fun getDialogLoadingIcon(): Int {
      return -1;
   }

   public open fun getErrorIcon(): Int {
      return -1;
   }

   public open fun getLoadingIcon(): Int {
      return -1;
   }

   public open fun isLoadingDialogFitWindow(): Boolean {
      return false;
   }

   public open fun isShowEmptyButton(): Boolean {
      return false;
   }

   public open fun isShowRetryButton(): Boolean {
      return false;
   }

   public open fun onDestroyView() {
      super.onDestroyView();
      this.dismissLoadingDialog();
   }

   public open fun setShowEmptyText(): String {
      return "";
   }

   public open fun setShowErrorText(): String {
      return "";
   }

   public open fun showEmpty(showEmpty: Int?, drawable: Int?) {
      L.d("showEmpty");
      if (this.getLoadingDialog().isShowing()) {
         this.dismissLoadingDialog();
      } else {
         var var5: FrameLayout = this.getContent();
         Intrinsics.f(var5, "content");
         var var3: Boolean;
         if (var5.getVisibility() == 8) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         if (var3) {
            if (this.isShowEmptyButton()) {
               var var9: StatusView = this.getStateView();
               if (var1 != null) {
                  var3 = var1;
               } else {
                  var3 = R.string.empty_content;
               }

               var var4: Int;
               if (var2 != null) {
                  var4 = var2;
               } else {
                  var4 = R.drawable.data_is_empty;
               }

               var9.showEmpty(var3, var4, true, this.setShowEmptyText(), new Function0<Unit>(this) {
                  {
                     super(0, var1, UiStateFragment::class.java, "showEmptyToDo", "showEmptyToDo()V", 0);
                  }

                  public final void invoke() {
                     (super.receiver as UiStateFragment).showEmptyToDo();
                  }
               });
            } else {
               var var10: StatusView = this.getStateView();
               Intrinsics.f(var10, "stateView");
               if (var1 != null) {
                  var3 = var1;
               } else {
                  var3 = R.string.empty_content;
               }

               var var8: Int;
               if (var2 != null) {
                  var8 = var2;
               } else {
                  var8 = R.drawable.data_is_empty;
               }

               StatusView.showEmpty$default(var10, var3, var8, false, null, null, 28, null);
            }
         }
      }
   }

   public open fun showEmptyToDo() {
   }

   public open fun showError(code: Long, message: String?) {
      if (!this.checkToLogin(var1, var3)) {
         if (this.getLoadingDialog().isShowing()) {
            this.dismissLoadingDialog();
            if (var1 == -1001L) {
               UIExtsKt.toast(this, R.string.no_net_toast);
            } else if (var1 == -1000L) {
               if (AppManagerKt.getDebugConfig()) {
                  UIExtsKt.toast$default(this, var3, 0, 2, null);
               } else {
                  UIExtsKt.toast(this, R.string.error_data);
               }
            }
         } else {
            var var5: FrameLayout = this.getContent();
            Intrinsics.f(var5, "content");
            var var4: Boolean;
            if (var5.getVisibility() == 8) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               if (var1 == -1001L) {
                  var var6: StatusView = this.getStateView();
                  Intrinsics.f(var6, "stateView");
                  StatusView.showError$default(var6, R.string.no_net_toast, 0, 2, null);
               } else if (var1 == -1000L) {
                  if (AppManagerKt.getDebugConfig()) {
                     this.showStateError(var3);
                  } else {
                     this.showStateError(this.getResources().getString(R.string.error_data));
                  }
               } else if (AppManagerKt.getDebugConfig()) {
                  this.showStateError(var3);
               } else {
                  this.showStateError(this.getResources().getString(R.string.error_data));
               }
            }
         }
      }
   }

   public open fun showErrorToDo() {
      this.initData();
   }

   public open fun showLoading(showLoading: Int?, isShowDialog: Boolean) {
      L.d("UiStateActivity showLoading");
      if (var2) {
         this.showLoadingDialog(var1);
      } else {
         var var3: FrameLayout = this.getContent();
         Intrinsics.f(var3, "content");
         var3.setVisibility(8);
         if (this.getLoadingIcon() != -1) {
            this.getStateView().showLoading(var1, this.getLoadingIcon());
         } else {
            var var4: StatusView = this.getStateView();
            Intrinsics.f(var4, "stateView");
            StatusView.showLoading$default(var4, var1, 0, 2, null);
         }
      }
   }

   public open fun showNoNet(isShowDialog: Boolean) {
      UIExtsKt.toast(this, R.string.no_net_toast);
   }

   public open fun <T> showSuccess(t: T) {
      L.d("showSuccess");
      if (this.getLoadingDialog().isShowing()) {
         this.dismissLoadingDialog();
      } else {
         var1 = this.getContent();
         Intrinsics.f(var1, "content");
         var1.setVisibility(0);
         this.getStateView().showContent();
      }
   }
}
