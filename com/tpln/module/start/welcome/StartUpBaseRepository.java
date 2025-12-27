package com.tpln.module.start.welcome

import com.readapp.bean.LoginModel
import com.readapp.bean.VersionUpdateEntity
import com.tope365.readapp.logincomponent.model.bean.ResourceZipEntity
import com.tpln.module.start.UserApiService
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.BaseModelKt
import com.tpln.network.entity.Result
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class StartUpBaseRepository : BaseRepository(UserApiService::class.java) {
   public suspend fun getDeskTopAppVersion(requestBody: RequestBody): Result<VersionUpdateEntity> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends VersionUpdateEntity>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<VersionUpdateEntity>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var3: UserApiService = this.this$0.getApi() as UserApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getDeskVersion(var1, this);
               var1 = (RequestBody)var7;
               if (var7 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }

   public suspend fun getEngineStatus(requestBody: RequestBody): Result<Int> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Integer>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<Integer>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var3: UserApiService = this.this$0.getApi() as UserApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getEngineStatus(var1, this);
               var1 = (RequestBody)var7;
               if (var7 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }

   public suspend fun getUserInfo(requestBody: RequestBody): Result<LoginModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends LoginModel>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends LoginModel>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var3: UserApiService = this.this$0.getApi() as UserApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getUserInfo(var1, this);
               var1 = (RequestBody)var7;
               if (var7 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }

   public suspend fun getZipUrl(requestBody: RequestBody): Result<ResourceZipEntity> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends ResourceZipEntity>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends ResourceZipEntity>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var1 = this.this$0.getApi() as UserApiService;
               var var3: RequestBody = this.$requestBody;
               this.label = 1;
               var3 = (RequestBody)var1.getZipUrl(var3, this);
               var1 = var3;
               if (var3 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }

   public suspend fun renewNoSign(requestBody: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends Object>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var3: UserApiService = this.this$0.getApi() as UserApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.renewNoSign(var1, this);
               var1 = (RequestBody)var7;
               if (var7 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }

   public suspend fun sendPaymentUpdate(requestBody: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final StartUpBaseRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends Object>> var1) {
            return (this.create(var1) as <unrepresentable>).invokeSuspend(Unit.a);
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
                  return var1;
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var var3: UserApiService = this.this$0.getApi() as UserApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.sendPaymentUpdate(var1, this);
               var1 = (RequestBody)var7;
               if (var7 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var8: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var8 === var4) var4 else var8;
         }
      }, var2);
   }
}
