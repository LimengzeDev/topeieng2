package com.tpln.module.home

import com.readapp.basecommonnet.okhttputils.request.GetVersionInfoModel
import com.tope365.readapp.books.bean.UpLoadInsert
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.logincomponent.model.bean.PowerEntity
import com.tope365.readapp.maincomponent.model.bean.ExitAppModel
import com.tope365.readapp.maincomponent.model.bean.OtherPlaceLoginModel
import com.tope365.readapp.maincomponent.model.bean.RegistrationTimeTalentsShowModel
import com.tope365.readapp.maincomponent.model.bean.StudentRewardModel
import com.tope365.readapp.maincomponent.model.bean.StudentTaskModel
import com.tope365.readapp.maincomponent.model.bean.TodayPopupModel
import com.tope365.readapp.maincomponent.model.bean.etp.CompetitionData
import com.tope365.readapp.maincomponent.model.bean.video.OpenVideoMode
import com.tope365.readapp.maincomponent.model.response.DisorderlyPriceModel
import com.tope365.readapp.maincomponent.model.response.IsCloseSkillModel
import com.tope365.readapp.maincomponent.response.BossIsShowModel
import com.tope365.readapp.maincomponent.response.HoverViewIsShowInfo
import com.tope365.readapp.offlin.model.AutomaticOfflineResponse.AutomaticOfflineData
import com.tpln.classwork.entities.StuWorkBean
import com.tpln.module.home.etp.ETPHeadSetData
import com.tpln.module.home.lotterydraw.LotteryDrawInfo
import com.tpln.module.planner.model.PlannerTaskModel
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.BaseModelKt
import com.tpln.network.entity.Result
import com.tpln.plugin_load.bean.PluginBean
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class HomeRepository : BaseRepository(HomeApiService::class.java) {
   public suspend fun bossIsShow(body: RequestBody): Result<BossIsShowModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends BossIsShowModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<BossIsShowModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.bossIsShow(var1, this);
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

   public suspend fun checkStudentSkill(body: RequestBody): Result<IsCloseSkillModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends IsCloseSkillModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends IsCloseSkillModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.checkStudentSkill(var1, this);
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

   public suspend fun closeHoverView(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.closeHoverView(var1, this);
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

   public suspend fun disturbPriceList(body: RequestBody): Result<DisorderlyPriceModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends DisorderlyPriceModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends DisorderlyPriceModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.disturbPriceList(var3, this);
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

   public suspend fun getAppearWordSync(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getAppearWordSync(var3, this);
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

   public suspend fun getAuthority(body: RequestBody): Result<HoverViewIsShowInfo> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends HoverViewIsShowInfo>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<HoverViewIsShowInfo>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getAuthority(var3, this);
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

   public suspend fun getByStudentId(body: RequestBody): Result<StudentConfigModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends StudentConfigModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<StudentConfigModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getByStudentId(var3, this);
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

   public suspend fun getCNPower(body: RequestBody): Result<PowerEntity> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends PowerEntity>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends PowerEntity>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getCNPower(var1, this);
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

   public suspend fun getDayTotalRead(body: RequestBody): Result<ExitAppModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends ExitAppModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends ExitAppModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.dayTotalRead(var1, this);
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

   public suspend fun getDialogHomework(body: RequestBody): Result<List<StuWorkBean>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends StuWorkBean>>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<? extends StuWorkBean>>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getDialogHomework(var3, this);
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

   public suspend fun getEtpHeadsetConfig(body: RequestBody): Result<ETPHeadSetData> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends ETPHeadSetData>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<ETPHeadSetData>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getEtpHeadsetConfig(var3, this);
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

   public suspend fun getIndividuationByStudentId(body: RequestBody): Result<OpenVideoMode> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends OpenVideoMode>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends OpenVideoMode>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getIndividuationByStudentId(var1, this);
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

   public suspend fun getLotteryDrawInfo(body: RequestBody): Result<LotteryDrawInfo> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends LotteryDrawInfo>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<LotteryDrawInfo>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getLotteryDrawInfo(var1, this);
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

   public suspend fun getNewProtocolByStudentId(body: RequestBody): Result<OtherPlaceLoginModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends OtherPlaceLoginModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<OtherPlaceLoginModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getNewProtocolByStudentId(var3, this);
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

   public suspend fun getOfflineInfo(requestBody: RequestBody): Result<AutomaticOfflineData> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends AutomaticOfflineData>>, Object>(this, var1, null) {
         final RequestBody $requestBody;
         int label;
         final HomeRepository this$0;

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
         public final Object invoke(@Nullable Continuation<? super Result<AutomaticOfflineData>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$requestBody;
               this.label = 1;
               var var7: Any = var3.getOfflineInfo(var1, this);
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

   public suspend fun getPluginByPackage(body: RequestBody): Result<PluginBean> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends PluginBean>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<PluginBean>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getPluginByPackage(var1, this);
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

   public suspend fun getRaceInfo(body: RequestBody): Result<GameModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends GameModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends GameModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getRaceInfo(var1, this);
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

   public suspend fun getRaceStartMessage(): Result<CompetitionData> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends CompetitionData>>, Object>(this, null) {
         int label;
         final HomeRepository this$0;

         {
            super(1, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<CompetitionData>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               this.label = 1;
               var var3: Any = var1.getRaceStartMessage(this);
               var1 = (HomeApiService)var3;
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

   public suspend fun getRegistrationTime(body: RequestBody): Result<RegistrationTimeTalentsShowModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends RegistrationTimeTalentsShowModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends RegistrationTimeTalentsShowModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.getRegistrationTime(var1, this);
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

   public suspend fun getStuReadDayAndBirReward(body: RequestBody): Result<ArrayList<StudentRewardModel>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends ArrayList<StudentRewardModel>>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends ArrayList<StudentRewardModel>>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getStuReadDayAndBirReward(var3, this);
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

   public suspend fun getStudentPlanDetail(body: RequestBody): Result<List<PlannerTaskModel>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends PlannerTaskModel>>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<PlannerTaskModel>>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getStudentPlanDetail(var3, this);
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

   public suspend fun getStudentRemote(body: RequestBody): Result<OtherPlaceLoginModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends OtherPlaceLoginModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<OtherPlaceLoginModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.getStudentRemote(var3, this);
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

   public suspend fun insertLocationRecord(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.insertLocationRecord(var3, this);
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

   public suspend fun insertOralLog(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.insertOralLog(var3, this);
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

   public suspend fun insertReadLog(body: RequestBody): Result<UpLoadInsert> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends UpLoadInsert>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<UpLoadInsert>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.insertReadLog(var1, this);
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

   public suspend fun loginOut(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.loginOut(var1, this);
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

   public suspend fun plannerTask(body: RequestBody): Result<List<PlannerTaskModel>> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.util.List<? extends PlannerTaskModel>>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends java.util.List<PlannerTaskModel>>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.plannerTask(var1, this);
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

   public suspend fun studentDayLocationRecord(): Result<Boolean> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends java.lang.Boolean>>, Object>(this, null) {
         int label;
         final HomeRepository this$0;

         {
            super(1, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<java.lang.Boolean>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               this.label = 1;
               var var3: Any = var1.studentDayLocationRecord(this);
               var1 = (HomeApiService)var3;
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

   public suspend fun studentTask(body: RequestBody): Result<StudentTaskModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends StudentTaskModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends StudentTaskModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.studentTask(var3, this);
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

   public suspend fun studentView(body: RequestBody): Result<TodayPopupModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends TodayPopupModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends TodayPopupModel>> var1) {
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.studentView(var3, this);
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

   public suspend fun updatePlanReadStatus(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.updatePlanReadStatus(var3, this);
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

   public suspend fun updateProtocolState(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.updateProtocolState(var3, this);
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

   public suspend fun updateStudentPlaning(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.updateStudentPlaning(var3, this);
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

   public suspend fun userSelectPlannerTask(body: RequestBody): Result<Any> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends Object>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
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
               var1 = this.this$0.getApi() as HomeApiService;
               var var3: RequestBody = this.$body;
               this.label = 1;
               var3 = (RequestBody)var1.userSelectPlannerTask(var3, this);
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

   public suspend fun versionGet(body: RequestBody): Result<GetVersionInfoModel> {
      return this.safeApiCall(new Function1<Continuation<? super Result<? extends GetVersionInfoModel>>, Object>(this, var1, null) {
         final RequestBody $body;
         int label;
         final HomeRepository this$0;

         {
            super(1, var3);
            this.this$0 = var1;
            this.$body = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@NotNull Continuation<?> var1) {
            return new <anonymous constructor>(this.this$0, this.$body, var1);
         }

         @Nullable
         public final Object invoke(@Nullable Continuation<? super Result<? extends GetVersionInfoModel>> var1) {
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
               var var3: HomeApiService = this.this$0.getApi() as HomeApiService;
               var1 = this.$body;
               this.label = 1;
               var var7: Any = var3.versionGet(var1, this);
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
