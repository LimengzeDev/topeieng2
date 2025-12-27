package com.tpln.message.repository

import com.tpln.message.api.MessageRequestService
import com.tpln.message.model.MainMesssageData
import com.tpln.message.model.MsgTypeModel
import com.tpln.message.model.NameValuePairs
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

class MessageRepository : BaseRepository(MessageRequestService::class.java) {
   public suspend fun getMaskRead(requestBody: RequestBody): Result<Unit> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Unit>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final MessageRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<Unit>> var1) {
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
               var var3: MessageRequestService = this.this$0.getApi() as MessageRequestService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getMaskRead(var1, this);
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

   public suspend fun getMsgList(requestBody: RequestBody): Result<List<MainMesssageData>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends MainMesssageData>>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final MessageRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<MainMesssageData>>> var1) {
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
               var var3: MessageRequestService = this.this$0.getApi() as MessageRequestService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getMsgList(var1, this);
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

   public suspend fun goldReceive(requestBody: RequestBody): Result<Unit> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Unit>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final MessageRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<Unit>> var1) {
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
               var1 = this.this$0.getApi() as MessageRequestService;
               var var3: RequestBody = this.$requestBody;
               this.label = 1;
               var3 = (RequestBody)var1.goldReceive(var3, this);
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

   public suspend fun listUnreadCount(): Result<MsgTypeModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends MsgTypeModel>>, Object>(this, null) {
         int label;
         final MessageRepository this$0;

         {
            super(1, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<MsgTypeModel>> var1) {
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
               var1 = this.this$0.getApi() as MessageRequestService;
               this.label = 1;
               var var3: Any = var1.listUnreadCount(this);
               var1 = (MessageRequestService)var3;
               if (var3 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var7: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var7 === var4) var4 else var7;
         }
      }, var1);
   }

   public suspend fun requestAllGold(): Result<Unit> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Unit>>, Object>(this, null) {
         int label;
         final MessageRepository this$0;

         {
            super(1, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<Unit>> var1) {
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
               var1 = this.this$0.getApi() as MessageRequestService;
               this.label = 1;
               var var3: Any = var1.requestAllGold(this);
               var1 = (MessageRequestService)var3;
               if (var3 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var7: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var7 === var4) var4 else var7;
         }
      }, var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "金币 新版本V2", replaceWith = @ReplaceWith(expression = "requestGoldV2MsgList", imports = []))
   public suspend fun requestGoldMsgList(requestBody: RequestBody): Result<List<NameValuePairs>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends NameValuePairs>>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final MessageRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<NameValuePairs>>> var1) {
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
               var1 = this.this$0.getApi() as MessageRequestService;
               var var3: RequestBody = this.$requestBody;
               this.label = 1;
               var3 = (RequestBody)var1.requestGoldMsgList(var3, this);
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

   public suspend fun requestGoldV2MsgList(requestBody: RequestBody): Result<List<NameValuePairs>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends NameValuePairs>>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final MessageRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<NameValuePairs>>> var1) {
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
               var var3: MessageRequestService = this.this$0.getApi() as MessageRequestService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.requestGoldV2MsgList(var1, this);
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

   public suspend fun unreceivedGoldSum(): Result<Int> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Integer>>, Object>(this, null) {
         int label;
         final MessageRepository this$0;

         {
            super(1, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, var1);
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
               var1 = this.this$0.getApi() as MessageRequestService;
               this.label = 1;
               var var3: Any = var1.unreceivedGoldSum(this);
               var1 = (MessageRequestService)var3;
               if (var3 === var4) {
                  return var4;
               }
            }

            var var6: BaseModel = var1 as BaseModel;
            this.label = 2;
            var var7: Any = BaseModelKt.executeResponse$default(var6, null, null, this, 3, null);
            return if (var7 === var4) var4 else var7;
         }
      }, var1);
   }
}
