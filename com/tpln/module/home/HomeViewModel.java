package com.tpln.module.home

import android.location.Address
import android.text.TextUtils
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.qihoo360.replugin.RePlugin
import com.readapp.basecommon.commonutils.AppUtils
import com.readapp.basecommon.database.RealmUtil
import com.readapp.basecommon.database.TpsSpokenCache
import com.readapp.basecommonnet.okhttputils.request.GetVersionInfoModel
import com.readapp.bean.LoginModel
import com.tope365.readapp.books.repository.BookRepository
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.logincomponent.model.bean.PowerEntity
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tope365.readapp.maincomponent.model.bean.ExitAppModel
import com.tope365.readapp.maincomponent.model.bean.LexiconModel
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
import com.tope365.readapp.maincomponent.utils.BookUtils
import com.tope365.readapp.offlin.model.AutomaticOfflineResponse.AutomaticOfflineData
import com.tpln.classwork.entities.StuWorkBean
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.storage.TPS
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.enbook.base.global.EnBookTPSKVKt
import com.tpln.enbook.base.utils.EnBookLogUtilsKt
import com.tpln.enbook.readBook.bean.ReadLogJson
import com.tpln.module.home.etp.ETPHeadSetData
import com.tpln.module.home.lotterydraw.LotteryDrawInfo
import com.tpln.module.planner.model.PlannerTaskModel
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.plugin_load.bean.PluginBean
import com.tpln.refactor.R.string
import com.tpln.spoken.util.SpokenLogUtils
import io.realm.RealmResults
import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class HomeViewModel(homeRepository: HomeRepository, bookRepository: BookRepository) : BaseViewModel {
   @JvmStatic
   public HomeViewModel.Companion Companion = new HomeViewModel.Companion(null);
   @JvmStatic
   public java.lang.String ETI_GAME_LABEL = "ETI_GAME_LABEL";
   @JvmStatic
   public java.lang.String ETI_GAME_URL = "ETI_GAME_URL";
   @JvmStatic
   public java.lang.String ETI_STUDY_INFO = "ETI_STUDY_INFO";
   @JvmStatic
   public java.lang.String HOMEWORK_DIALOG_DATA = "HOMEWORK_DIALOG_DATA";
   @JvmStatic
   public java.lang.String STU_ETI_STAGE = "STU_ETI_STAGE";
   @JvmStatic
   public java.lang.String UPLOAD_BOOK_READ_LOG = "upload_book_read_log";

   private final val bookRepository: BookRepository
   private final val homeRepository: HomeRepository

   fun HomeViewModel() {
      this(null, null, 3, null);
   }

   init {
      Intrinsics.g(var1, "homeRepository");
      Intrinsics.g(var2, "bookRepository");
      super();
      this.homeRepository = var1;
      this.bookRepository = var2;
   }

   private fun getCurrentCacheOralLeve(): Int {
      return (TPS.INSTANCE.get(TpsSpokenCache.INSTANCE.getCurrentSpokenLevelKey(), 0) as java.lang.Number).intValue();
   }

   private fun uploadReadBookLog(isShowLoading: Boolean, cryptoStrJson: String) {
      var var5: ReadLogJson = JsonUtil.INSTANCE.fromJson(var2, ReadLogJson.class) as ReadLogJson;
      var var4: Boolean;
      if (var5 != null && var5.getFromDataType() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      var var3: Int = string.spoken_upload_listening_reading_records;
      var var8: Pair = TuplesKt.a("cryptoStr", var2);
      var var7: Pair = TuplesKt.a("fromEbook", var4);
      var var11: TPSKV = TPSKV.INSTANCE;
      this.execute(
         var3,
         true,
         var1,
         new Pair[]{
            var8,
            var7,
            TuplesKt.a("isSettlement", EnBookTPSKVKt.getIsSettlement(TPSKV.INSTANCE)),
            TuplesKt.a("bookMark", TPSKVExtKt.getBookMark(var11)),
            TuplesKt.a("taskBookType", var11.getTaskBookType()),
            TuplesKt.a("hasExercise", TPSKVExtKt.getHasExercise(var11)),
            TuplesKt.a("hasPlannerTask", TPSKVExtKt.getHasPlannerTask(var11)),
            TuplesKt.a("sentenceScoreList", EnBookTPSKVKt.getEnBookVoiceScore(var11))
         },
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
            Object L$0;
            int label;
            final HomeViewModel this$0;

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
               var var11: Any;
               label58: {
                  label57: {
                     var11 = IntrinsicsKt.d();
                     if (this.label != 0) {
                        if (this.label == 1) {
                           var11 = this.L$0 as BaseViewModel;
                           ResultKt.b(var1);
                           break label57;
                        }

                        if (this.label != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var11 = this.L$0 as BaseViewModel;
                        ResultKt.b(var1);
                     } else {
                        ResultKt.b(var1);
                        var var5: RequestBody = this.L$0 as RequestBody;
                        var var8: StringBuilder = new StringBuilder();
                        var8.append("书籍上传阅读日志 getUploadReadLogInsert1:[");
                        var8.append(var5);
                        var8.append(']');
                        L.e(var8.toString());
                        var var9: HomeViewModel = this.this$0;
                        if (TPSKV.INSTANCE.getIsNewBook() == 1) {
                           var var16: BookRepository = HomeViewModel.access$getBookRepository$p(this.this$0);
                           this.L$0 = var9;
                           this.label = 1;
                           var5 = (RequestBody)var16.getUploadReadLogInsert(var5, this);
                           if (var5 === var11) {
                              return var11;
                           }

                           var11 = var9;
                           var1 = var5;
                           break label57;
                        }

                        var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                        this.L$0 = var9;
                        this.label = 2;
                        var5 = (RequestBody)var6.insertReadLog(var5, this);
                        if (var5 === var11) {
                           return var11;
                        }

                        var11 = var9;
                        var1 = var5;
                     }

                     var1 = var1;
                     break label58;
                  }

                  var1 = var1;
               }

               var var15: <unrepresentable> = <unrepresentable>.INSTANCE;
               var var7: <unrepresentable> = <unrepresentable>.INSTANCE;
               if (var1 is Result.NoData) {
                  var var17: Result.NoData = var1 as Result.NoData;
                  (var1 as Result.NoData).setDrawable(null);
                  var17.setText(null);
               }

               var var3: Boolean = var1 is Result.Success;
               if (var1 is Result.Success) {
                  (var1 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var11).setLiveData("state_livedata_key", var1);
               if (var3) {
                  var var12: Result.Success = var1 as Result.Success;
                  (var1 as Result.Success).getData();
                  if (var15 != null) {
                     var12.setDismissLoading(true);
                     var15.invoke(var1);
                  }
               } else if (var1 is Result.Error) {
                  if (var7 != null) {
                     var7.invoke(var1);
                  }
               } else if (var1 is Result.NoNet && var7 != null) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }
      );
   }

   public fun bossIsShow(back: (BossIsShowModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         true,
         false,
         new Pair[]{TuplesKt.a("type", "1")},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<BossIsShowModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.bossIsShow(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<BossIsShowModel>, Unit>(this.$back) {
                  final Function1<BossIsShowModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<BossIsShowModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<BossIsShowModel>, Unit>(this.$back) {
                  final Function1<BossIsShowModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<BossIsShowModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         5,
         null
      );
   }

   public fun checkStudentSkill(back: (IsCloseSkillModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<IsCloseSkillModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.checkStudentSkill(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var8: Result = var1 as Result;
               var5 = new Function1<Result.Success<IsCloseSkillModel>, Unit>(this.$back) {
                  final Function1<IsCloseSkillModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<IsCloseSkillModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               if (var8 is Result.NoData) {
                  var var12: Result.NoData = var8 as Result.NoData;
                  (var8 as Result.NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var8 is Result.Success;
               if (var8 is Result.Success) {
                  (var8 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var8);
               if (var3) {
                  var var10: Result.Success = var8 as Result.Success;
                  (var8 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var8);
               } else if (var8 !is Result.Error) {
                  var3 = var8 is Result.NoNet;
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun closeHoverView(back: ((Boolean) -> Unit)?) {
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.closeHoverView(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function1<java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<Object>, Unit>(this.$back) {
                  final Function1<java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Error<Object> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 13, null
      );
   }

   public fun disturbPriceList(back: (DisorderlyPriceModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<DisorderlyPriceModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.disturbPriceList(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var8: Function1 = new Function1<Result.Success<DisorderlyPriceModel>, Unit>(this.$back) {
                  final Function1<DisorderlyPriceModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<DisorderlyPriceModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var8.invoke(var5);
               } else if (var5 !is Result.Error) {
                  var3 = var5 is Result.NoNet;
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun fetchGoldInfo(callBack: (StudentConfigModel?) -> Unit) {
      Intrinsics.g(var1, "callBack");
      var var2: java.lang.String;
      if (AppManagerKt.isSupportDeskTop()) {
         var2 = "1";
      } else {
         var2 = "0";
      }

      BaseViewModel.execute$default(
         this,
         null,
         true,
         true,
         new Pair[]{TuplesKt.a("supportDesktop", var2)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<StudentConfigModel, Unit> $callBack;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$callBack = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$callBack, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getByStudentId(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var10: Result = var1 as Result;
               var5 = new Function1<Result.Success<StudentConfigModel>, Unit>(this.$callBack) {
                  final Function1<StudentConfigModel, Unit> $callBack;

                  {
                     super(1);
                     this.$callBack = var1;
                  }

                  public final void invoke(@NotNull Result.Success<StudentConfigModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$callBack.invoke(var1.getData());
                  }
               };
               var var8: Function1 = new Function1<Result.Error<StudentConfigModel>, Unit>(this.$callBack) {
                  final Function1<StudentConfigModel, Unit> $callBack;

                  {
                     super(1);
                     this.$callBack = var1;
                  }

                  public final void invoke(@NotNull Result.Error<StudentConfigModel> var1) {
                     Intrinsics.g(var1, "it");
                     var var2: java.lang.String = var1.getMessage();
                     if (var2 != null) {
                        UIExtsKt.globalToast(var2, 80);
                     }

                     this.$callBack.invoke(null);
                  }
               };
               var var13: Function1 = new Function1<Result.NoData, Unit>(this.$callBack) {
                  final Function1<StudentConfigModel, Unit> $callBack;

                  {
                     super(1);
                     this.$callBack = var1;
                  }

                  public final void invoke(@NotNull Result.NoData var1) {
                     Intrinsics.g(var1, "it");
                     this.$callBack.invoke(null);
                  }
               };
               if (var10 is Result.NoData) {
                  var var7: Result.NoData = var10 as Result.NoData;
                  (var10 as Result.NoData).setDrawable(null);
                  var7.setText(null);
                  var13.invoke(var10);
               }

               var var3: Boolean = var10 is Result.Success;
               if (var10 is Result.Success) {
                  (var10 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var10);
               if (var3) {
                  var var11: Result.Success = var10 as Result.Success;
                  (var10 as Result.Success).getData();
                  var11.setDismissLoading(true);
                  var5.invoke(var10);
               } else if (var10 is Result.Error) {
                  var8.invoke(var10);
               } else if (var10 is Result.NoNet) {
                  var8.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         1,
         null
      );
   }

   public fun getAppearWordSync(lexiconJson: String) {
      Intrinsics.g(var1, "lexiconJson");
      var var2: StringBuilder = new StringBuilder();
      var2.append("触发上传词库数据 lexiconJson: ");
      var2.append(var1);
      L.e(var2.toString());
      var var4: java.util.List = JsonUtil.INSTANCE.fromJsonList(var1, LexiconModel.class);
      Intrinsics.d(var4);
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("info", var4)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var4, null) {
            final java.util.List<LexiconModel> $lexiconModel;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$lexiconModel = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$lexiconModel, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getAppearWordSync(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: <unrepresentable> = <unrepresentable>.INSTANCE;
               var var12: Function1 = new Function1<Result.Error<Object>, Unit>(this.$lexiconModel) {
                  final java.util.List<LexiconModel> $lexiconModel;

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
                  if (var9 != null) {
                     var10.setDismissLoading(true);
                     var9.invoke(var5);
                  }
               } else if (var5 is Result.Error) {
                  var12.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         5,
         null
      );
   }

   public fun getAuthority(back: (HoverViewIsShowInfo?) -> Unit) {
      Intrinsics.g(var1, "back");
      var var3: TPSKV = TPSKV.INSTANCE;
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("userId", TPSKVExtKt.getUserId(TPSKV.INSTANCE)), TuplesKt.a("studentType", TPSKVExtKt.getEnStudentType(var3))},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<HoverViewIsShowInfo, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getAuthority(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<HoverViewIsShowInfo>, Unit>(this.$back) {
                  final Function1<HoverViewIsShowInfo, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<HoverViewIsShowInfo> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var12: Function1 = new Function1<Result.Error<HoverViewIsShowInfo>, Unit>(this.$back) {
                  final Function1<HoverViewIsShowInfo, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<HoverViewIsShowInfo> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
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
         5,
         null
      );
   }

   public fun getCNPower(back: (PowerEntity?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("appId", "2"), TuplesKt.a("channel", AppManagerKt.getChannel())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<PowerEntity, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getCNPower(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<PowerEntity>, Unit>(this.$back) {
                  final Function1<PowerEntity, Unit> $back;

                  public final void invoke(@NotNull Result.Success<PowerEntity> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<PowerEntity>, Unit>(this.$back) {
                  final Function1<PowerEntity, Unit> $back;

                  public final void invoke(@NotNull Result.Error<PowerEntity> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         5,
         null
      );
   }

   public fun getDayTotalRead(back: (Boolean, ExitAppModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      var var3: TPSKV = TPSKV.INSTANCE;
      var var2: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
      Intrinsics.d(var2);
      var var6: java.lang.String;
      if (!TextUtils.isEmpty(var2.getPower())) {
         var2 = TPSKVExtKt.getUserInfo(var3);
         Intrinsics.d(var2);
         var6 = var2.getPower();
      } else {
         var2 = TPSKVExtKt.getUserInfo(var3);
         Intrinsics.d(var2);
         var6 = var2.getPrimary();
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("power", var6)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function2<java.lang.Boolean, ExitAppModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getDayTotalRead(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<ExitAppModel>, Unit>(this.$back) {
                  final Function2<java.lang.Boolean, ExitAppModel, Unit> $back;

                  public final void invoke(@NotNull Result.Success<ExitAppModel> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<ExitAppModel>, Unit>(this.$back) {
                  final Function2<java.lang.Boolean, ExitAppModel, Unit> $back;

                  public final void invoke(@NotNull Result.Error<ExitAppModel> var1) {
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
         5,
         null
      );
   }

   public fun getDialogHomework() {
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
            Object L$0;
            int label;
            final HomeViewModel this$0;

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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getDialogHomework(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var10: Result = var1 as Result;
               var5 = new Function1<Result.Success<java.util.List<? extends StuWorkBean>>, Unit>(this.this$0) {
                  final HomeViewModel this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull Result.Success<java.util.List<StuWorkBean>> var1) {
                     Intrinsics.g(var1, "it");
                     this.this$0.setLiveData("HOMEWORK_DIALOG_DATA", var1);
                  }
               };
               var var13: Function1 = new Function1<Result.Error<java.util.List<? extends StuWorkBean>>, Unit>(this.this$0) {
                  final HomeViewModel this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull Result.Error<java.util.List<StuWorkBean>> var1) {
                     Intrinsics.g(var1, "it");
                     this.this$0.setLiveData("HOMEWORK_DIALOG_DATA", var1);
                  }
               };
               var var7: Function1 = new Function1<Result.NoData, Unit>(this.this$0) {
                  final HomeViewModel this$0;

                  {
                     super(1);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull Result.NoData var1) {
                     Intrinsics.g(var1, "it");
                     this.this$0.setLiveData("HOMEWORK_DIALOG_DATA", var1);
                  }
               };
               if (var10 is Result.NoData) {
                  var var8: Result.NoData = var10 as Result.NoData;
                  (var10 as Result.NoData).setDrawable(null);
                  var8.setText(null);
                  var7.invoke(var10);
               }

               var var3: Boolean = var10 is Result.Success;
               if (var10 is Result.Success) {
                  (var10 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var10);
               if (var3) {
                  var var11: Result.Success = var10 as Result.Success;
                  (var10 as Result.Success).getData();
                  var11.setDismissLoading(true);
                  var5.invoke(var10);
               } else if (var10 is Result.Error) {
                  var13.invoke(var10);
               } else if (var10 is Result.NoNet) {
                  var13.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 9, null
      );
   }

   public fun getDialogHomeworkData(): LiveData<Result<List<StuWorkBean>>> {
      if (this.getMData().get("HOMEWORK_DIALOG_DATA") != null) {
         this.getMData().remove("HOMEWORK_DIALOG_DATA");
      }

      var var1: MutableLiveData = new MutableLiveData();
      this.getMData().put("HOMEWORK_DIALOG_DATA", var1);
      return var1;
   }

   public fun getETPStatus(back: (GameModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, string.loading, true, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<GameModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getRaceInfo(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<GameModel>, Unit>(this.$back) {
                  final Function1<GameModel, Unit> $back;

                  public final void invoke(@NotNull Result.Success<GameModel> var1) {
                  }
               };
               var var7: <unrepresentable> = <unrepresentable>.INSTANCE;
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  if (var7 != null) {
                     var7.invoke(var5);
                  }
               } else if (var5 is Result.NoNet && var7 != null) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 12, null
      );
   }

   public fun getEtpHeadsetConfig(back: (ETPHeadSetData?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("studentId", TPSKV.INSTANCE.getStudentId())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<ETPHeadSetData, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getEtpHeadsetConfig(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<ETPHeadSetData>, Unit>(this.$back) {
                  final Function1<ETPHeadSetData, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<ETPHeadSetData> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<ETPHeadSetData>, Unit>(this.$back) {
                  final Function1<ETPHeadSetData, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<ETPHeadSetData> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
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
         5,
         null
      );
   }

   public fun getIndividuationByStudentId(back: (OpenVideoMode?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, new Pair[0], new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<OpenVideoMode, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getIndividuationByStudentId(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<OpenVideoMode>, Unit>(this.$back) {
                  final Function1<OpenVideoMode, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<OpenVideoMode> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<OpenVideoMode>, Unit>(this.$back) {
                  final Function1<OpenVideoMode, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<OpenVideoMode> var1) {
                     Intrinsics.g(var1, "it");
                     var var2: java.lang.String = var1.getMessage();
                     if (var2 != null) {
                        UIExtsKt.globalToast$default(var2, 0, 2, null);
                     }

                     this.$back.invoke(null);
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 7, null
      );
   }

   public fun getLotteryDrawInfo(back: (LotteryDrawInfo?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<LotteryDrawInfo, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getLotteryDrawInfo(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<LotteryDrawInfo>, Unit>(this.$back) {
                  final Function1<LotteryDrawInfo, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<LotteryDrawInfo> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<LotteryDrawInfo>, Unit>(this.$back) {
                  final Function1<LotteryDrawInfo, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<LotteryDrawInfo> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 13, null
      );
   }

   public fun getNewProtocolByStudentId(back: (OtherPlaceLoginModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<OtherPlaceLoginModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getNewProtocolByStudentId(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<OtherPlaceLoginModel>, Unit>(this.$back) {
                  final Function1<OtherPlaceLoginModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<OtherPlaceLoginModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var12: <unrepresentable> = <unrepresentable>.INSTANCE;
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
                  if (var12 != null) {
                     var12.invoke(var9);
                  }
               } else if (var9 is Result.NoNet && var12 != null) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun getOfflineInfo(back: (AutomaticOfflineData?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         string.loading_please_wait,
         true,
         false,
         new Pair[]{TuplesKt.a("moduleCode", "1001")},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<AutomaticOfflineData, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getOfflineInfo(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<AutomaticOfflineData>, Unit>(this.$back) {
                  final Function1<AutomaticOfflineData, Unit> $back;

                  public final void invoke(@NotNull Result.Success<AutomaticOfflineData> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<AutomaticOfflineData>, Unit>(this.$back) {
                  final Function1<AutomaticOfflineData, Unit> $back;

                  public final void invoke(@NotNull Result.Error<AutomaticOfflineData> var1) {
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
         4,
         null
      );
   }

   public fun getPlannerTask(onlyOnce: Boolean, back: (List<PlannerTaskModel>?, Boolean) -> Unit) {
      Intrinsics.g(var2, "back");
      var var3: java.lang.String;
      if (var1) {
         var3 = "1";
      } else {
         var3 = "0";
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("onlyOnce", var3)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.plannerTask(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<java.util.List<? extends PlannerTaskModel>>, Unit>(this.$back) {
                  final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<java.util.List<PlannerTaskModel>> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<java.util.List<? extends PlannerTaskModel>>, Unit>(this.$back) {
                  final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Error<java.util.List<PlannerTaskModel>> var1) {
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

   public fun getPluginByPackage(pluginPackage: String, back: (PluginBean?) -> Unit) {
      Intrinsics.g(var1, "pluginPackage");
      Intrinsics.g(var2, "back");
      var var6: TPSKV = TPSKV.INSTANCE;
      var var9: java.lang.String = TPSKV.INSTANCE.getProductType();
      var var3: Int = string.loading_please_wait;
      var var8: Int = 1;
      BaseViewModel.execute$default(
         this,
         var3,
         false,
         false,
         new Pair[]{
            TuplesKt.a("appId", var8),
            TuplesKt.a("userId", var6.getStudentId()),
            TuplesKt.a("schoolId", var6.getSchoolId()),
            TuplesKt.a("versionCode", RePlugin.getPluginVersion(var1)),
            TuplesKt.a("packageName", var1),
            TuplesKt.a("hostAppId", var8),
            TuplesKt.a("hostVersionType", var9),
            TuplesKt.a("hostVersionCode", AppManagerKt.getTPVersionCode())
         },
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function1<PluginBean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getPluginByPackage(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var8: Result = var1 as Result;
               var5 = new Function1<Result.Success<PluginBean>, Unit>(this.$back) {
                  final Function1<PluginBean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<PluginBean> var1) {
                  }
               };
               if (var8 is Result.NoData) {
                  var var12: Result.NoData = var8 as Result.NoData;
                  (var8 as Result.NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var8 is Result.Success;
               if (var8 is Result.Success) {
                  (var8 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var8);
               if (var3) {
                  var var10: Result.Success = var8 as Result.Success;
                  (var8 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var8);
               } else if (var8 !is Result.Error) {
                  var3 = var8 is Result.NoNet;
               }

               return Unit.a;
            }
         },
         4,
         null
      );
   }

   public fun getRaceStartMessage(back: (CompetitionData?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<CompetitionData, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               return (new <anonymous constructor>(this.this$0, this.$back, var3)).invokeSuspend(Unit.a);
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
                  var4 = this.this$0;
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getRaceStartMessage(this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<CompetitionData>, Unit>(this.$back) {
                  final Function1<CompetitionData, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<CompetitionData> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var6: Function1 = new Function1<Result.Error<CompetitionData>, Unit>(this.$back) {
                  final Function1<CompetitionData, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<CompetitionData> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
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
                  var6.invoke(var9);
               } else if (var9 is Result.NoNet) {
                  var6.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun getRegistrationTime(back: (RegistrationTimeTalentsShowModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("studentId", TPSKV.INSTANCE.getStudentId())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<RegistrationTimeTalentsShowModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getRegistrationTime(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<RegistrationTimeTalentsShowModel>, Unit>(this.$back) {
                  final Function1<RegistrationTimeTalentsShowModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<RegistrationTimeTalentsShowModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var12: Function1 = new Function1<Result.Error<RegistrationTimeTalentsShowModel>, Unit>(this.$back) {
                  final Function1<RegistrationTimeTalentsShowModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<RegistrationTimeTalentsShowModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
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
         5,
         null
      );
   }

   public fun getStuReadDayAndBirReward(back: (ArrayList<StudentRewardModel>?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<ArrayList<StudentRewardModel>, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getStuReadDayAndBirReward(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var8: Function1 = new Function1<Result.Success<ArrayList<StudentRewardModel>>, Unit>(this.$back) {
                  final Function1<ArrayList<StudentRewardModel>, Unit> $back;

                  public final void invoke(@NotNull Result.Success<ArrayList<StudentRewardModel>> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var8.invoke(var5);
               } else if (var5 !is Result.Error) {
                  var3 = var5 is Result.NoNet;
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun getStudentPlanDetail(back: (List<PlannerTaskModel>?, Boolean) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, new Pair[0], new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.getStudentPlanDetail(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var10: Result = var1 as Result;
               var5 = new Function1<Result.Success<java.util.List<? extends PlannerTaskModel>>, Unit>(this.$back) {
                  final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<java.util.List<PlannerTaskModel>> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData(), java.lang.Boolean.TRUE);
                  }
               };
               var var13: Function1 = new Function1<Result.Error<java.util.List<? extends PlannerTaskModel>>, Unit>(this.$back) {
                  final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<java.util.List<PlannerTaskModel>> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null, java.lang.Boolean.FALSE);
                  }
               };
               var var7: Function1 = new Function1<Result.NoData, Unit>(this.$back) {
                  final Function2<java.util.List<PlannerTaskModel>, java.lang.Boolean, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.NoData var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null, java.lang.Boolean.FALSE);
                  }
               };
               if (var10 is Result.NoData) {
                  var var8: Result.NoData = var10 as Result.NoData;
                  (var10 as Result.NoData).setDrawable(null);
                  var8.setText(null);
                  var7.invoke(var10);
               }

               var var3: Boolean = var10 is Result.Success;
               if (var10 is Result.Success) {
                  (var10 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var10);
               if (var3) {
                  var var11: Result.Success = var10 as Result.Success;
                  (var10 as Result.Success).getData();
                  var11.setDismissLoading(true);
                  var5.invoke(var10);
               } else if (var10 is Result.Error) {
                  var13.invoke(var10);
               } else if (var10 is Result.NoNet) {
                  var13.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 7, null
      );
   }

   public fun getStudentRemote(back: (OtherPlaceLoginModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("countryOrRegionName", TPSKV.INSTANCE.getCountryName())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<OtherPlaceLoginModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.getStudentRemote(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<OtherPlaceLoginModel>, Unit>(this.$back) {
                  final Function1<OtherPlaceLoginModel, Unit> $back;

                  public final void invoke(@NotNull Result.Success<OtherPlaceLoginModel> var1) {
                  }
               };
               var var12: <unrepresentable> = <unrepresentable>.INSTANCE;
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
                  if (var12 != null) {
                     var12.invoke(var9);
                  }
               } else if (var9 is Result.NoNet && var12 != null) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun insertLocationRecord(address: Address, back: () -> Unit) {
      Intrinsics.g(var1, "address");
      Intrinsics.g(var2, "back");
      var var3: java.lang.String;
      if (TextUtils.isEmpty(var1.getAdminArea())) {
         var3 = var1.getLocality();
      } else {
         var3 = var1.getAdminArea();
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("provinceName", var3), TuplesKt.a("cityName", var1.getLocality()), TuplesKt.a("countyName", var1.getSubLocality())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var2, null) {
            final Function0<Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.insertLocationRecord(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function0<Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var7: <unrepresentable> = <unrepresentable>.INSTANCE;
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  if (var7 != null) {
                     var7.invoke(var5);
                  }
               } else if (var5 is Result.NoNet && var7 != null) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun loginOut(back: (Boolean) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         string.exiting_please_try_again,
         true,
         false,
         null,
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.loginOut(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function1<java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<Object>, Unit>(this.$back) {
                  final Function1<java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Error<Object> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         12,
         null
      );
   }

   public fun studentDayLocationRecord(back: (Boolean?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               return (new <anonymous constructor>(this.this$0, this.$back, var3)).invokeSuspend(Unit.a);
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
                  var4 = this.this$0;
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.studentDayLocationRecord(this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<java.lang.Boolean>, Unit>(this.$back) {
                  final Function1<java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<java.lang.Boolean> var1) {
                  }
               };
               var var6: <unrepresentable> = <unrepresentable>.INSTANCE;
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
                  if (var6 != null) {
                     var6.invoke(var5);
                  }
               } else if (var5 is Result.NoNet && var6 != null) {
                  var6.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun studentTask(back: (StudentTaskModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<StudentTaskModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.studentTask(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var8: Result = var1 as Result;
               var5 = new Function1<Result.Success<StudentTaskModel>, Unit>(this.$back) {
                  final Function1<StudentTaskModel, Unit> $back;

                  public final void invoke(@NotNull Result.Success<StudentTaskModel> var1) {
                  }
               };
               if (var8 is Result.NoData) {
                  var var12: Result.NoData = var8 as Result.NoData;
                  (var8 as Result.NoData).setDrawable(null);
                  var12.setText(null);
               }

               var var3: Boolean = var8 is Result.Success;
               if (var8 is Result.Success) {
                  (var8 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var8);
               if (var3) {
                  var var10: Result.Success = var8 as Result.Success;
                  (var8 as Result.Success).getData();
                  var10.setDismissLoading(true);
                  var5.invoke(var8);
               } else if (var8 !is Result.Error) {
                  var3 = var8 is Result.NoNet;
               }

               return Unit.a;
            }
         }, 15, null
      );
   }

   public fun studentView(back: (TodayPopupModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this, null, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<TodayPopupModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.studentView(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<TodayPopupModel>, Unit>(this.$back) {
                  final Function1<TodayPopupModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<TodayPopupModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var7: Function1 = new Function1<Result.Error<TodayPopupModel>, Unit>(this.$back) {
                  final Function1<TodayPopupModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<TodayPopupModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(null);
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
         }, 15, null
      );
   }

   public fun updatePlanReadStatus(planId: String) {
      Intrinsics.g(var1, "planId");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("id", var1)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
            Object L$0;
            int label;
            final HomeViewModel this$0;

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
               var var5: Result.NoData = (Result.NoData)IntrinsicsKt.d();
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.updatePlanReadStatus(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var8: Result = var1 as Result;
               if (var1 as Result is Result.NoData) {
                  var5 = var8 as Result.NoData;
                  (var8 as Result.NoData).setDrawable(null);
                  var5.setText(null);
               }

               var var3: Boolean = var8 is Result.Success;
               if (var8 is Result.Success) {
                  (var8 as Result.Success).setDismissLoading(true);
               }

               ((BaseViewModel)var4).setLiveData("state_livedata_key", var8);
               if (var3) {
                  (var8 as Result.Success).getData();
               } else if (var8 !is Result.Error) {
                  var3 = var8 is Result.NoNet;
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun updateProtocolState(back: () -> Unit) {
      Intrinsics.g(var1, "back");
      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{TuplesKt.a("studentId", TPSKVExtKt.getUserId(TPSKV.INSTANCE))},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function0<Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.updateProtocolState(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function0<Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var12: <unrepresentable> = <unrepresentable>.INSTANCE;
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
                  if (var12 != null) {
                     var12.invoke(var5);
                  }
               } else if (var5 is Result.NoNet && var12 != null) {
                  var12.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun updateStudentPlaning(planId: String, moduleType: Int, title: String?, back: (String?, Boolean) -> Unit) {
      Intrinsics.g(var1, "planId");
      Intrinsics.g(var4, "back");
      var var6: Pair = TuplesKt.a("planId", var1);
      var var5: Pair = TuplesKt.a("modelCode", var2);
      var1 = var3;
      if (var3 == null) {
         var1 = "";
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{var6, var5, TuplesKt.a("modelName", var1)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var4, null) {
            final Function2<java.lang.String, java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.updateStudentPlaning(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var var9: Result = var1 as Result;
               var5 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function2<java.lang.String, java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var12: Function1 = new Function1<Result.Error<Object>, Unit>(this.$back) {
                  final Function2<java.lang.String, java.lang.Boolean, Unit> $back;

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

   public fun uploadOral(isShowLoading: Boolean, back: (Boolean, Result<Any>?) -> Unit) {
      Intrinsics.g(var2, "back");
      SpokenLogUtils.INSTANCE
         .putUpOralReadStatus(
            new Function2<java.lang.Boolean, java.util.Map<java.lang.String, Object>, Unit>(this, var1, var2) {
               final Function2<java.lang.Boolean, Result<? extends Object>, Unit> $back;
               final boolean $isShowLoading;
               final HomeViewModel this$0;

               {
                  super(2);
                  this.this$0 = var1;
                  this.$isShowLoading = var2;
                  this.$back = var3;
               }

               public final void invoke(boolean var1, @Nullable java.util.Map<java.lang.String, Object> var2) {
                  var var3: java.lang.Boolean = java.lang.Boolean.TRUE;
                  var var7: Unit;
                  if (var2 != null) {
                     var var4: HomeViewModel = this.this$0;
                     var1 = this.$isShowLoading;
                     var var5: Function2 = this.$back;
                     if (var2.isEmpty() xor true) {
                        var2.put("oralLevel", HomeViewModel.access$getCurrentCacheOralLeve(var4));
                        BaseViewModel.execute$default(
                           var4, null, false, var1, var2, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(var4, var5, null) {
                              final Function2<java.lang.Boolean, Result<? extends Object>, Unit> $back;
                              Object L$0;
                              int label;
                              final HomeViewModel this$0;

                              @Nullable
                              public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
                                 return null;
                              }

                              @Nullable
                              public final Object invokeSuspend(@NotNull Object var1) {
                                 return null;
                              }
                           }, 1, null
                        );
                     } else {
                        var5.invoke(var3, null);
                     }

                     var7 = Unit.a;
                  } else {
                     var7 = null;
                  }

                  if (var7 == null) {
                     this.$back.invoke(java.lang.Boolean.TRUE, null);
                  }
               }
            }
         );
   }

   public fun uploadReadInfo(isShowLoading: Boolean, back: () -> Unit) {
      Intrinsics.g(var2, "back");
      if (!TextUtils.isEmpty(TPSKV.INSTANCE.getEnBookReadLog(TPSKV.INSTANCE))) {
         this.uploadReadBookLog(var1, EnBookLogUtilsKt.getLocalReadLog());
      }

      uploadOral$default(this, false, new Function2<java.lang.Boolean, Result<? extends Object>, Unit>(var1, var2) {
         final Function0<Unit> $back;
         final boolean $isShowLoading;

         {
            super(2);
            this.$isShowLoading = var1;
            this.$back = var2;
         }

         public final void invoke(boolean var1, @Nullable Result<? extends Object> var2) {
            if (var1) {
               BookUtils.j();
               var var5: RealmUtil = RealmUtil.getInstance();
               var var4: TPSKV = TPSKV.INSTANCE;
               var5.delReadSpokenStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
               TPSKVExtKt.delReadSpokenPass(var4);
               LDBus.INSTANCE.sendSpecial("action.home_get_gold_info", "");
            } else {
               if (var2 is Result.Success && this.$isShowLoading) {
                  var var6: java.lang.String = (var2 as Result.Success).getMessage();
                  if (var6 != null) {
                     UIExtsKt.globalToast$default(var6, 0, 2, null);
                  }
               }

               var var7: RealmResults = RealmUtil.getInstance().checkOralStatus(TPSKVExtKt.getUserId(TPSKV.INSTANCE));
               var var3: Boolean;
               if (var7 != null && !var7.isEmpty()) {
                  var3 = false;
               } else {
                  var3 = true;
               }

               if (!var3) {
                  BookUtils.e(0, var7);
               }
            }

            this.$back.invoke();
         }
      }, 1, null);
   }

   public fun userSelectPlannerTask(moduleType: Int, title: String?, back: (String?, Boolean) -> Unit) {
      Intrinsics.g(var3, "back");
      var var5: Pair = TuplesKt.a("modelCode", var1);
      var var4: java.lang.String = var2;
      if (var2 == null) {
         var4 = "";
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{var5, TuplesKt.a("modelName", var4)},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var3, null) {
            final Function2<java.lang.String, java.lang.Boolean, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var var6: HomeRepository = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (RequestBody)var6.userSelectPlannerTask(var1, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<Object>, Unit>(this.$back) {
                  final Function2<java.lang.String, java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Success<Object> var1) {
                  }
               };
               var var7: Function1 = new Function1<Result.Error<Object>, Unit>(this.$back) {
                  final Function2<java.lang.String, java.lang.Boolean, Unit> $back;

                  public final void invoke(@NotNull Result.Error<Object> var1) {
                  }
               };
               if (var5 is Result.NoData) {
                  var var12: Result.NoData = var5 as Result.NoData;
                  (var5 as Result.NoData).setDrawable(null);
                  var12.setText(null);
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
                  var7.invoke(var5);
               } else if (var5 is Result.NoNet) {
                  var7.invoke(new Result.Error(null, null, null, -1001L, 7, null));
               }

               return Unit.a;
            }
         },
         7,
         null
      );
   }

   public fun versionGet(back: (GetVersionInfoModel?) -> Unit) {
      Intrinsics.g(var1, "back");
      var var4: Pair = TuplesKt.a("version", java.lang.String.valueOf(AppManagerKt.getTpVersionCode()));
      var var2: java.lang.String;
      if (AppUtils.isAppDebug()) {
         var2 = "1";
      } else {
         var2 = "0";
      }

      var var3: java.lang.String;
      var var5: Pair;
      var var6: TPSKV;
      label24: {
         var5 = TuplesKt.a("isDebug", var2);
         var6 = TPSKV.INSTANCE;
         var var8: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
         if (var8 != null) {
            if (!AppManagerKt.isInternationChannel() && var8.getStudentType() == 2) {
               var2 = "tpschool00";
            } else {
               var2 = AppManagerKt.getChannel();
            }

            var3 = var2;
            if (var2 != null) {
               break label24;
            }
         }

         var3 = AppManagerKt.getChannel();
      }

      BaseViewModel.execute$default(
         this,
         null,
         false,
         false,
         new Pair[]{var4, var5, TuplesKt.a("releaseChannel", var3), TuplesKt.a("productPower", var6.getProductType())},
         new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, var1, null) {
            final Function1<GetVersionInfoModel, Unit> $back;
            Object L$0;
            int label;
            final HomeViewModel this$0;

            {
               super(3, var3);
               this.this$0 = var1;
               this.$back = var2;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
               var var4: Function3 = new <anonymous constructor>(this.this$0, this.$back, var3);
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
                  var1 = HomeViewModel.access$getHomeRepository$p(this.this$0);
                  this.L$0 = var4;
                  this.label = 1;
                  var1 = (HomeRepository)var1.versionGet(var6, this);
                  if (var1 === var5) {
                     return var5;
                  }
               }

               var5 = var1 as Result;
               var var9: Function1 = new Function1<Result.Success<GetVersionInfoModel>, Unit>(this.$back) {
                  final Function1<GetVersionInfoModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Success<GetVersionInfoModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
                  }
               };
               var var12: Function1 = new Function1<Result.Error<GetVersionInfoModel>, Unit>(this.$back) {
                  final Function1<GetVersionInfoModel, Unit> $back;

                  {
                     super(1);
                     this.$back = var1;
                  }

                  public final void invoke(@NotNull Result.Error<GetVersionInfoModel> var1) {
                     Intrinsics.g(var1, "it");
                     this.$back.invoke(var1.getData());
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

   companion object Companion private constructor() {
      public const val ETI_GAME_LABEL: String
      public const val ETI_GAME_URL: String
      public const val ETI_STUDY_INFO: String
      public const val HOMEWORK_DIALOG_DATA: String
      public const val STU_ETI_STAGE: String
      public const val UPLOAD_BOOK_READ_LOG: String

   }
}
