package com.tpln.smartpush.ui.repository

import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.BaseModelKt
import com.tpln.network.entity.Result
import com.tpln.smartpush.ui.api.SmartPushService
import com.tpln.smartpush.ui.base.SmartPushBaseRepository
import com.tpln.smartpush.ui.bean.PushResultBean
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class PushRepository : SmartPushBaseRepository(SmartPushService::class.java) {
   public suspend fun getPushResult(requestBody: RequestBody): Result<PushResultBean> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends PushResultBean>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final PushRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$requestBody = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$requestBody, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<PushResultBean>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            label51: {
               var var4: Any;
               label52: {
                  var4 = IntrinsicsKt.d();
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label == 2) {
                           break label51;
                        }

                        if (this.label != 3) {
                           if (this.label != 4) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                           break label51;
                        }

                        ResultKt.b(var1);
                        break label52;
                     }

                     ResultKt.b(var1);
                  } else {
                     ResultKt.b(var1);
                     if (!AppManagerKt.isIEnglish()) {
                        var1 = this.this$0.getApi() as SmartPushService;
                        var var11: RequestBody = this.$requestBody;
                        this.label = 3;
                        var11 = (RequestBody)var1.getPushResult(var11, this);
                        var1 = var11;
                        if (var11 === var4) {
                           return var4;
                        }
                        break label52;
                     }

                     var1 = this.this$0.getApi() as SmartPushService;
                     var var3: RequestBody = this.$requestBody;
                     this.label = 1;
                     var3 = (RequestBody)var1.getPushResultNew(var3, this);
                     var1 = var3;
                     if (var3 === var4) {
                        return var4;
                     }
                  }

                  var var6: BaseModel = var1 as BaseModel;
                  this.label = 2;
                  var var10: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
                  if (var10 === var4) {
                     return var4;
                  }

                  return var10 as Result;
               }

               var var8: BaseModel = var1 as BaseModel;
               this.label = 4;
               var var13: Any = BaseModelKt.executeResponse$default(var8, null, null, this, 3, null);
               if (var13 === var4) {
                  return var4;
               }

               return var13 as Result;
            }

            ResultKt.b(var1);
            return var1 as Result;
         }
      }, var2);
   }

   public suspend fun getRecommendAudioVisualInfo(studentId: Long): Result<Int> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Integer>>, Object>(this, var1, null) {
         final long $studentId;
         int label;
         final PushRepository this$0;

         {
            super(1, var4);
            this.this$0 = var1;
            this.$studentId = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$studentId, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<Integer>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var6: Any;
            label62: {
               var6 = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     if (this.label == 2) {
                        ResultKt.b(var1);
                        return var1 as Result;
                     }

                     if (this.label != 3) {
                        if (this.label != 4) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.b(var1);
                        return var1 as Result;
                     }

                     ResultKt.b(var1);
                     break label62;
                  }

                  ResultKt.b(var1);
               } else {
                  ResultKt.b(var1);
                  if (!InternationalConfig.getStatus("initiation4")) {
                     var1 = this.this$0.getApi() as SmartPushService;
                     var var12: Long = this.$studentId;
                     this.label = 3;
                     var var14: Any = var1.getRecommendAudioVisualInfo(var12, this);
                     var1 = (SmartPushService)var14;
                     if (var14 === var6) {
                        return var6;
                     }
                     break label62;
                  }

                  var1 = this.this$0.getApi() as SmartPushService;
                  var var3: Long = this.$studentId;
                  this.label = 1;
                  var var5: Any = var1.getRecommendAudioVisualInfo4(var3, this);
                  var1 = (SmartPushService)var5;
                  if (var5 === var6) {
                     return var6;
                  }
               }

               var var8: BaseModel = var1 as BaseModel;
               this.label = 2;
               var var13: Any = BaseModelKt.executeResponse$default(var8, null, null, this, 3, null);
               if (var13 === var6) {
                  return var6;
               }

               return var13 as Result;
            }

            var var11: BaseModel = var1 as BaseModel;
            this.label = 4;
            var var15: Any = BaseModelKt.executeResponse$default(var11, null, null, this, 3, null);
            return if (var15 === var6) var6 else var15 as Result;
         }
      }, var3);
   }
}
