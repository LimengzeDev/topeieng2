package com.tpln.crashlib.bandage.utils

import android.app.Application
import android.content.Context
import android.util.Log
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.FileUtilKt
import com.tpln.crashlib.bandage.CrashTPSKVExtKt
import com.tpln.crashlib.bandage.entity.OSSAuthMode
import com.tpln.crashlib.bandage.service.CrashService
import com.tpln.crashlib.tool.ToolFileUtils
import com.tpln.network.entity.BaseModel
import com.tpln.network.entity.BaseModelKt
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Success
import com.tpln.network.retrofit.RetrofitToolFactory
import com.tpln.network.retrofit.RetrofitToolFactory.Companion
import com.tpln.upload.oss.AliyunOssUploadHelper
import com.tpln.upload.oss.AliyunOssUploadHelper.onResultListener
import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainCoroutineDispatcher
import okhttp3.MediaType
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable
import org.json.JSONObject

public final val appId: Int by LazyKt.b(<unrepresentable>.INSTANCE)
   public final get() {
      return (appId$delegate.getValue() as java.lang.Number).intValue();
   }


public fun crashReport(jsonObj: JSONObject) {
   Intrinsics.g(var0, "jsonObj");
   BuildersKt.d(
      CoroutineScopeKt.a(Dispatchers.b()),
      null,
      null,
      new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
         var0, Companion.getInstance$default(RetrofitToolFactory.Companion, null, 1, null).getService(CrashService.class) as CrashService, null
      ) {
         final JSONObject $jsonObj;
         final CrashService $service;
         int label;

         {
            super(2, var3);
            this.$jsonObj = var1;
            this.$service = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$jsonObj, this.$service, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var10000: Exception;
            label69: {
               var var4: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.b(var1);
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label69;
                  }
               } else {
                  ResultKt.b(var1);

                  var var16: CrashService;
                  try {
                     var1 = RequestBody.Companion;
                     var16 = this.$jsonObj.toString();
                     Intrinsics.f(var16, "jsonObj.toString()");
                     var var11: RequestBody = var1.create((java.lang.String)var16, MediaType.Companion.parse("application/json; charset=utf-8"));
                     var16 = this.$service;
                     this.label = 1;
                     var16 = (CrashService)var16.crashReport(var11, this);
                  } catch (Exception var7) {
                     var10000 = var7;
                     break label69;
                  }

                  var1 = var16;
                  if (var16 === var4) {
                     return var4;
                  }
               }

               try {
                  var1 = var1;
                  if (var1.getCode() == 0L) {
                     Log.d("shuju", java.lang.String.valueOf(var1.getData()));
                     return Unit.a;
                  }
               } catch (Exception var9) {
                  var10000 = var9;
                  break label69;
               }

               var var17: java.lang.String;
               try {
                  var17 = var1.getMessage();
               } catch (Exception var6) {
                  var10000 = var6;
                  break label69;
               }

               var var13: java.lang.String = var17;
               if (var17 == null) {
                  var13 = "";
               }

               try {
                  Log.e("shuju,error", var13);
                  return Unit.a;
               } catch (Exception var5) {
                  var10000 = var5;
               }
            }

            var10000.printStackTrace();
            return Unit.a;
         }
      },
      3,
      null
   );
}

public fun getBandageListFromNet() {
   var var0: java.lang.String = TPSKV.INSTANCE.getProductType();
   var var1: JSONObject = new JSONObject();
   var1.put("appId", getAppId());
   var1.put("channel", AppManagerKt.getChannel());
   var1.put("versionType", var0);
   var1.put("version", AppManagerKt.getTPVersionCode());
   var var2: okhttp3.RequestBody.Companion = RequestBody.Companion;
   var var4: java.lang.String = var1.toString();
   Intrinsics.f(var4, "jsonObj.toString()");
   BuildersKt.d(
      CoroutineScopeKt.a(Dispatchers.b()),
      null,
      null,
      new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
         Companion.getInstance$default(RetrofitToolFactory.Companion, null, 1, null).getService(CrashService.class) as CrashService,
         var2.create(var4, MediaType.Companion.parse("application/json; charset=utf-8")),
         null
      ) {
         final RequestBody $reqBody;
         final CrashService $service;
         int label;

         {
            super(2, var3);
            this.$service = var1;
            this.$reqBody = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$service, this.$reqBody, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var10000: Exception;
            label91: {
               var var5: Any = IntrinsicsKt.d();
               if (this.label != 0) {
                  if (this.label != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  try {
                     ResultKt.b(var1);
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label91;
                  }
               } else {
                  ResultKt.b(var1);

                  var var18: CrashService;
                  try {
                     var18 = this.$service;
                     var1 = this.$reqBody;
                     this.label = 1;
                     var18 = (CrashService)var18.getCrashList(var1, this);
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label91;
                  }

                  var1 = var18;
                  if (var18 === var5) {
                     return var5;
                  }
               }

               var var20: java.util.Map;
               label95: {
                  try {
                     var1 = var1;
                     if (var1.getCode() == 0L) {
                        var20 = var1.getData() as java.util.Map;
                        break label95;
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     break label91;
                  }

                  try {
                     var19 = var1.getMessage();
                  } catch (Exception var9) {
                     var10000 = var9;
                     break label91;
                  }

                  var var15: java.lang.String = var19;
                  if (var19 == null) {
                     var15 = "";
                  }

                  try {
                     Log.e("shuju,error", var15);
                     return Unit.a;
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label91;
                  }
               }

               var var17: Boolean;
               var17 = true;
               label63:
               if (var20 != null) {
                  label61: {
                     try {
                        if (var20.isEmpty()) {
                           break label61;
                        }
                     } catch (Exception var7) {
                        var10000 = var7;
                        break label91;
                     }

                     var17 = false;
                     break label63;
                  }

                  var17 = true;
               }

               if (var17) {
                  return Unit.a;
               }

               try {
                  CrashPortrayHelper.INSTANCE.setBandageExceptions(var20);
                  CrashTPSKVExtKt.setCrashData(TPSKV.INSTANCE, var20);
                  Log.d("shuju", java.lang.String.valueOf(var1.getData()));
                  return Unit.a;
               } catch (Exception var6) {
                  var10000 = var6;
               }
            }

            var10000.printStackTrace();
            return Unit.a;
         }
      },
      3,
      null
   );
}

public fun getUploadOssToken(onSuccess: (OSSAuthMode?) -> Unit, onFailure: (Exception) -> Unit) {
   Intrinsics.g(var0, "onSuccess");
   Intrinsics.g(var1, "onFailure");
   BuildersKt.d(
      CoroutineScopeKt.a(Dispatchers.b()),
      null,
      null,
      new Function2<CoroutineScope, Continuation<? super Unit>, Object>(
         Companion.getInstance$default(RetrofitToolFactory.Companion, null, 1, null).getService(CrashService.class) as CrashService, var1, var0, null
      ) {
         final Function1<Exception, Unit> $onFailure;
         final Function1<OSSAuthMode, Unit> $onSuccess;
         final CrashService $service;
         int label;

         {
            super(2, var4);
            this.$service = var1;
            this.$onFailure = var2;
            this.$onSuccess = var3;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$service, this.$onFailure, this.$onSuccess, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var10000: Exception;
            label83: {
               var var4: Any;
               label84: {
                  var4 = IntrinsicsKt.d();
                  if (this.label != 0) {
                     if (this.label != 1) {
                        if (this.label != 2) {
                           if (this.label != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.b(var1);
                              return Unit.a;
                           } catch (Exception var6) {
                              var10000 = var6;
                              break label83;
                           }
                        }

                        try {
                           ResultKt.b(var1);
                           break label84;
                        } catch (Exception var11) {
                           var10000 = var11;
                           break label83;
                        }
                     }

                     try {
                        ResultKt.b(var1);
                     } catch (Exception var10) {
                        var10000 = var10;
                        break label83;
                     }
                  } else {
                     ResultKt.b(var1);

                     var var3: Any;
                     try {
                        var1 = this.$service;
                        this.label = 1;
                        var3 = var1.getUploadOssToken(this);
                     } catch (Exception var9) {
                        var10000 = var9;
                        break label83;
                     }

                     var1 = (CrashService)var3;
                     if (var3 === var4) {
                        return var4;
                     }
                  }

                  var var18: Any;
                  try {
                     var var14: BaseModel = var1 as BaseModel;
                     this.label = 2;
                     var18 = BaseModelKt.executeResponse$default(var14, null, null, this, 3, null);
                  } catch (Exception var8) {
                     var10000 = var8;
                     break label83;
                  }

                  var1 = (CrashService)var18;
                  if (var18 === var4) {
                     return var4;
                  }
               }

               try {
                  var var5: Result = var1 as Result;
                  if (var1 as Result is Success) {
                     var var17: MainCoroutineDispatcher = Dispatchers.c();
                     var var20: Function2 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, this.$onSuccess, null) {
                        final Function1<OSSAuthMode, Unit> $onSuccess;
                        final Result<OSSAuthMode> $result;
                        int label;

                        {
                           super(2, var3);
                           this.$result = var1;
                           this.$onSuccess = var2;
                        }

                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                           return new <anonymous constructor>(this.$result, this.$onSuccess, var2);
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
                              if ((this.$result as Success).getData() as OSSAuthMode != null) {
                                 this.$onSuccess.invoke((this.$result as Success).getData());
                                 var1 = Unit.a;
                              } else {
                                 var1 = null;
                              }

                              return var1;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     };
                     this.label = 3;
                     if (BuildersKt.g(var17, var20, this) === var4) {
                        return var4;
                     }

                     return Unit.a;
                  }
               } catch (Exception var12) {
                  var10000 = var12;
                  break label83;
               }

               try {
                  this.$onFailure.invoke(new Exception("获取上传token失败"));
                  return Unit.a;
               } catch (Exception var7) {
                  var10000 = var7;
               }
            }

            var10000.printStackTrace();
            this.$onFailure.invoke(var10000);
            return Unit.a;
         }
      },
      3,
      null
   );
}

public fun uploadCrashLog(crashFilePath: String, version: Int, dataTime: Long) {
   Intrinsics.g(var0, "crashFilePath");
   getUploadOssToken(new Function1<OSSAuthMode, Unit>(var1, var2, var0) {
      final java.lang.String $crashFilePath;
      final long $dataTime;
      final int $version;

      {
         super(1);
         this.$version = var1;
         this.$dataTime = var2;
         this.$crashFilePath = var4;
      }

      public final void invoke(@Nullable OSSAuthMode var1) {
         CoroutineScopeUtil.launchIO(new Function0<Unit>(var1, this.$version, this.$dataTime, this.$crashFilePath) {
            final java.lang.String $crashFilePath;
            final long $dataTime;
            final OSSAuthMode $ossAuthMode;
            final int $version;

            {
               super(0);
               this.$ossAuthMode = var1;
               this.$version = var2;
               this.$dataTime = var3;
               this.$crashFilePath = var5;
            }

            public final void invoke() {
               var var6: SimpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA);
               var var7: SimpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.CHINA);
               var var8: AliyunOssUploadHelper = AliyunOssUploadHelper.getInstance();
               var var1: Application = AppManagerKt.getApplication();
               Intrinsics.d(var1);
               var var9: Context = var1.getApplicationContext();
               var var11: java.lang.String;
               if (this.$ossAuthMode != null) {
                  var11 = this.$ossAuthMode.getEndpoint();
               } else {
                  var11 = null;
               }

               var var14: java.lang.String;
               if (this.$ossAuthMode != null) {
                  var14 = this.$ossAuthMode.getAccessKeyId();
               } else {
                  var14 = null;
               }

               var var16: java.lang.String;
               if (this.$ossAuthMode != null) {
                  var16 = this.$ossAuthMode.getAccessKeySecret();
               } else {
                  var16 = null;
               }

               var var18: java.lang.String;
               if (this.$ossAuthMode != null) {
                  var18 = this.$ossAuthMode.getSecurityToken();
               } else {
                  var18 = null;
               }

               var8.initOssConfig(var9, var11, var14, var16, var18);
               var var17: AliyunOssUploadHelper = AliyunOssUploadHelper.getInstance();
               var var13: java.lang.String;
               if (this.$ossAuthMode != null) {
                  var13 = this.$ossAuthMode.getBucket();
               } else {
                  var13 = null;
               }

               var var19: StringBuilder = new StringBuilder();
               var19.append("crashLog/");
               var var20: Application = AppManagerKt.getApplication();
               var14 = null;
               if (var20 != null) {
                  var14 = var20.getPackageName();
               }

               var19.append(var14);
               var19.append('/');
               var19.append(this.$version);
               var19.append('/');
               var19.append(TPSKV.INSTANCE.getStudentId());
               var19.append('/');
               var19.append(var6.format(java.lang.Long.valueOf(this.$dataTime)));
               var19.append('/');
               var19.append(var7.format(java.lang.Long.valueOf(this.$dataTime)));
               var19.append('/');
               var19.append(new File(this.$crashFilePath).getName());
               var17.upLoadFile(var13, var19.toString(), this.$crashFilePath, "text/plain;charset=utf-8", new onResultListener() {
                  public void onFail(@Nullable java.lang.String var1, @Nullable java.lang.String var2) {
                     var var3: StringBuilder = new StringBuilder();
                     var3.append("上传失败，err = ");
                     var3.append(var2);
                     Log.e("shuju", var3.toString());
                  }

                  public void onSuccess(@Nullable java.lang.String var1, @Nullable java.lang.String var2) {
                     var var3: StringBuilder = new StringBuilder();
                     var3.append("上传成功,localPath=");
                     var3.append(var1);
                     var3.append(",objectName=");
                     var3.append(var2);
                     Log.e("shuju", var3.toString());
                     var1 = ToolFileUtils.getCrashLogPath(AppManagerKt.getApplication());
                     Intrinsics.f(var1, "getCrashLogPath(application)");
                     FileUtilKt.deleteFileByPath(var1);
                  }

                  public void onprogress(@Nullable java.lang.String var1) {
                     var var2: StringBuilder = new StringBuilder();
                     var2.append("上传进度，progress = ");
                     var2.append(var1);
                     Log.e("shuju", var2.toString());
                  }
               });
            }
         });
      }
   }, <unrepresentable>.INSTANCE);
}

