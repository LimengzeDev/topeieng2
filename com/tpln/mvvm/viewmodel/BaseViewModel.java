package com.tpln.mvvm.viewmodel

import android.annotation.SuppressLint
import android.os.Looper
import androidx.arch.core.executor.ArchTaskExecutor
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelKt
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.network.entity.Result
import java.util.ArrayList
import java.util.Arrays
import java.util.HashMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainCoroutineDispatcher
import kotlinx.coroutines.Job.DefaultImpls
import okhttp3.MediaType
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

abstract class BaseViewModel : ViewModel {
   @JvmStatic
   public BaseViewModel.Companion Companion = new BaseViewModel.Companion(null);
   @JvmStatic
   public java.lang.String STATE_KEY = "state_livedata_key";

   public final var job: Job?
      internal set
   public final val mData: HashMap<String, MutableLiveData<Any>> = new HashMap()

   @JvmStatic
   fun `setLiveData$lambda-0`(var0: BaseViewModel, var1: java.lang.String, var2: Any) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$key");
      Intrinsics.g(var2, "$data");
      var0.mData.put(var1, new MutableLiveData(var2));
   }

   public fun async(
      loadingStr: Int?,
      showLoadingByDialog: Boolean,
      isShowLoading: Boolean,
      params: MutableList<Any>?,
      block: (CoroutineScope, MutableList<RequestBody>, Continuation<Unit>) -> Any?
   ) {
      Intrinsics.g(var5, "block");
      this.job = BuildersKt.d(
         ViewModelKt.getViewModelScope(this),
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, this, var3, var1, var4, var5, null) {
            final Function3<CoroutineScope, java.util.List<RequestBody>, Continuation<? super Unit>, Object> $block;
            final boolean $isShowLoading;
            final Integer $loadingStr;
            final java.util.List<Object> $params;
            final boolean $showLoadingByDialog;
            private Object L$0;
            int label;
            final BaseViewModel this$0;

            {
               super(2, var7);
               this.$showLoadingByDialog = var1;
               this.this$0 = var2;
               this.$isShowLoading = var3;
               this.$loadingStr = var4;
               this.$params = var5;
               this.$block = var6;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(
                  this.$showLoadingByDialog, this.this$0, this.$isShowLoading, this.$loadingStr, this.$params, this.$block, var2
               );
               var3.L$0 = var1;
               return var3;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var4: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var1 = this.L$0 as CoroutineScope;
                  if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                     this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
                     return Unit.a;
                  }

                  if (this.$isShowLoading) {
                     this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
                  }

                  var var5: ArrayList = new ArrayList();
                  if (this.$params != null) {
                     var var6: BaseViewModel = this.this$0;

                     var var7: java.util.List;
                     for (Object var8 : var7) {
                        var5.add(var6.getJsonParams(JsonUtil.INSTANCE.toJson(var8)));
                     }
                  }

                  var var10: Function3 = this.$block;
                  this.label = 1;
                  if (var10.invoke(var1, var5, this) === var4) {
                     return var4;
                  }
               }

               return Unit.a;
            }
         },
         3,
         null
      );
   }

   public inline fun async(noinline block: () -> Unit) {
      Intrinsics.g(var1, "block");
      BuildersKt.d(ViewModelKt.getViewModelScope(this), Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, null) {
         final Function0<Unit> $block;
         int label;

         {
            super(2, var2);
            this.$block = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$block, var2);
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
               this.$block.invoke();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 2, null);
   }

   public fun cancel() {
      if (this.job != null) {
         DefaultImpls.b(this.job, null, 1, null);
      }
   }

   public fun execute(
      loadingStr: Int?,
      showLoadingByDialog: Boolean,
      isShowLoading: Boolean,
      params: Any?,
      block: (CoroutineScope, RequestBody, Continuation<Unit>) -> Any?
   ) {
      Intrinsics.g(var5, "block");
      this.job = BuildersKt.d(
         ViewModelKt.getViewModelScope(this),
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, this, var3, var1, var5, var4, null) {
            final Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object> $block;
            final boolean $isShowLoading;
            final Integer $loadingStr;
            final Object $params;
            final boolean $showLoadingByDialog;
            private Object L$0;
            int label;
            final BaseViewModel this$0;

            {
               super(2, var7);
               this.$showLoadingByDialog = var1;
               this.this$0 = var2;
               this.$isShowLoading = var3;
               this.$loadingStr = var4;
               this.$block = var5;
               this.$params = var6;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(
                  this.$showLoadingByDialog, this.this$0, this.$isShowLoading, this.$loadingStr, this.$block, this.$params, var2
               );
               var3.L$0 = var1;
               return var3;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var4: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var6: CoroutineScope = this.L$0 as CoroutineScope;
                  if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                     this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
                     return Unit.a;
                  }

                  if (this.$isShowLoading) {
                     this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
                  }

                  var1 = this.$block;
                  var var5: RequestBody = this.this$0.getJsonParams(JsonUtil.INSTANCE.toJson(this.$params));
                  this.label = 1;
                  if (var1.invoke(var6, var5, this) === var4) {
                     return var4;
                  }
               }

               return Unit.a;
            }
         },
         3,
         null
      );
   }

   public fun execute(
      loadingStr: Int?,
      showLoadingByDialog: Boolean,
      isShowLoading: Boolean,
      vararg pair: Pair<String, Any>,
      block: (CoroutineScope, RequestBody, Continuation<Unit>) -> Any?
   ) {
      Intrinsics.g(var4, "pair");
      Intrinsics.g(var5, "block");
      this.execute(var1, var2, var3, MapsKt.k(Arrays.copyOf(var4, var4.length)), var5);
   }

   public fun executeAtTime(delay: Long, block: () -> Unit) {
      Intrinsics.g(var3, "block");
      this.job = BuildersKt.d(
         ViewModelKt.getViewModelScope(this), Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var3, null) {
            final Function0<Unit> $block;
            final long $delay;
            int label;

            {
               super(2, var4);
               this.$delay = var1;
               this.$block = var3;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$delay, this.$block, var2);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.b(var1);
                     return Unit.a;
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var3: Long = this.$delay;
                  this.label = 1;
                  if (DelayKt.a(var3, this) === var5) {
                     return var5;
                  }
               }

               var var6: MainCoroutineDispatcher = Dispatchers.c();
               var1 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$block, null) {
                  final Function0<Unit> $block;
                  int label;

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
               };
               this.label = 2;
               return if (BuildersKt.g(var6, var1, this) === var5) var5 else Unit.a;
            }
         }, 2, null
      );
   }

   public fun executeMultiBlock(
      loadingStr: Int?,
      showLoadingByDialog: Boolean,
      isShowLoading: Boolean,
      done: (() -> Unit)?,
      block: MutableList<(Continuation<Result<Any>>) -> Any?>
   ) {
      Intrinsics.g(var5, "block");
      this.job = BuildersKt.d(
         ViewModelKt.getViewModelScope(this),
         null,
         null,
         new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, this, var3, var1, var5, var4, null) {
            final java.util.List<Function1<Continuation<? super Result<? extends Object>>, Object>> $block;
            final Function0<Unit> $done;
            final boolean $isShowLoading;
            final Integer $loadingStr;
            final boolean $showLoadingByDialog;
            private Object L$0;
            int label;
            final BaseViewModel this$0;

            {
               super(2, var7);
               this.$showLoadingByDialog = var1;
               this.this$0 = var2;
               this.$isShowLoading = var3;
               this.$loadingStr = var4;
               this.$block = var5;
               this.$done = var6;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               var var3: Function2 = new <anonymous constructor>(
                  this.$showLoadingByDialog, this.this$0, this.$isShowLoading, this.$loadingStr, this.$block, this.$done, var2
               );
               var3.L$0 = var1;
               return var3;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
               return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var var4: java.util.Iterator = this.L$0 as java.util.Iterator;
                  ResultKt.b(var1);
                  var1 = var4;
               } else {
                  ResultKt.b(var1);
                  var var8: CoroutineScope = this.L$0 as CoroutineScope;
                  if (!NetworkUtilsKt.isNetConnected() && this.$showLoadingByDialog) {
                     this.this$0.setLiveData("state_livedata_key", new Result.NoNet(this.$showLoadingByDialog));
                     return Unit.a;
                  }

                  if (this.$isShowLoading) {
                     this.this$0.setLiveData("state_livedata_key", new Result.Loading(this.$loadingStr, this.$showLoadingByDialog));
                  }

                  var var11: ArrayList = new ArrayList();
                  var var6: java.util.Iterator = this.$block.iterator();

                  while (var6.hasNext()) {
                     var11.add(
                        BuildersKt.b(
                           var8,
                           null,
                           null,
                           new Function2<CoroutineScope, Continuation<? super Result<? extends Object>>, Object>(
                              var6.next() as Function1<? super Continuation<? super Result<? extends Object>>, ? extends Object>, null
                           ) {
                              final Function1<Continuation<? super Result<? extends Object>>, Object> $it;
                              int label;

                              @NotNull
                              public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                                 return null;
                              }

                              @Nullable
                              public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Result<? extends Object>> var2) {
                                 return null;
                              }

                              @Nullable
                              public final Object invokeSuspend(@NotNull Object var1) {
                                 return null;
                              }
                           },
                           3,
                           null
                        )
                     );
                  }

                  var1 = var11.iterator();
               }

               while (var1.hasNext()) {
                  var var12: Deferred = var1.next() as Deferred;
                  this.L$0 = var1;
                  this.label = 1;
                  if (var12.await(this) === var5) {
                     return var5;
                  }
               }

               var var9: BaseViewModel = this.this$0;
               var var13: Result.Success = new Result.Success(null, null, 3, null);
               var13.setDismissLoading(true);
               var9.setLiveData("state_livedata_key", var13);
               if (this.$done != null) {
                  this.$done.invoke();
               }

               return Unit.a;
            }
         },
         3,
         null
      );
   }

   public fun getJsonParams(jsonParams: String): RequestBody {
      Intrinsics.g(var1, "jsonParams");
      return RequestBody.Companion.create(var1, MediaType.Companion.parse("application/json; charset=utf-8"));
   }

   protected open fun onCleared() {
      super.onCleared();
      this.mData.clear();
      CoroutineScopeKt.d(ViewModelKt.getViewModelScope(this), null, 1, null);
   }

   public fun removeLiveData(key: String) {
      Intrinsics.g(var1, "key");
      if (this.mData.get(var1) != null) {
         this.mData.remove(var1);
      }
   }

   @SuppressLint(["RestrictedApi"])
   public fun setLiveData(key: String, data: Any) {
      Intrinsics.g(var1, "key");
      Intrinsics.g(var2, "data");
      if (this.mData.get(var1) != null) {
         if (Looper.getMainLooper().getThread() === Thread.currentThread()) {
            var var3: MutableLiveData = this.mData.get(var1);
            if (var3 != null) {
               var3.setValue(var2);
            }
         } else {
            var var4: MutableLiveData = this.mData.get(var1);
            if (var4 != null) {
               var4.postValue(var2);
            }
         }
      } else if (Looper.getMainLooper().getThread() === Thread.currentThread()) {
         this.mData.put(var1, new MutableLiveData(var2));
      } else {
         ArchTaskExecutor.getInstance().postToMainThread(new a(this, var1, var2));
      }
   }

   companion object Companion private constructor() {
      public const val STATE_KEY: String

   }
}
