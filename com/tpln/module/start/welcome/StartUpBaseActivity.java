package com.tpln.module.start.welcome

import android.content.Intent
import android.os.Bundle
import android.os.Build.VERSION
import android.text.TextUtils
import android.view.KeyEvent
import android.view.View
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.LifecycleOwnerKt
import androidx.lifecycle.ViewModelLazy
import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelProvider.Factory
import com.readapp.basecommon.commonutils.AppStatusUtil
import com.readapp.basecommon.commonutils.Utils
import com.readapp.bean.LoginModel
import com.tencent.bugly.crashreport.CrashReport
import com.tope365.readapp.logincomponent.ui.activity.AppBridgeActivity
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.exts.ActivityKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.module.login.LoginUtilsKt
import com.tpln.module.start.utils.AppInteractWithSystemUtils
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.anim
import com.tpln.refactor.R.string
import com.tpln.view.theme.ThemeResourceManager
import java.util.LinkedHashMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Reflection
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.FlowKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

abstract class StartUpBaseActivity<T extends ViewDataBinding> : UiStateActivity<T> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var first: Boolean
      internal set
   protected final val mRequestCode: Int
   private final val mViewModel: StartUpBaseViewModel
      private final get() {
         return this.mViewModel$delegate.getValue() as StartUpBaseViewModel;
      }


   open fun StartUpBaseActivity() {
      this._$_findViewCache = new LinkedHashMap<>();
      super();
      this.mRequestCode = 153;
      this.mViewModel$delegate = new ViewModelLazy(Reflection.b(StartUpBaseViewModel.class), new Function0<ViewModelStore>(this) {
         final ComponentActivity $this_viewModels;

         {
            super(0);
            this.$this_viewModels = var1;
         }

         @NotNull
         public final ViewModelStore invoke() {
            var var1: ViewModelStore = this.$this_viewModels.getViewModelStore();
            Intrinsics.f(var1, "viewModelStore");
            return var1;
         }
      }, new Function0<Factory>(this) {
         final ComponentActivity $this_viewModels;

         {
            super(0);
            this.$this_viewModels = var1;
         }

         @NotNull
         public final Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.first = true;
   }

   private fun getAppTheme() {
      if (!AppManagerKt.isI5Pad()) {
         ThemeResourceManager.INSTANCE.open(false);
         BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
            int label;
            final StartUpBaseActivity<T> this$0;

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
                  LoginUtilsKt.initShareAppInfo(this.this$0);
                  return Unit.a;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }, 3, null);
      } else {
         TPSKV.INSTANCE.setToken("");
         var var1: ThemeResourceManager = ThemeResourceManager.INSTANCE;
         ThemeResourceManager.INSTANCE.open(true);
         var var2: StringBuilder = new StringBuilder();
         var2.append(var1.getThemeResourceZipPath());
         var2.append("theme_resource.zip");
         var1.initThemeResource(
            var2.toString(),
            false,
            new Function0<Unit>(this) {
               final StartUpBaseActivity<T> this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final void invoke() {
                  L.e("开始下载主题资源");
                  BuildersKt.d(
                     LifecycleOwnerKt.getLifecycleScope(this.this$0),
                     Dispatchers.c(),
                     null,
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                        int label;
                        final StartUpBaseActivity<T> this$0;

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
                              this.this$0.showLoading(Boxing.b(string.download_downloading), true);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     },
                     2,
                     null
                  );
               }
            },
            new Function2<java.lang.Boolean, java.lang.String, Unit>(this) {
               final StartUpBaseActivity<T> this$0;

               {
                  super(2);
                  this.this$0 = var1;
               }

               public final void invoke(boolean var1, @NotNull java.lang.String var2) {
                  Intrinsics.g(var2, "msg");
                  var var3: StringBuilder = new StringBuilder();
                  var3.append("下载主题资源结果：");
                  var3.append(var1);
                  var3.append(' ');
                  var3.append(var2);
                  L.e(var3.toString());
                  if (!this.this$0.isFinishing() && !this.this$0.isDestroyed()) {
                     BuildersKt.d(
                        LifecycleOwnerKt.getLifecycleScope(this.this$0),
                        Dispatchers.c(),
                        null,
                        new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                           int label;
                           final StartUpBaseActivity<T> this$0;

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
                                 this.this$0.dismissLoading();
                                 return Unit.a;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        },
                        2,
                        null
                     );
                     BuildersKt.d(
                        LifecycleOwnerKt.getLifecycleScope(this.this$0),
                        null,
                        null,
                        new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                           int label;
                           final StartUpBaseActivity<T> this$0;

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
                                 LoginUtilsKt.initShareAppInfo(this.this$0);
                                 return Unit.a;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        },
                        3,
                        null
                     );
                  }
               }
            },
            new Function1<Integer, Unit>(this) {
               final StartUpBaseActivity<T> this$0;

               {
                  super(1);
                  this.this$0 = var1;
               }

               public final void invoke(int var1) {
                  BuildersKt.d(
                     LifecycleOwnerKt.getLifecycleScope(this.this$0),
                     Dispatchers.c(),
                     null,
                     new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                        int label;
                        final StartUpBaseActivity<T> this$0;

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
                              this.this$0.showLoading(Boxing.b(string.download_downloading), true);
                              return Unit.a;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     },
                     2,
                     null
                  );
               }
            }
         );
      }
   }

   private fun noPermission(): Boolean {
      var var1: Boolean;
      if (ContextCompat.checkSelfPermission(this, "android.permission.READ_EXTERNAL_STORAGE") == 0
         && ContextCompat.checkSelfPermission(this, "android.permission.READ_PHONE_STATE") == 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private suspend fun openFunction() {
      var var2: Any = FlowKt.c(new Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object>(null) {
         private Object L$0;
         int label;

         {
            super(2, var1);
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull FlowCollector<? super Integer> var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var4: Any = IntrinsicsKt.d();
            if (this.label != 0) {
               if (this.label != 1) {
                  if (this.label != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.b(var1);
                  return Unit.a;
               }

               var var3: FlowCollector = this.L$0 as FlowCollector;
               ResultKt.b(var1);
               var1 = var3;
            } else {
               ResultKt.b(var1);
               var1 = this.L$0 as FlowCollector;
               this.L$0 = this.L$0 as FlowCollector;
               this.label = 1;
               if (DelayKt.a(1500L, this) === var4) {
                  return var4;
               }
            }

            var var6: Int = Boxing.b(1);
            this.L$0 = null;
            this.label = 2;
            return if (var1.emit(var6, this) === var4) var4 else Unit.a;
         }
      }).collect(new FlowCollector(this) {
         final StartUpBaseActivity<T> this$0;

         {
            this.this$0 = var1;
         }

         @Nullable
         public final Object emit(int var1, @NotNull Continuation<? super Unit> var2) {
            L.e("welcome 启动 倒计时执行");
            if (StartUpBaseActivity.access$noPermission(this.this$0)) {
               StartUpBaseActivity.requestPermissions$default(this.this$0, null, 1, null);
            } else {
               this.this$0.checkPermissionToLogin(false);
            }

            return Unit.a;
         }
      }, var1);
      return if (var2 === IntrinsicsKt.d()) var2 else Unit.a;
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

   public override fun bindVm(): BaseViewModel {
      return this.getMViewModel();
   }

   public fun checkPermissionToLogin(needCheck: Boolean) {
      if (var1 && this.noPermission()) {
         this.startActivity(new Intent(this, AppBridgeActivity::class.java));
         this.overridePendingTransition(anim.anim_enter, anim.anim_exit);
         this.finish();
      } else {
         this.getAppTheme();
      }
   }

   public open fun initArgus() {
      super.initArgus();
      AppStatusUtil.getInstance().markOpenApp();
      new AppInteractWithSystemUtils().initMdmConfig();
      var var1: TPSKV = TPSKV.INSTANCE;
      if (!TextUtils.isEmpty(TPSKV.INSTANCE.getStudentId())) {
         CrashReport.setUserId(Utils.getApp(), var1.getStudentId());
      }
   }

   public open fun initData() {
   }

   public open fun initObserve() {
      LDBus.INSTANCE.observer("close_dialog_window", new Function1<Object, Unit>(this) {
         final StartUpBaseActivity<T> this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            this.this$0.finish();
         }
      });
   }

   public open fun initView() {
      ActivityKt.setFullScreen(this);
      AppManagerKt.isDesktopInstalled();
   }

   @Deprecated(message = "Deprecated in Java")
   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
      super.onActivityResult(var1, var2, var3);
      if (var1 != 1001) {
         if (var1 == 1002 && var3 != null) {
            var var5: TPSKV = TPSKV.INSTANCE;
            var var4: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
            if (var4 != null) {
               var4.setLoginAnswerStatus(3);
            }

            TPSKVExtKt.setUserInfo(var5, var4);
            if (var4 != null) {
               LoginUtilsKt.thenLogin(this, var4);
            }
         }
      } else {
         label29: {
            if (var3 != null) {
               var var6: Bundle = var3.getExtras();
               if (var6 != null) {
                  var7 = var6.getParcelable("login_model_key");
                  break label29;
               }
            }

            var7 = null;
         }

         var var8: LoginModel = var7 as LoginModel;
         if (var7 as LoginModel != null) {
            LoginUtilsKt.thenLogin(this, var8);
         }
      }
   }

   protected open fun onDestroy() {
      super.onDestroy();
      LDBus.INSTANCE.remove("close_dialog_window");
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      Intrinsics.g(var2, "event");
      var var3: Boolean;
      if (var1 == 4 && var2.getAction() == 0) {
         var3 = true;
      } else {
         var3 = super.onKeyDown(var1, var2);
      }

      return var3;
   }

   protected open fun onResume() {
      super.onResume();
      if (this.first) {
         BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
            int label;
            final StartUpBaseActivity<T> this$0;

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
               var var3: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var1 = this.this$0;
                  this.label = 1;
                  if (StartUpBaseActivity.access$openFunction(var1, this) === var3) {
                     return var3;
                  }
               }

               return Unit.a;
            }
         }, 3, null);
         this.first = false;
      }
   }

   public open fun requestPermissions(permissions: Array<out String>?) {
      var var2: Array<java.lang.String> = var1;
      if (var1 == null) {
         if (VERSION.SDK_INT >= 30) {
            var2 = new java.lang.String[]{
               "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.MANAGE_EXTERNAL_STORAGE"
            };
         } else {
            var2 = new java.lang.String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
         }
      }

      ActivityCompat.requestPermissions(this, var2, this.mRequestCode);
   }
}
