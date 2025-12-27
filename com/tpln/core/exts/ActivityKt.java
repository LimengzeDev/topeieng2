package com.tpln.core.exts

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.os.Build.VERSION
import android.text.TextUtils
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.view.ViewGroup.LayoutParams
import android.widget.FrameLayout
import androidx.core.app.ActivityCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentTransaction
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.facade.callback.NavigationCallback
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.R
import com.tpln.core.base.ui.activity.BaseActivity
import com.tpln.core.databinding.ActivityFullStateLayoutBinding
import com.tpln.core.databinding.ActivityRootLayoutBinding
import com.tpln.core.databinding.ActivityRootStateLayoutBinding
import com.tpln.core.utils.FooterController
import com.tpln.core.utils.HeaderController
import com.tpln.core.utils.L
import com.tpln.core.utils.PermissionUtilsKt
import com.tpln.core.utils.StateViewController
import com.tpln.core.utils.ViewUtilsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

@JvmSynthetic
fun `access$addContent`(var0: BaseActivity, var1: FrameLayout): ViewDataBinding {
   return addContent(var0, var1);
}

private fun <T : ViewDataBinding> BaseActivity<T>.addContent(content: FrameLayout): T {
   var var2: ViewDataBinding = DataBindingUtil.i(LayoutInflater.from(var0), var0.getLayoutId(), var1, false);
   var1.addView(var2.getRoot());
   Intrinsics.f(var2, "binding");
   return (T)var2;
}

public fun FooterController.addFooter(footerContent: FrameLayout) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "footerContent");
   var var2: Int = var0.getFooterLayoutId();
   var var3: View = var0.getFooterView();
   if (var2 != null) {
      var1.addView(ViewUtilsKt.inflateView(var2.intValue(), var1));
      var1.setVisibility(0);
      var2.intValue();
   } else if (var3 != null) {
      var1.addView(var3, new LayoutParams(-1, -2));
      var1.setVisibility(0);
   }
}

public inline fun FragmentActivity.addFragment(containerViewId: Int, bundle: Bundle?, noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "fragment");
   var var4: Fragment = var3.invoke() as Fragment;
   if (!var4.isAdded()) {
      if (var2 != null) {
         var4.setArguments(var2);
      }

      var var5: FragmentTransaction = var0.getSupportFragmentManager().l();
      var5.a(var1, var3.invoke() as Fragment);
      var5.j();
   }
}

@JvmSynthetic
fun `addFragment$default`(var0: FragmentActivity, var1: Int, var2: Bundle, var3: Function0, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "fragment");
   var5 = var3.invoke() as Fragment;
   if (!var5.isAdded()) {
      if (var2 != null) {
         var5.setArguments(var2);
      }

      var var6: FragmentTransaction = var0.getSupportFragmentManager().l();
      var6.a(var1, var3.invoke() as Fragment);
      var6.j();
   }
}

public fun HeaderController.addHeader(headerContent: FrameLayout) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "headerContent");
   var var2: ViewDataBinding = var0.getHeaderLayoutBinding(var1);
   var var3: View = var0.getHeaderView(var1);
   if (var2 != null) {
      var1.addView(var2.getRoot());
      var1.setVisibility(0);
   } else if (var3 != null) {
      var1.addView(var3);
      var1.setVisibility(0);
   }
}

public inline fun FragmentActivity.attachFragment(noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "fragment");
   var var3: Fragment = var1.invoke() as Fragment;
   if (var3.isAdded() && var3.isDetached()) {
      var var2: FragmentTransaction = var0.getSupportFragmentManager().l();
      var2.h(var3);
      var2.j();
   }
}

public fun <T : ViewDataBinding> BaseActivity<T>.bind(): Lazy<T> {
   Intrinsics.g(var0, "<this>");
   return LazyKt.b(
      new Function0<T>(var0) {
         final BaseActivity<T> $this_bind;

         {
            super(0);
            this.$this_bind = var1;
         }

         public final T invoke() {
            var var2: BaseActivity = this.$this_bind;
            var var5: ViewDataBinding;
            if (this.$this_bind is FooterController) {
               if (this.$this_bind is StateViewController) {
                  var var1: ActivityRootStateLayoutBinding = DataBindingUtil.k(this.$this_bind, R.layout.activity_root_state_layout) as ActivityRootStateLayoutBinding;
                  var2.setRootBinding(var1);
                  if (this.$this_bind is HeaderController) {
                     var var15: HeaderController = this.$this_bind as HeaderController;
                     var var3: FrameLayout = var1.header;
                     Intrinsics.f(var1.header, "rootBinding.header");
                     ActivityKt.addHeader(var15, var3);
                  }

                  var var16: FooterController = this.$this_bind as FooterController;
                  var var31: FrameLayout = var1.footer;
                  Intrinsics.f(var1.footer, "rootBinding.footer");
                  ActivityKt.addFooter(var16, var31);
                  var2 = this.$this_bind;
                  var var4: FrameLayout = var1.content;
                  Intrinsics.f(var1.content, "rootBinding.content");
                  var5 = ActivityKt.access$addContent(var2, var4);
               } else {
                  var var6: ActivityRootLayoutBinding = DataBindingUtil.k(this.$this_bind, R.layout.activity_root_layout) as ActivityRootLayoutBinding;
                  var2.setRootBinding(var6);
                  if (this.$this_bind is HeaderController) {
                     var var32: HeaderController = this.$this_bind as HeaderController;
                     var var19: FrameLayout = var6.header;
                     Intrinsics.f(var6.header, "rootBinding.header");
                     ActivityKt.addHeader(var32, var19);
                  }

                  var var33: FooterController = this.$this_bind as FooterController;
                  var var20: FrameLayout = var6.footer;
                  Intrinsics.f(var6.footer, "rootBinding.footer");
                  ActivityKt.addFooter(var33, var20);
                  var2 = this.$this_bind;
                  var var7: FrameLayout = var6.content;
                  Intrinsics.f(var6.content, "rootBinding.content");
                  var5 = ActivityKt.access$addContent(var2, var7);
               }
            } else if (this.$this_bind is HeaderController) {
               if (this.$this_bind is StateViewController) {
                  var var8: ActivityRootStateLayoutBinding = DataBindingUtil.k(this.$this_bind, R.layout.activity_root_state_layout) as ActivityRootStateLayoutBinding;
                  var2.setRootBinding(var8);
                  var var22: HeaderController = this.$this_bind as HeaderController;
                  var var34: FrameLayout = var8.header;
                  Intrinsics.f(var8.header, "rootBinding.header");
                  ActivityKt.addHeader(var22, var34);
                  if (this.$this_bind is FooterController) {
                     var var24: FooterController = this.$this_bind as FooterController;
                     var34 = var8.footer;
                     Intrinsics.f(var8.footer, "rootBinding.footer");
                     ActivityKt.addFooter(var24, var34);
                  }

                  var2 = this.$this_bind;
                  var var9: FrameLayout = var8.content;
                  Intrinsics.f(var8.content, "rootBinding.content");
                  var5 = ActivityKt.access$addContent(var2, var9);
               } else {
                  var var10: ActivityRootLayoutBinding = DataBindingUtil.k(this.$this_bind, R.layout.activity_root_layout) as ActivityRootLayoutBinding;
                  var2.setRootBinding(var10);
                  var var26: HeaderController = this.$this_bind as HeaderController;
                  var var36: FrameLayout = var10.header;
                  Intrinsics.f(var10.header, "rootBinding.header");
                  ActivityKt.addHeader(var26, var36);
                  if (this.$this_bind is FooterController) {
                     var var37: FooterController = this.$this_bind as FooterController;
                     var var28: FrameLayout = var10.footer;
                     Intrinsics.f(var10.footer, "rootBinding.footer");
                     ActivityKt.addFooter(var37, var28);
                  }

                  var2 = this.$this_bind;
                  var var11: FrameLayout = var10.content;
                  Intrinsics.f(var10.content, "rootBinding.content");
                  var5 = ActivityKt.access$addContent(var2, var11);
               }
            } else if (this.$this_bind is StateViewController) {
               var5 = DataBindingUtil.k(this.$this_bind, R.layout.activity_full_state_layout);
               Intrinsics.f(var5, "setContentView<ActivityF…out\n                    )");
               var var38: ActivityFullStateLayoutBinding = var5 as ActivityFullStateLayoutBinding;
               var2.setRootBinding(var5 as ActivityFullStateLayoutBinding);
               var var13: BaseActivity = this.$this_bind;
               var var30: FrameLayout = var38.content;
               Intrinsics.f(var38.content, "rootBinding.content");
               var5 = ActivityKt.access$addContent(var13, var30);
            } else {
               var5 = DataBindingUtil.k(this.$this_bind, this.$this_bind.getLayoutId());
               var2.setRootBinding(var5);
            }

            return (T)var5;
         }
      }
   );
}

public fun Activity.checkAndRequestMorePermissions(permissions: Array<String>, requestCode: Int, hasPermission: () -> Unit) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "permissions");
   Intrinsics.g(var3, "hasPermission");
   var var4: java.util.List = ContextKt.checkPermissions(var0, var1);
   if (var4.isEmpty()) {
      var3.invoke();
   } else {
      var var5: Array<Any> = var4.toArray(new java.lang.String[0]);
      Intrinsics.e(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      requestMorePermissions(var0, var5 as java.lang.String[], var2);
   }
}

public fun Activity.checkAndRequestPermission(permission: String?, requestCode: Int) {
   Intrinsics.g(var0, "<this>");
   if (!ContextKt.checkPermission(var0, var1)) {
      requestPermission(var0, var1, var2);
   }
}

public fun Activity.checkAndRequestPermission(permission: String?, requestCode: Int, hasPermission: () -> Unit) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "hasPermission");
   if (ContextKt.checkPermission(var0, var1)) {
      var3.invoke();
   } else {
      requestPermission(var0, var1, var2);
   }
}

public fun Activity.checkMorePermissions(
   permissions: Array<String>,
   hasPermission: () -> Unit,
   userHasAlreadyTurnedDown: (List<String>) -> Unit,
   userHasAlreadyTurnedDownAndDontAsk: (List<String>) -> Unit
) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "permissions");
   Intrinsics.g(var2, "hasPermission");
   Intrinsics.g(var3, "userHasAlreadyTurnedDown");
   Intrinsics.g(var4, "userHasAlreadyTurnedDownAndDontAsk");
   var var10: Boolean;
   if (var1.length == 0) {
      var10 = true;
   } else {
      var10 = false;
   }

   if (var10) {
      var2.invoke();
   } else {
      var var8: java.util.List = ContextKt.checkPermissions(var0, var1);
      if (var8.isEmpty()) {
         var2.invoke();
      } else {
         var var9: java.util.Iterator = var8.iterator();
         var10 = true;

         while (var9.hasNext()) {
            if (judgePermission(var0, var9.next() as java.lang.String)) {
               var10 = false;
            }
         }

         var var7: java.util.List = CollectionsKt.V0(var8);
         if (!var10) {
            var3.invoke(var7);
         } else {
            var4.invoke(var7);
         }
      }
   }
}

@JvmSynthetic
fun `checkMorePermissions$default`(var0: Activity, var1: Array<java.lang.String>, var2: Function0, var3: Function1, var4: Function1, var5: Int, var6: Any) {
   if ((var5 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   checkMorePermissions(
      var0,
      var1,
      (Function0<Unit>)var2,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var3,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var4
   );
}

public fun Activity.checkPermission(
   permission: String?,
   hasPermission: () -> Unit,
   userHasAlreadyTurnedDown: (String) -> Unit,
   userHasAlreadyTurnedDownAndDontAsk: (String) -> Unit
) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var2, "hasPermission");
   Intrinsics.g(var3, "userHasAlreadyTurnedDown");
   Intrinsics.g(var4, "userHasAlreadyTurnedDownAndDontAsk");
   if (ContextKt.checkPermission(var0, var1)) {
      var2.invoke();
   } else if (judgePermission(var0, var1)) {
      Intrinsics.d(var1);
      var3.invoke(var1);
   } else {
      Intrinsics.d(var1);
      var4.invoke(var1);
   }
}

public inline fun FragmentActivity.detachFragment(noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "fragment");
   var var3: Fragment = var1.invoke() as Fragment;
   if (var3.isAdded() && !var3.isDetached()) {
      var var2: FragmentTransaction = var0.getSupportFragmentManager().l();
      var2.m(var3);
      var2.j();
   }
}

public inline fun FragmentActivity.hideFragment(noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "fragment");
   var var3: Fragment = var1.invoke() as Fragment;
   if (var3.isAdded() && !var3.isHidden()) {
      var var2: FragmentTransaction = var0.getSupportFragmentManager().l();
      var2.p(var3);
      var2.j();
   }
}

public fun Activity.judgePermission(permission: String?): Boolean {
   Intrinsics.g(var0, "<this>");
   var var3: Boolean = false;
   if (var1 != null) {
      var var2: Boolean;
      if (var1.length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var3 = false;
      } else {
         var3 = ActivityCompat.shouldShowRequestPermissionRationale(var0, var1);
      }
   }

   return var3;
}

public fun Activity.onRequestMorePermissionsResult(
   permissions: Array<String>,
   hasPermission: () -> Unit,
   userHasAlreadyTurnedDown: (List<String>) -> Unit,
   userHasAlreadyTurnedDownAndDontAsk: (List<String>) -> Unit
) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "permissions");
   Intrinsics.g(var2, "hasPermission");
   Intrinsics.g(var3, "userHasAlreadyTurnedDown");
   Intrinsics.g(var4, "userHasAlreadyTurnedDownAndDontAsk");
   var var7: java.util.List = ContextKt.checkPermissions(var0, var1);
   if (var7.isEmpty()) {
      var2.invoke();
   } else {
      var var10: Boolean;
      if (var1.length == 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (var10 xor true) {
         var var9: java.util.Iterator = var7.iterator();
         var10 = false;

         while (var9.hasNext()) {
            if (!judgePermission(var0, var9.next() as java.lang.String)) {
               var10 = true;
            }
         }

         var var8: java.util.List = ArraysKt.l0(var1);
         if (var10) {
            var4.invoke(var8);
         } else {
            var3.invoke(var8);
         }
      }
   }
}

@JvmSynthetic
fun `onRequestMorePermissionsResult$default`(
   var0: Activity, var1: Array<java.lang.String>, var2: Function0, var3: Function1, var4: Function1, var5: Int, var6: Any
) {
   if ((var5 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   onRequestMorePermissionsResult(
      var0,
      var1,
      (Function0<Unit>)var2,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var3,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var4
   );
}

public fun Activity.onRequestPermissionResult(
   permission: String?,
   grantResults: IntArray,
   hasPermission: () -> Unit,
   userHasAlreadyTurnedDown: (List<String>) -> Unit,
   userHasAlreadyTurnedDownAndDontAsk: (List<String>) -> Unit
) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var2, "grantResults");
   Intrinsics.g(var3, "hasPermission");
   Intrinsics.g(var4, "userHasAlreadyTurnedDown");
   Intrinsics.g(var5, "userHasAlreadyTurnedDownAndDontAsk");
   if (PermissionUtilsKt.isPermissionRequestSuccess(var2)) {
      var3.invoke();
   } else if (judgePermission(var0, var1)) {
      var var6: java.lang.String = var1;
      if (var1 == null) {
         var6 = "";
      }

      var4.invoke(CollectionsKt.g(new java.lang.String[]{var6}));
   } else {
      var var7: java.lang.String = var1;
      if (var1 == null) {
         var7 = "";
      }

      var5.invoke(CollectionsKt.g(new java.lang.String[]{var7}));
   }
}

@JvmSynthetic
fun `onRequestPermissionResult$default`(
   var0: Activity, var1: java.lang.String, var2: IntArray, var3: Function0, var4: Function1, var5: Function1, var6: Int, var7: Any
) {
   if ((var6 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 16) != 0) {
      var5 = <unrepresentable>.INSTANCE;
   }

   onRequestPermissionResult(
      var0,
      var1,
      var2,
      (Function0<Unit>)var3,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var4,
      (Function1<? super java.util.List<java.lang.String>, Unit>)var5
   );
}

public fun <T : BaseActivity<*>> Activity.open(cls: Class<T>, intent: Intent?) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "cls");
   open(var0, var1, var2, false);
}

public fun <T : BaseActivity<*>> Activity.open(cls: Class<T>, intent: Intent?, isFinish: Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "cls");
   var var4: Intent = var2;
   if (var2 == null) {
      var4 = new Intent(var0, var1);
   }

   if (var4.getComponent() == null) {
      var4.setClass(var0, var1);
   }

   var0.startActivity(var4);
   if (var3) {
      var0.finish();
   }
}

@JvmSynthetic
fun `open$default`(var0: Activity, var1: Class, var2: Intent, var3: Int, var4: Any) {
   if ((var3 and 2) != 0) {
      var2 = null;
   }

   open(var0, var1, var2);
}

@JvmSynthetic
fun `open$default`(var0: Activity, var1: Class, var2: Intent, var3: Boolean, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = false;
   }

   open(var0, var1, var2, var3);
}

public fun <T : BaseActivity<*>> Activity.openForResult(cls: Class<T>, intent: Intent?, requestCode: Int) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "cls");
   var var4: Intent = var2;
   if (var2 == null) {
      var4 = new Intent(var0, var1);
   }

   if (var4.getComponent() == null) {
      var4.setClass(var0, var1);
   }

   var0.startActivityForResult(var4, var3);
}

@JvmSynthetic
fun `openForResult$default`(var0: Activity, var1: Class, var2: Intent, var3: Int, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   if ((var4 and 4) != 0) {
      var3 = 1100;
   }

   openForResult(var0, var1, var2, var3);
}

public fun Activity.openRouter(routePath: String, extras: Bundle?, requestCode: Int, animEnter: Int, animExit: Int, isFinish: Boolean) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "routePath");
   ARouter.getInstance().build(var1).with(var2).withTransition(var4, var5).navigation(var0, var3, new NavigationCallback(var6, var0) {
      final boolean $isFinish;
      final Activity $it;

      {
         this.$isFinish = var1;
         this.$it = var2;
      }

      public void onArrival(@Nullable Postcard var1) {
         if (this.$isFinish) {
            this.$it.finish();
         }
      }

      public void onFound(@Nullable Postcard var1) {
      }

      public void onInterrupt(@Nullable Postcard var1) {
      }

      public void onLost(@Nullable Postcard var1) {
      }
   });
}

@JvmSynthetic
fun `openRouter$default`(var0: Activity, var1: java.lang.String, var2: Bundle, var3: Int, var4: Int, var5: Int, var6: Boolean, var7: Int, var8: Any) {
   if ((var7 and 2) != 0) {
      var2 = null;
   }

   if ((var7 and 4) != 0) {
      var3 = 1001;
   }

   if ((var7 and 8) != 0) {
      var4 = R.anim.anim_enter;
   }

   if ((var7 and 16) != 0) {
      var5 = R.anim.anim_exit;
   }

   if ((var7 and 32) != 0) {
      var6 = false;
   }

   openRouter(var0, var1, var2, var3, var4, var5, var6);
}

public inline fun FragmentActivity.replace(containerViewId: Int, bundle: Bundle?, noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "fragment");
   var var5: Fragment = var3.invoke() as Fragment;
   var var4: FragmentTransaction = var0.getSupportFragmentManager().l();
   var4.s(var1, var5);
   var4.j();
}

public fun Activity.requestMorePermissions(permissions: Array<String?>?, requestCode: Int) {
   Intrinsics.g(var0, "<this>");
   if (var1 != null) {
      var var3: Boolean;
      if (var1.length == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         ActivityCompat.requestPermissions(var0, var1, var2);
      }
   }
}

public fun Activity.requestPermission(permission: String?, requestCode: Int) {
   Intrinsics.g(var0, "<this>");
   if (TextUtils.isEmpty(var1)) {
      L.el("ActivityExt", "requestPermission permission is null");
   } else {
      ActivityCompat.requestPermissions(var0, new java.lang.String[]{var1}, var2);
   }
}

public fun Activity?.setFullScreen() {
   if (var0 != null) {
      if (VERSION.SDK_INT >= 21) {
         var0.getWindow().clearFlags(67108864);
         var0.getWindow().getDecorView().setSystemUiVisibility(1280);
         var0.getWindow().addFlags(Integer.MIN_VALUE);
         var0.getWindow().setStatusBarColor(0);
      } else if (VERSION.SDK_INT >= 19) {
         var0.getWindow().addFlags(67108864);
      }
   }
}

public fun Activity.setStatusBarColor(color: Int) {
   Intrinsics.g(var0, "<this>");
   if (VERSION.SDK_INT >= 21) {
      var var3: Window = var0.getWindow();
      Intrinsics.f(var3, "this.window");
      var3.clearFlags(67108864);
      var3.getDecorView().setSystemUiVisibility(1280);
      var3.addFlags(Integer.MIN_VALUE);
      var3.setStatusBarColor(var0.getResources().getColor(var1));
   } else if (VERSION.SDK_INT >= 19) {
      var var4: Window = var0.getWindow();
      Intrinsics.f(var4, "this.window");
      var4.addFlags(67108864);
   }
}

public inline fun FragmentActivity.showFragment(containerViewId: Int, bundle: Bundle?, noinline fragment: () -> Fragment) {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "fragment");
   var var4: Fragment = var3.invoke() as Fragment;
   if (var4.isAdded()) {
      var var5: FragmentTransaction = var0.getSupportFragmentManager().l();
      var5.z(var4);
      var5.j();
   } else {
      if (var2 != null) {
         var4.setArguments(var2);
      }

      var var6: FragmentTransaction = var0.getSupportFragmentManager().l();
      var6.a(var1, var3.invoke() as Fragment);
      var6.j();
   }
}

@JvmSynthetic
fun `showFragment$default`(var0: FragmentActivity, var1: Int, var2: Bundle, var3: Function0, var4: Int, var5: Any) {
   if ((var4 and 2) != 0) {
      var2 = null;
   }

   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var3, "fragment");
   var5 = var3.invoke() as Fragment;
   if (var5.isAdded()) {
      var var6: FragmentTransaction = var0.getSupportFragmentManager().l();
      var6.z(var5);
      var6.j();
   } else {
      if (var2 != null) {
         var5.setArguments(var2);
      }

      var var7: FragmentTransaction = var0.getSupportFragmentManager().l();
      var7.a(var1, var3.invoke() as Fragment);
      var7.j();
   }
}

