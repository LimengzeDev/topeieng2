package com.tpln.core.exts

import android.content.Intent
import android.view.LayoutInflater
import android.widget.FrameLayout
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.tpln.core.R
import com.tpln.core.base.ui.activity.BaseActivity
import com.tpln.core.base.ui.fragment.BaseFragment
import com.tpln.core.databinding.ActivityFullStateLayoutBinding
import com.tpln.core.databinding.ActivityRootLayoutBinding
import com.tpln.core.databinding.ActivityRootStateLayoutBinding
import com.tpln.core.utils.FooterController
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.StateViewController
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

@JvmSynthetic
fun `access$addContent`(var0: BaseFragment, var1: FrameLayout): ViewDataBinding {
   return addContent(var0, var1);
}

private fun <T : ViewDataBinding> BaseFragment<T>.addContent(content: FrameLayout): T {
   var var2: ViewDataBinding = DataBindingUtil.i(var0.getLayoutInflater(), var0.getLayoutId(), var1, false);
   var1.addView(var2.getRoot());
   Intrinsics.f(var2, "binding");
   return (T)var2;
}

public fun <T : ViewDataBinding> BaseFragment<T>.bind(): Lazy<T> {
   Intrinsics.g(var0, "<this>");
   return LazyKt.b(
      new Function0<T>(var0) {
         final BaseFragment<T> $this_bind;

         {
            super(0);
            this.$this_bind = var1;
         }

         public final T invoke() {
            var var3: BaseFragment = this.$this_bind;
            var var7: ViewDataBinding;
            if (this.$this_bind is FooterController) {
               if (this.$this_bind is StateViewController) {
                  label53: {
                     var var1: FragmentActivity = this.$this_bind.getActivity();
                     if (var1 != null) {
                        var var2: LayoutInflater = var1.getLayoutInflater();
                        var4 = var2;
                        if (var2 != null) {
                           break label53;
                        }
                     }

                     var4 = this.$this_bind.getLayoutInflater();
                  }

                  var var5: ActivityRootStateLayoutBinding = DataBindingUtil.i(var4, R.layout.activity_root_state_layout, null, false) as ActivityRootStateLayoutBinding;
                  var3.setRootBinding(var5);
                  if (this.$this_bind is HeaderController) {
                     var var48: HeaderController = this.$this_bind as HeaderController;
                     var var27: FrameLayout = var5.header;
                     Intrinsics.f(var5.header, "rootBinding.header");
                     ActivityKt.addHeader(var48, var27);
                  }

                  var var28: FooterController = this.$this_bind as FooterController;
                  var var49: FrameLayout = var5.footer;
                  Intrinsics.f(var5.footer, "rootBinding.footer");
                  ActivityKt.addFooter(var28, var49);
                  var var29: BaseFragment = this.$this_bind;
                  var var6: FrameLayout = var5.content;
                  Intrinsics.f(var5.content, "rootBinding.content");
                  var7 = FragmentKt.access$addContent(var29, var6);
               } else {
                  label58: {
                     var var8: FragmentActivity = this.$this_bind.getActivity();
                     if (var8 != null) {
                        var var30: LayoutInflater = var8.getLayoutInflater();
                        var9 = var30;
                        if (var30 != null) {
                           break label58;
                        }
                     }

                     var9 = this.$this_bind.getLayoutInflater();
                  }

                  var var10: ActivityRootLayoutBinding = DataBindingUtil.i(var9, R.layout.activity_root_layout, null, false) as ActivityRootLayoutBinding;
                  var3.setRootBinding(var10);
                  if (this.$this_bind is HeaderController) {
                     var var50: HeaderController = this.$this_bind as HeaderController;
                     var var32: FrameLayout = var10.header;
                     Intrinsics.f(var10.header, "rootBinding.header");
                     ActivityKt.addHeader(var50, var32);
                  }

                  var var33: FooterController = this.$this_bind as FooterController;
                  var var51: FrameLayout = var10.footer;
                  Intrinsics.f(var10.footer, "rootBinding.footer");
                  ActivityKt.addFooter(var33, var51);
                  var var34: BaseFragment = this.$this_bind;
                  var var11: FrameLayout = var10.content;
                  Intrinsics.f(var10.content, "rootBinding.content");
                  var7 = FragmentKt.access$addContent(var34, var11);
               }
            } else if (this.$this_bind is HeaderController) {
               if (this.$this_bind is StateViewController) {
                  label64: {
                     var var12: FragmentActivity = this.$this_bind.getActivity();
                     if (var12 != null) {
                        var var35: LayoutInflater = var12.getLayoutInflater();
                        var13 = var35;
                        if (var35 != null) {
                           break label64;
                        }
                     }

                     var13 = this.$this_bind.getLayoutInflater();
                  }

                  var var14: ActivityRootStateLayoutBinding = DataBindingUtil.i(var13, R.layout.activity_root_state_layout, null, false) as ActivityRootStateLayoutBinding;
                  var3.setRootBinding(var14);
                  var var36: HeaderController = this.$this_bind as HeaderController;
                  var var52: FrameLayout = var14.header;
                  Intrinsics.f(var14.header, "rootBinding.header");
                  ActivityKt.addHeader(var36, var52);
                  if (this.$this_bind is FooterController) {
                     var var53: FooterController = this.$this_bind as FooterController;
                     var var38: FrameLayout = var14.footer;
                     Intrinsics.f(var14.footer, "rootBinding.footer");
                     ActivityKt.addFooter(var53, var38);
                  }

                  var var39: BaseFragment = this.$this_bind;
                  var var15: FrameLayout = var14.content;
                  Intrinsics.f(var14.content, "rootBinding.content");
                  var7 = FragmentKt.access$addContent(var39, var15);
               } else {
                  label69: {
                     var var16: FragmentActivity = this.$this_bind.getActivity();
                     if (var16 != null) {
                        var var40: LayoutInflater = var16.getLayoutInflater();
                        var17 = var40;
                        if (var40 != null) {
                           break label69;
                        }
                     }

                     var17 = this.$this_bind.getLayoutInflater();
                  }

                  var var18: ActivityRootLayoutBinding = DataBindingUtil.i(var17, R.layout.activity_root_layout, null, false) as ActivityRootLayoutBinding;
                  var3.setRootBinding(var18);
                  var var41: HeaderController = this.$this_bind as HeaderController;
                  var var54: FrameLayout = var18.header;
                  Intrinsics.f(var18.header, "rootBinding.header");
                  ActivityKt.addHeader(var41, var54);
                  if (this.$this_bind is FooterController) {
                     var var43: FooterController = this.$this_bind as FooterController;
                     var var55: FrameLayout = var18.footer;
                     Intrinsics.f(var18.footer, "rootBinding.footer");
                     ActivityKt.addFooter(var43, var55);
                  }

                  var var44: BaseFragment = this.$this_bind;
                  var var19: FrameLayout = var18.content;
                  Intrinsics.f(var18.content, "rootBinding.content");
                  var7 = FragmentKt.access$addContent(var44, var19);
               }
            } else if (this.$this_bind is StateViewController) {
               label80: {
                  var var20: FragmentActivity = this.$this_bind.getActivity();
                  if (var20 != null) {
                     var var45: LayoutInflater = var20.getLayoutInflater();
                     var21 = var45;
                     if (var45 != null) {
                        break label80;
                     }
                  }

                  var21 = this.$this_bind.getLayoutInflater();
               }

               var var22: ActivityFullStateLayoutBinding = DataBindingUtil.i(var21, R.layout.activity_full_state_layout, null, false) as ActivityFullStateLayoutBinding;
               var3.setRootBinding(var22);
               var var46: BaseFragment = this.$this_bind;
               var var23: FrameLayout = var22.content;
               Intrinsics.f(var22.content, "rootBinding.content");
               var7 = FragmentKt.access$addContent(var46, var23);
            } else {
               label75: {
                  var var24: FragmentActivity = this.$this_bind.getActivity();
                  if (var24 != null) {
                     var var47: LayoutInflater = var24.getLayoutInflater();
                     var25 = var47;
                     if (var47 != null) {
                        break label75;
                     }
                  }

                  var25 = this.$this_bind.getLayoutInflater();
               }

               var7 = DataBindingUtil.i(var25, this.$this_bind.getLayoutId(), null, false);
               var3.setRootBinding(var7);
            }

            return (T)var7;
         }
      }
   );
}

public fun <T : BaseActivity<*>> Fragment.open(cls: Class<T>, intent: Intent?) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "cls");
   var var3: Intent = var2;
   if (var2 == null) {
      var3 = new Intent(var0.requireContext(), var1);
   }

   if (var3.getComponent() == null) {
      var3.setClass(var0.requireContext(), var1);
   }

   var0.startActivity(var3);
}

@JvmSynthetic
fun `open$default`(var0: Fragment, var1: Class, var2: Intent, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = null;
   }

   open(var0, var1, var2);
}

