package com.tpln.smartpush.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.L
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.NoData
import com.tpln.network.entity.Result.NoNet
import com.tpln.network.entity.Result.Success
import com.tpln.smartpush.R
import com.tpln.smartpush.ui.SmartPushUtilsKt
import com.tpln.smartpush.ui.bean.PushResultBean
import com.tpln.smartpush.ui.repository.PushRepository
import java.lang.reflect.Constructor
import java.util.ArrayList
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class PushViewModel(pushRepository: PushRepository) : BaseViewModel {
   @JvmStatic
   public java.lang.String COUNT_PLUS_ONE = "count_plus_one";
   @JvmStatic
   public PushViewModel.Companion Companion = new PushViewModel.Companion(null);
   @JvmStatic
   public java.lang.String GET_AUDIO_VISUAL_INFO = "get_audio_visual_info";
   @JvmStatic
   public java.lang.String GET_PUSH_RESULT = "get_push_result";

   private final val pushRepository: PushRepository

   fun PushViewModel() {
      this(null, 1, null);
   }

   init {
      Intrinsics.g(var1, "pushRepository");
      super();
      this.pushRepository = var1;
   }

   public fun countPlusOne(studentId: String, module_type: Int, age: Int) {
      Intrinsics.g(var1, "studentId");
      var var4: Int = R.string.data_loading;
      var var5: Pair = TuplesKt.a("studentId", var1);
      var var9: Int = 0;
      var var7: Pair = TuplesKt.a("isPass", 1);
      var var15: Pair = TuplesKt.a("module_type", var2);
      var var8: Pair = TuplesKt.a("time_long", var9);
      var var6: Pair = TuplesKt.a("age", var3);
      var var16: Pair = TuplesKt.a("dataFrom", var9);
      var var13: TPSKV = TPSKV.INSTANCE;
      BaseViewModel.execute$default(
         this,
         var4,
         true,
         false,
         new Pair[]{
            var5,
            var7,
            var15,
            var8,
            var6,
            var16,
            TuplesKt.a("productPower", TPSKV.INSTANCE.getProductType()),
            TuplesKt.a("registerSource", var13.getRegisterSource()),
            TuplesKt.a("userChoiceLanguage", var13.getUserChoiceLanguage()),
            TuplesKt.a("realGradeId", var13.getRealGradeId(var13))
         },
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
            Object L$0;
            int label;
            final PushViewModel this$0;

            {
               super(3, var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, var3);
               var4.L$0 = var2;
               return var4.invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var5: Class<PushResultBean> = PushResultBean::class.java;
               var var6: NoData = (NoData)IntrinsicsKt.d();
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
                  var var7: PushRepository = PushViewModel.access$getPushRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = var7.getPushResult(var1, this);
                  if (var1 === var6) {
                     return var6;
                  }
               }

               var1 = var1 as Result;
               if (var1 as Result is NoData) {
                  var6 = var1 as NoData;
                  (var1 as NoData).setDrawable(null);
                  var6.setText(null);
               }

               var var3: Boolean = var1 is Success;
               if (var1 is Success) {
                  (var1 as Success).setDismissLoading(true);
               }

               var4.setLiveData("state_livedata_key", var1);
               if (var3) {
                  var1 = (var1 as Success).getData();
                  if (var1 != null) {
                     var4.setLiveData("count_plus_one", var1);
                     if (var1 != null) {
                        return Unit.a;
                     }
                  }

                  try {
                     if (Intrinsics.b(var5, java.util.List.class)) {
                        L.d("data 集合 null 创建空数组");
                        var4.setLiveData("count_plus_one", new ArrayList());
                     } else {
                        L.d("data null 反射创建对象");
                        var var13: Constructor = var5.getDeclaredConstructor();
                        var13.setAccessible(true);
                        var1 = var13.newInstance();
                        Intrinsics.f(var1, "declaredConstructor.newInstance()");
                        var4.setLiveData("count_plus_one", var1);
                     }
                  } catch (Exception var8) {
                     L.d("data null 抛异常");
                     var4.setLiveData("state_livedata_key", new Error(null, null, null, -1001L, 7, null));
                     L.e("=============================解析");
                     return Unit.a;
                  }
               } else if (var1 !is Error) {
                  var3 = var1 is NoNet;
               }

               return Unit.a;
            }
         },
         4,
         null
      );
   }

   public fun getPushResult(studentId: String, isPass: Int, module_type: Int, time_long: Long, age: Int, clickJump: Int) {
      Intrinsics.g(var1, "studentId");
      var var8: ArrayList = new ArrayList();
      var8.add(new Pair("studentId", var1));
      var8.add(new Pair("isPass", var2));
      var8.add(new Pair("module_type", var3));
      var8.add(new Pair("time_long", var4));
      var8.add(new Pair("age", var6));
      var var9: TPSKV = TPSKV.INSTANCE;
      if (SmartPushUtilsKt.getClickedJump(TPSKV.INSTANCE)) {
         SmartPushUtilsKt.setClickedJump(var9, false);
         var8.add(new Pair("dataFrom", 1));
         if (var7 > 0) {
            var8.add(new Pair("clickJump", var7));
         }
      } else {
         var8.add(new Pair("dataFrom", 0));
      }

      var8.add(new Pair("productPower", var9.getProductType()));
      var8.add(new Pair("registerSource", var9.getRegisterSource()));
      var8.add(new Pair("userChoiceLanguage", var9.getUserChoiceLanguage()));
      var8.add(new Pair("realGradeId", var9.getRealGradeId(var9)));
      var2 = R.string.data_loading;
      var var10: Array<Any> = var8.toArray(new Pair[0]);
      Intrinsics.e(var10, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      BaseViewModel.execute$default(
         this,
         var2,
         true,
         false,
         Arrays.copyOf(var10 as Pair[], (var10 as Pair[]).length),
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
            Object L$0;
            int label;
            final PushViewModel this$0;

            {
               super(3, var2);
               this.this$0 = var1;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, var3);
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
                  var var6: PushRepository = PushViewModel.access$getPushRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getPushResult(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Success<PushResultBean>, Unit>(this.this$0) {
                  final PushViewModel this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull Success<PushResultBean> var1) {
                     Intrinsics.g(var1, "it");
                     this.this$0.setLiveData("get_push_result", var1);
                  }
               };
               var var7: Function1 = new Function1<Error<PushResultBean>, Unit>(this.this$0) {
                  final PushViewModel this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull Error<PushResultBean> var1) {
                     Intrinsics.g(var1, "it");
                     this.this$0.setLiveData("get_push_result", var1);
                  }
               };
               if (var5 is NoData) {
                  var var12: NoData = var5 as NoData;
                  (var5 as NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var5 is Success;
               if (var5 is Success) {
                  (var5 as Success).setDismissLoading(true);
               }

               var4.setLiveData("state_livedata_key", var5);
               if (var3) {
                  var var10: Success = var5 as Success;
                  (var5 as Success).getData();
                  var10.setDismissLoading(true);
                  var9.invoke(var5);
               } else if (var5 is Error) {
                  var7.invoke(var5);
               } else if (var5 is NoNet) {
                  var7.invoke(new Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         4,
         null
      );
   }

   public fun getPushResultCache(): LiveData<Result<PushResultBean>> {
      if (this.getMData().get("get_push_result") != null) {
         this.getMData().remove("get_push_result");
      }

      var var1: MutableLiveData = new MutableLiveData();
      this.getMData().put("get_push_result", var1);
      return var1;
   }

   public fun getRecommendAVInfoCache(): LiveData<Result<Int>> {
      if (this.getMData().get("get_audio_visual_info") != null) {
         this.getMData().remove("get_audio_visual_info");
      }

      var var1: MutableLiveData = new MutableLiveData();
      this.getMData().put("get_audio_visual_info", var1);
      return var1;
   }

   public fun getRecommendAudioVisualInfo(studentId: Long) {
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final long $studentId;
            Object L$0;
            int label;
            final PushViewModel this$0;

            {
               super(3, var4);
               this.this$0 = var1;
               this.$studentId = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               return (new <anonymous constructor>(this.this$0, this.$studentId, var3)).invokeSuspend(Unit.a);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object var1) {
               var var7: Function1 = (Function1)IntrinsicsKt.d();
               var var6: Any;
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = this.L$0 as BaseViewModel;
                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  var6 = this.this$0;
                  var1 = PushViewModel.access$getPushRepository$p(this.this$0);
                  var var4: Long = this.$studentId;
                  this.L$0 = var6;
                  this.label = 1;
                  var1 = (PushRepository)var1.getRecommendAudioVisualInfo(var4, this);
                  if (var1 === var7) {
                     return var7;
                  }
               }

               var var11: Result = var1 as Result;
               var7 = new Function1<Success<Integer>, Unit>(this.this$0) {
                  final PushViewModel this$0;

                  public final void invoke(@NotNull Success<Integer> var1) {
                  }
               };
               var var8: Function1 = new Function1<Error<Integer>, Unit>(this.this$0) {
                  final PushViewModel this$0;

                  public final void invoke(@NotNull Error<Integer> var1) {
                  }
               };
               if (var11 is NoData) {
                  var var9: NoData = var11 as NoData;
                  (var11 as NoData).setDrawable(null);
                  var9.setText(null);
               }

               var var3: Boolean = var11 is Success;
               if (var11 is Success) {
                  (var11 as Success).setDismissLoading(true);
               }

               var6.setLiveData("state_livedata_key", var11);
               if (var3) {
                  var var12: Success = var11 as Success;
                  (var11 as Success).getData();
                  var12.setDismissLoading(true);
                  var7.invoke(var11);
               } else if (var11 is Error) {
                  var8.invoke(var11);
               } else if (var11 is NoNet) {
                  var8.invoke(new Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 9, null
      );
   }

   companion object Companion private constructor() {
      public const val COUNT_PLUS_ONE: String
      public const val GET_AUDIO_VISUAL_INFO: String
      public const val GET_PUSH_RESULT: String

   }
}
