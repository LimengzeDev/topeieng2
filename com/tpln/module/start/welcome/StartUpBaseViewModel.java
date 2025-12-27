package com.tpln.module.start.welcome

import com.readapp.bean.LoginModel
import com.readapp.bean.VersionUpdateEntity
import com.tope365.readapp.logincomponent.model.bean.ResourceZipEntity
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class StartUpBaseViewModel(repository: StartUpBaseRepository) : BaseViewModel {
   public final val repository: StartUpBaseRepository

   fun StartUpBaseViewModel() {
      this(null, 1, null);
   }

   init {
      Intrinsics.g(var1, "repository");
      super();
      this.repository = var1;
   }

   public fun getDeskVersionAppVersion(callback: (VersionUpdateEntity?) -> Unit) {
      Intrinsics.g(var1, "callback");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<VersionUpdateEntity, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Function1 = (Function1)IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var1 = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var var6: StartUpBaseRepository = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getDeskTopAppVersion(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<VersionUpdateEntity>, Unit>(this.$callback) {
                  final Function1<VersionUpdateEntity, Unit> $callback;

                  public final void invoke(@NotNull Result.Success<VersionUpdateEntity> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<VersionUpdateEntity>, Unit>(this.$callback) {
                  final Function1<VersionUpdateEntity, Unit> $callback;

                  public final void invoke(@NotNull Result.Error<VersionUpdateEntity> var1) {
                  }
               };
               if (var9 is Result.NoData) {
                  var var7: Result.NoData = var9 as Result.NoData;
                  (var9 as Result.NoData).setDrawable(null);
                  var7.setText(null);
               }

               var var3: Boolean = var9 is Result.Success;
               if (var9 is Result.Success) {
                  (var9 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var9);
               if (var3) {
                  var var10: Result.Success = var9 as Result.Success;
                  (var9 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var9);
               } else if (var9 is Result.Error) {
                  var12.invoke(var9);
               } else if (var9 is Result.NoNet) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 11, null
      );
   }

   public fun getEngineStatus(callback: (Long?) -> Unit) {
      Intrinsics.g(var1, "callback");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<java.lang.Long, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Any = IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var6: RequestBody = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var1 = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (StartUpBaseRepository)var1.getEngineStatus(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Integer>, Unit>(this.$callback) {
                  final Function1<java.lang.Long, Unit> $callback;

                  public final void invoke(@NotNull Result.Success<Integer> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<Integer>, Unit>(this.$callback) {
                  final Function1<java.lang.Long, Unit> $callback;

                  public final void invoke(@NotNull Result.Error<Integer> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var7: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var7.setText(null);
               }

               var var3: Boolean = var5 is Result.Success;
               if (var5 is Result.Success) {
                  (var5 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var5);
               if (var3) {
                  var var10: Result.Success = var5 as Result.Success;
                  (var5 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var9.invoke(var5);
               } else if (var5 is Result.Error) {
                  var12.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 11, null
      );
   }

   public fun getUserInfo(versionType: String?, callback: (LoginModel?) -> Unit) {
      Intrinsics.g(var2, "callback");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("versionType", java.lang.String.valueOf(var1))},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function1<LoginModel, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Function1 = (Function1)IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var1 = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var var6: StartUpBaseRepository = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getUserInfo(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<LoginModel>, Unit>(this.$callback) {
                  final Function1<LoginModel, Unit> $callback;

                  {
                     super(1);
                     this.$callback = var1;
                  }

                  public final void invoke(@NotNull Result.Success<LoginModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$callback.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<LoginModel>, Unit>(this.$callback) {
                  final Function1<LoginModel, Unit> $callback;

                  {
                     super(1);
                     this.$callback = var1;
                  }

                  public final void invoke(@NotNull Result.Error<LoginModel> var1) {
                     Intrinsics.g(var1, "it");
                     var var2: java.lang.String = var1.getMessage();
                     if (var2 != null) {
                        UIExtsKt.globalToast$default(var2, 0, 2, null);
                     }

                     this.$callback.invoke(null);
                  }
               };
               if (var9 is Result.NoData) {
                  var var12: Result.NoData = var9 as Result.NoData;
                  (var9 as Result.NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var9 is Result.Success;
               if (var9 is Result.Success) {
                  (var9 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var9);
               if (var3) {
                  var var10: Result.Success = var9 as Result.Success;
                  (var9 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var9);
               } else if (var9 is Result.Error) {
                  var7.invoke(var9);
               } else if (var9 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         3,
         null
      );
   }

   public fun getZipUrl(callback: (ResourceZipEntity?) -> Unit) {
      Intrinsics.g(var1, "callback");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("zipVersion", "2")},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<ResourceZipEntity, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Function1 = (Function1)IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var6: RequestBody = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var1 = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (StartUpBaseRepository)var1.getZipUrl(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<ResourceZipEntity>, Unit>(this.$callback) {
                  final Function1<ResourceZipEntity, Unit> $callback;

                  {
                     super(1);
                     this.$callback = var1;
                  }

                  public final void invoke(@NotNull Result.Success<ResourceZipEntity> var1) {
                     Intrinsics.g(var1, "it");
                     this.$callback.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<ResourceZipEntity>, Unit>(this.$callback) {
                  final Function1<ResourceZipEntity, Unit> $callback;

                  {
                     super(1);
                     this.$callback = var1;
                  }

                  public final void invoke(@NotNull Result.Error<ResourceZipEntity> var1) {
                     Intrinsics.g(var1, "it");
                     this.$callback.invoke(null);
                  }
               };
               if (var9 is Result.NoData) {
                  var var12: Result.NoData = var9 as Result.NoData;
                  (var9 as Result.NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var9 is Result.Success;
               if (var9 is Result.Success) {
                  (var9 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var9);
               if (var3) {
                  var var10: Result.Success = var9 as Result.Success;
                  (var9 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var9);
               } else if (var9 is Result.Error) {
                  var7.invoke(var9);
               } else if (var9 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun renewNoSign(callback: (Boolean) -> Unit) {
      Intrinsics.g(var1, "callback");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("studentId", TPSKV.INSTANCE.getStudentId())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<java.lang.Boolean, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Any = IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var1 = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var var6: StartUpBaseRepository = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.renewNoSign(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$callback) {
                  final Function1<java.lang.Boolean, Unit> $callback;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<Object>, Unit>(this.$callback) {
                  final Function1<java.lang.Boolean, Unit> $callback;

                  public final void invoke(@NotNull Result.Error<Object> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var7: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var7.setText(null);
               }

               var var3: Boolean = var5 is Result.Success;
               if (var5 is Result.Success) {
                  (var5 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var5);
               if (var3) {
                  var var10: Result.Success = var5 as Result.Success;
                  (var5 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var9.invoke(var5);
               } else if (var5 is Result.Error) {
                  var12.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun sendPaymentUpdate(sendPaymentId: String?, callback: (Boolean) -> Unit) {
      Intrinsics.g(var2, "callback");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("sendPaymentId", java.lang.String.valueOf(var1)), TuplesKt.a("isOpened", "1")},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function1<java.lang.Boolean, Unit> $callback;
            Object L$0;
            int label;
            final StartUpBaseViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callback = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callback, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Function1 = (Function1)IntrinsicsKt.d();
               var var4: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var var6: RequestBody = this.L$0 as RequestBody;
                  var4 = this.this$0;
                  var1 = this.this$0.getRepository();
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (StartUpBaseRepository)var1.sendPaymentUpdate(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<Object>, Unit>(this.$callback) {
                  final Function1<java.lang.Boolean, Unit> $callback;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<Object>, Unit>(this.$callback) {
                  final Function1<java.lang.Boolean, Unit> $callback;

                  public final void invoke(@NotNull Result.Error<Object> var1) {
                  }
               };
               if (var9 is Result.NoData) {
                  var var7: Result.NoData = var9 as Result.NoData;
                  (var9 as Result.NoData).setDrawable(null);
                  var7.setText(null);
               }

               var var3: Boolean = var9 is Result.Success;
               if (var9 is Result.Success) {
                  (var9 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var9);
               if (var3) {
                  var var10: Result.Success = var9 as Result.Success;
                  (var9 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var9);
               } else if (var9 is Result.Error) {
                  var12.invoke(var9);
               } else if (var9 is Result.NoNet) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }
}
