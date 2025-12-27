package com.tope365.readapp.plugin.utils

import android.graphics.drawable.ColorDrawable
import android.view.View
import androidx.fragment.app.FragmentActivity
import com.alibaba.android.arouter.facade.annotation.Route
import com.tope365.readapp.componentservice.security.OnPwdHasCancelListener
import com.tope365.readapp.componentservice.security.SecurityConfig
import com.tpln.core.exts.WindowKt
import com.tpln.core.router.provider.SecurityProvider
import com.tpln.core.utils.LDBus
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.layout
import com.tpln.refactor.databinding.ActivityPluginLoadBinding
import kotlin.jvm.functions.Function1
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(path = "/maincomponent/handlersecuritydialog")
class HandlerSecurityDialogActivity : StateLessActivity<ActivityPluginLoadBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var packageName: String
   private final val securityProvider: SecurityProvider
   private final var specialKey: String


   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_plugin_load;
   }

   public open fun initArgus() {
      super.initArgus();
      SecurityConfig.a = this.getIntent().getBooleanExtra("fromPlugin", true);
      var var3: java.lang.String = this.getIntent().getStringExtra("plugin_package_name");
      var var1: java.lang.String = var3;
      if (var3 == null) {
         var1 = "com.tpln.plugin.etp";
      }

      this.packageName = var1;
      var1 = this.getIntent().getStringExtra("plugin_key");
      if (var1 == null) {
         var1 = "com.tpln.plugin.etp";
      }

      this.specialKey = var1;
   }

   public open fun initData() {
   }

   public open fun initObserve() {
      LDBus.INSTANCE.observer("close_dialog_window", new Function1<Object, Unit>(this) {
         final HandlerSecurityDialogActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
   }

   public open fun initView() {
      this.getWindow().setBackgroundDrawable(new ColorDrawable(0));
      WindowKt.hideSystemUI(this.getWindow());
      if (this.securityProvider != null) {
         this.securityProvider.openThePasswordBox(this, 2, 11, new OnPwdHasCancelListener(this) {
            final HandlerSecurityDialogActivity this$0;

            public void cancel() {
            }

            public void onPwdCheckSuccess(@Nullable FragmentActivity var1, int var2) {
            }
         });
      }
   }

   protected open fun onResume() {
      super.onResume();
      this.getWindow().setBackgroundDrawable(new ColorDrawable(0));
   }
}
