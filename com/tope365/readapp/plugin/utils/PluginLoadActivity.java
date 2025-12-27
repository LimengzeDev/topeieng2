package com.tope365.readapp.plugin.utils

import android.content.BroadcastReceiver
import android.content.IntentFilter
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.lifecycle.LifecycleOwnerKt
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityPluginLoadBinding
import com.tpln.view.dialog.BaseLoadingDialog
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "插件跳转activity", path = "/maincomponent/plugin/jumpLoad")
open class PluginLoadActivity : StateLessActivity<ActivityPluginLoadBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final lateinit var destPluginPkgName: String
   private final lateinit var fromPluginPkgName: String
   private final var isInitOk: Boolean
   private final val jumpProvider: PluginProviderImpl
      private final get() {
         return this.jumpProvider$delegate.getValue() as PluginProviderImpl;
      }

   private final var loadingDialog: BaseLoadingDialog?
   private final val mFinishReceiver: BroadcastReceiver
   private final var pluginBundle: Bundle?
   private final lateinit var pluginClassPath: String
   private final var pluginDelay: Boolean


   @JvmStatic
   fun `initData$lambda-2`(var0: PluginLoadActivity) {
      Intrinsics.g(var0, "this$0");
      BuildersKt.d(
         LifecycleOwnerKt.getLifecycleScope(var0), Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, null) {
            int label;
            final PluginLoadActivity this$0;

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return null;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return null;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               return null;
            }
         }, 2, null
      );
   }

   open fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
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
      var var3: Bundle = this.getIntent().getExtras();
      if (var3 != null) {
         var var1: java.lang.String = var3.getString("fromPluginPkgName");
         if (var1 == null) {
            var1 = "";
         } else {
            Intrinsics.f(var1, "getString(\"fromPluginPkgName\")?:\"\"");
         }

         this.fromPluginPkgName = var1;
         var1 = var3.getString("destPluginPkgName");
         if (var1 == null) {
            var1 = "";
         } else {
            Intrinsics.f(var1, "getString(\"destPluginPkgName\")?:\"\"");
         }

         this.destPluginPkgName = var1;
         var1 = var3.getString("pluginClassPath");
         if (var1 == null) {
            var1 = "";
         } else {
            Intrinsics.f(var1, "getString(\"pluginClassPath\")?:\"\"");
         }

         this.pluginClassPath = var1;
         this.pluginDelay = var3.getBoolean("pluginDelay", false);
         var var7: Bundle = var3.getBundle("pluginBundle");
         var3.putString("fromPackage", null);
         this.pluginBundle = var7;

         try {
            System.gc();
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }
   }

   public open fun initData() {
      if (this.destPluginPkgName != null) {
         if (!TextUtils.isEmpty(this.destPluginPkgName)) {
            if (this.pluginClassPath == null) {
               Intrinsics.x("pluginClassPath");
               throw null;
            }

            if (!TextUtils.isEmpty(this.pluginClassPath)) {
               if (this.pluginDelay) {
                  var var2: BaseLoadingDialog = new BaseLoadingDialog(this);
                  this.loadingDialog = var2;
                  if (var2 != null) {
                     var var4: java.lang.String = this.getString(string.loading);
                     Intrinsics.f(var4, "getString(R.string.loading)");
                     BaseLoadingDialog.show$default(var2, var4, false, 2, null);
                  }
               }

               (this.getBinding() as ActivityPluginLoadBinding).rlParent.postDelayed(new com.tope365.readapp.plugin.utils.a(this), 100L);
               return;
            }
         }

         UIExtsKt.globalToast$default("plugin jump no invalid params,please check", 0, 2, null);
         this.finish();
      } else {
         Intrinsics.x("destPluginPkgName");
         throw null;
      }
   }

   public open fun initObserve() {
      LDBus.INSTANCE.multiObservers(this, "plugin_action_jump_finished", new Function1<Object, Unit>(this) {
         final PluginLoadActivity this$0;

         public final void invoke(@NotNull Object var1) {
         }
      });
      var var3: BroadcastReceiver = this.mFinishReceiver;
      var var1: IntentFilter = new IntentFilter();
      var1.addAction("plugin_action_jump_finished");
      this.registerReceiver(var3, var1);
   }

   public open fun initView() {
      (this.getBinding() as ActivityPluginLoadBinding).rlParent.setBackgroundResource(drawable.bg_plugin_load_page);
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun onBackPressed() {
      super.onBackPressed();
      this.setRequestedOrientation(1);
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      var var4: java.lang.String = this.getIntent().getStringExtra("fromPackage");
      var var2: Boolean;
      if (var4 != null && !StringsKt.x(var4)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         L.d("通知宿主 下一个页面打开了，可以关闭自身了");
         LDBus.INSTANCE.sendSpecial("plugin_action_jump_finished", "");
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("通知 ");
         var3.append(var4);
         var3.append(" 下一个页面打开了，可以关闭自身了");
         L.d(var3.toString());
         LDBus.INSTANCE.sendSpecial("plugin_action_jump_finished", "");
      }

      super.onCreate(var1);
   }

   protected open fun onDestroy() {
      super.onDestroy();

      var var10000: Exception;
      label53: {
         var var2: BaseLoadingDialog;
         try {
            var2 = this.loadingDialog;
         } catch (Exception var7) {
            var10000 = var7;
            break label53;
         }

         var var1: Boolean;
         label44: {
            var1 = true;
            if (var2 != null) {
               try {
                  if (var2.isShowing()) {
                     break label44;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  break label53;
               }
            }

            var1 = false;
         }

         if (var1) {
            try {
               var2 = this.loadingDialog;
            } catch (Exception var5) {
               var10000 = var5;
               break label53;
            }

            if (var2 != null) {
               try {
                  var2.dismiss();
               } catch (Exception var4) {
                  var10000 = var4;
                  break label53;
               }
            }
         }

         try {
            this.unregisterReceiver(this.mFinishReceiver);
            return;
         } catch (Exception var3) {
            var10000 = var3;
         }
      }

      var10000.printStackTrace();
   }

   protected open fun onResume() {
      super.onResume();
      this.isInitOk = true;
   }
}
