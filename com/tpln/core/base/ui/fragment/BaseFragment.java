package com.tpln.core.base.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.lifecycle.LifecycleOwnerKt
import androidx.viewbinding.ViewBinding
import com.alibaba.android.arouter.launcher.ARouter
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.databinding.ActivityFullStateLayoutBinding
import com.tpln.core.databinding.ActivityRootLayoutBinding
import com.tpln.core.databinding.ActivityRootStateLayoutBinding
import com.tpln.core.exts.FragmentKt
import com.tpln.core.router.provider.EyeProtectionProvider
import com.tpln.core.utils.FooterController
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.L
import com.tpln.core.utils.StateViewController
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

abstract class BaseFragment<T extends ViewDataBinding> : Fragment {
   public final val binding: Any
      public final get() {
         return (T)this.binding$delegate.getValue();
      }

   private final var lazyResume: Boolean
   private final val mProvider: EyeProtectionProvider = ARouter.getInstance().navigation(EyeProtectionProvider.class) as EyeProtectionProvider
   public final var rootBinding: ViewBinding?
      internal set

   open fun BaseFragment() {
      this.binding$delegate = FragmentKt.bind(this);
   }

   private fun showProtection() {
      if (this.mProvider != null) {
         this.mProvider.show(this.isShowProtection(), this.getClass().getSimpleName());
      }
   }

   public abstract fun bindAction() {
   }

   public abstract fun getLayoutId(): Int {
   }

   public fun <T> getRootBinding(): T {
      return (T)this.rootBinding;
   }

   public open fun initArgus() {
   }

   public abstract fun initData() {
   }

   public abstract fun initObserve() {
   }

   public abstract fun initView() {
   }

   public open fun isShowProtection(): Boolean {
      return false;
   }

   public open fun onActivityCreated(savedInstanceState: Bundle?) {
      super.onActivityCreated(var1);
      L.dl("tp-mvvm", "BaseFragment onActivityCreated");
      this.initArgus();
      this.bindAction();
      this.initObserve();
      LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final BaseFragment<T> this$0;

         {
            super(2, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.this$0, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);
               this.this$0.initView();
               L.dl("tp-mvvm", "BaseFragment initData 发起请求");
               this.this$0.initData();
               BaseFragment.access$setLazyResume$p(this.this$0, false);
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      });
   }

   public open fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
      Intrinsics.g(var1, "inflater");
      L.dl("tp-mvvm", "=======onCreateView========");
      this.getBinding().setLifecycleOwner(this);
      var var4: View;
      if (this !is HeaderController && this !is FooterController) {
         if (this is StateViewController) {
            var4 = (this.<ViewDataBinding>getRootBinding() as ActivityFullStateLayoutBinding).getRoot();
         } else {
            var4 = this.<ViewDataBinding>getRootBinding().getRoot();
         }
      } else if (this is StateViewController) {
         var4 = (this.<ViewDataBinding>getRootBinding() as ActivityRootStateLayoutBinding).getRoot();
      } else {
         var4 = (this.<ViewDataBinding>getRootBinding() as ActivityRootLayoutBinding).getRoot();
      }

      return var4;
   }

   public open fun onDestroyView() {
      super.onDestroyView();
      L.dl("tp-mvvm", "BaseFragment onDestroyView");
   }

   @SensorsDataInstrumented
   open fun onHiddenChanged(var1: Boolean) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   @SensorsDataInstrumented
   public open fun onResume() {
      super.onResume();
      BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final BaseFragment<T> this$0;

         {
            super(2, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.this$0, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            IntrinsicsKt.d();
            if (this.label == 0) {
               ResultKt.b(var1);
               if (BaseFragment.access$getLazyResume$p(this.this$0)) {
                  this.this$0.resumeRemoteData();
               }

               BaseFragment.access$setLazyResume$p(this.this$0, true);
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 3, null);
      this.showProtection();
      SensorsDataAutoTrackHelper.trackFragmentResume(this);
   }

   @SensorsDataInstrumented
   open fun onViewCreated(var1: View, var2: Bundle) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public open fun resumeRemoteData() {
      L.d("resumeRemoteData");
   }

   @SensorsDataInstrumented
   open fun setUserVisibleHint(var1: Boolean) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
