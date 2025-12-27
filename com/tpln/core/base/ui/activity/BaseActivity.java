package com.tpln.core.base.ui.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwnerKt
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.Lifecycle.State
import androidx.viewbinding.ViewBinding
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.R
import com.tpln.core.exts.ActivityKt
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.router.provider.IEyeProtectionProvider
import com.tpln.core.router.provider.IMultiAppProvider
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppInstallUtilsKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.L
import com.tpln.core.utils.multilanguage.LanguageUtilKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

abstract class BaseActivity<T extends ViewDataBinding> : AppCompatActivity {
   public open val binding: Any by ActivityKt.bind(this)
      public open get() {
         return (T)this.binding$delegate.getValue();
      }

   private final var durationTime: Long
   public final var hasAnim: Boolean
      internal set
   private final var isMUnbindService: Boolean
   private final var lazyResume: Boolean
   protected final val mEyeProtectionProvider: IEyeProtectionProvider? by LazyKt.b(<unrepresentable>.INSTANCE)
      protected final get() {
         return this.mEyeProtectionProvider$delegate.getValue() as IEyeProtectionProvider;
      }

   protected final val mHandler: Handler = new Handler(this, Looper.getMainLooper()) {
      final BaseActivity<T> this$0;

      {
         super(var2);
         this.this$0 = var1;
      }

      public void handleMessage(@NotNull Message var1) {
         Intrinsics.g(var1, "msg");
         super.handleMessage(var1);
         if (var1.what == -1234) {
            BaseActivity.access$sendKeepOnMessage(this.this$0, var1);
         } else {
            this.this$0.handlerMessage(var1);
         }
      }
   }
   private final var normalFlag: Int
   public final var rootBinding: ViewBinding?
      internal set

   private fun keepScreenOn() {
      if (this.isKeepScreenOn()) {
         var var2: Handler = this.mHandler;
         var var1: Message = Message.obtain();
         var1.what = -1234;
         var1.obj = java.lang.Boolean.TRUE;
         var2.sendMessage(var1);
      }
   }

   private fun keepScreenOnOrOff(isKeepOn: Boolean) {
      if (var1) {
         this.getWindow().addFlags(128);
      } else {
         this.getWindow().clearFlags(128);
      }
   }

   private fun sendKeepOnMessage(msg: Message) {
      if (this.isKeepScreenOn()) {
         if (Intrinsics.b(var1.obj, java.lang.Boolean.TRUE)) {
            this.keepScreenOnOrOff(true);
         } else {
            this.keepScreenOnOrOff(false);
         }

         var var3: Handler = this.mHandler;
         var var2: Message = Message.obtain();
         var2.what = -1234;
         var2.obj = java.lang.Boolean.FALSE;
         var3.sendMessageDelayed(var2, this.keepScreenOnSpaceTime());
      }
   }

   private fun showProtection() {
      var var1: IEyeProtectionProvider = this.getMEyeProtectionProvider();
      if (var1 != null) {
         var1.show(this.isShowProtection(), this.getClass().getSimpleName());
      }
   }

   protected open fun attachBaseContext(newBase: Context?) {
      if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
         super.attachBaseContext(var1);
      } else {
         super.attachBaseContext(LanguageUtilKt.attachLanguageContext(var1));
      }
   }

   public abstract fun bindAction() {
   }

   protected fun bindService() {
      if (!AppManagerKt.isInternationChannel()) {
         this.isMUnbindService = false;
         var var1: IEyeProtectionProvider = this.getMEyeProtectionProvider();
         if (var1 != null) {
            var1.bindService(this, new ConnectionCallback(this) {
               final BaseActivity<T> this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onConnection() {
                  L.d("onConnection");
                  BaseActivity.access$showProtection(this.this$0);
               }

               @Override
               public void onDisConnection() {
                  if (!BaseActivity.access$isMUnbindService$p(this.this$0)) {
                     this.this$0.bindService();
                  }
               }
            });
         }
      }
   }

   public open fun exec(function: () -> Unit) {
      Intrinsics.g(var1, "function");
      BuildersKt.d(
         LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, null) {
            final Function0<Unit> $function;
            int label;

            {
               super(2, var2);
               this.$function = var1;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$function, var2);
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
                  this.$function.invoke();
                  return Unit.a;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }, 2, null
      );
   }

   public open fun finish() {
      super.finish();
      if (this.hasAnim) {
         this.overridePendingTransition(R.anim.in_from_left, R.anim.out_to_right);
      }
   }

   protected fun getDurationTime(): Long {
      return DateUtil.INSTANCE.systemCurrentTime() - this.durationTime;
   }

   @LayoutRes
   public abstract fun getLayoutId(): Int {
   }

   protected fun <ROOT> getRootBinding(): ROOT {
      return (ROOT)this.rootBinding;
   }

   public open fun getStatusColor(): Int? {
      return null;
   }

   public open fun handlerMessage(msg: Message) {
      Intrinsics.g(var1, "msg");
   }

   public open fun initArgus() {
      this.hasAnim = this.getIntent().getBooleanExtra("hasAnim", false);
   }

   public abstract fun initData() {
   }

   public abstract fun initObserve() {
   }

   public abstract fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return false;
   }

   public open fun isShowProtection(): Boolean {
      return false;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 90000L;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      var var2: java.lang.Boolean = java.lang.Boolean.TRUE;
      var var3: Int = this.getStatusColor();
      if (var3 != null) {
         ActivityKt.setStatusBarColor(this, var3.intValue());
      }

      if (var1 != null) {
         if (Intrinsics.b(AppManagerKt.isPlugin(), var2)) {
            super.onCreate(null);
            TPSKV.INSTANCE.setSystemRecycleType("1");
            this.finish();
         } else {
            super.onCreate(var1);
            TPSKV.INSTANCE.setSystemRecycleType("2");
            if (this.normalFlag == 0) {
               if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", this)) {
                  ARouter.getInstance().build("/logincomponent/login").addFlags(268468224).navigation();
                  this.finish();
               } else {
                  var var4: IMultiAppProvider = ARouter.getInstance().navigation(IMultiAppProvider.class) as IMultiAppProvider;
                  if (var4 != null) {
                     var4.logout();
                  }
               }
            }
         }
      } else {
         super.onCreate(null);
      }

      this.normalFlag = 1;
      this.initArgus();
      this.getBinding().setLifecycleOwner(this);
      this.bindAction();
      this.initObserve();
      LifecycleOwnerKt.getLifecycleScope(this).launchWhenCreated(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         int label;
         final BaseActivity<T> this$0;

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
               this.this$0.initData();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      });
      if (Intrinsics.b(AppManagerKt.isPlugin(), var2)) {
         var var5: Lifecycle = this.getLifecycle();
         Intrinsics.f(var5, "lifecycle");
         if (var5 is LifecycleRegistry) {
            (var5 as LifecycleRegistry).setCurrentState(State.CREATED);
         }
      }
   }

   protected open fun onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         var var1: Lifecycle = this.getLifecycle();
         Intrinsics.f(var1, "lifecycle");
         if (var1 is LifecycleRegistry) {
            (var1 as LifecycleRegistry).setCurrentState(State.DESTROYED);
         }
      }
   }

   protected open fun onNewIntent(intent: Intent?) {
      super.onNewIntent(var1);
      this.start(var1);
   }

   protected open fun onPause() {
      super.onPause();
      this.sensorsLeave(DateUtil.INSTANCE.systemCurrentTime() - this.durationTime);
   }

   protected open fun onResume() {
      super.onResume();
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         var var1: Lifecycle = this.getLifecycle();
         Intrinsics.f(var1, "lifecycle");
         if (var1 is LifecycleRegistry) {
            (var1 as LifecycleRegistry).setCurrentState(State.RESUMED);
         }
      }

      this.keepScreenOn();
      this.durationTime = DateUtil.INSTANCE.systemCurrentTime();
      this.exec(new Function0<Unit>(this) {
         final BaseActivity<T> this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final void invoke() {
            if (BaseActivity.access$getLazyResume$p(this.this$0)) {
               this.this$0.resumeRemoteData();
            }

            BaseActivity.access$setLazyResume$p(this.this$0, true);
         }
      });
      this.showProtection();
      this.sensorsExposure();
   }

   protected open fun onStart() {
      super.onStart();
      if (Intrinsics.b(AppManagerKt.isPlugin(), java.lang.Boolean.TRUE)) {
         var var1: Lifecycle = this.getLifecycle();
         Intrinsics.f(var1, "lifecycle");
         if (var1 is LifecycleRegistry) {
            (var1 as LifecycleRegistry).setCurrentState(State.STARTED);
         }
      }

      start$default(this, null, 1, null);
   }

   public open fun resumeRemoteData() {
      L.d("resumeRemoteData");
   }

   public open fun sensorsExposure() {
   }

   public open fun sensorsLeave(duration: Long) {
   }

   public open fun setTag(): String {
      var var1: java.lang.String = this.getClass().getSimpleName();
      Intrinsics.f(var1, "this.javaClass.simpleName");
      return var1;
   }

   protected fun showDistanceAlert(isShow: Boolean) {
      var var2: IEyeProtectionProvider = this.getMEyeProtectionProvider();
      if (var2 != null) {
         var2.showDistanceAlert(var1);
      }
   }

   public open fun start(intent: Intent?) {
      L.d("start");
   }

   protected fun unbindService() {
      this.isMUnbindService = true;
      var var1: IEyeProtectionProvider = this.getMEyeProtectionProvider();
      if (var1 != null) {
         var1.unbindService(this);
      }
   }
}
