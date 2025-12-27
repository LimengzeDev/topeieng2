package com.tpln.network.entity

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public const val JSON_PARSE_ERROR: Long = -1000L
public const val NET_ERROR: Long = -1001L

public suspend fun <T : Any> BaseModel<T>.doError(errorBlock: ((CoroutineScope, String?, Continuation<Unit>) -> Any?)?): BaseModel<T> {
   return CoroutineScopeKt.e(new Function2<CoroutineScope, Continuation<? super BaseModel<T>>, Object>(var1, var0, null) {
      final Function3<CoroutineScope, java.lang.String, Continuation<? super Unit>, Object> $errorBlock;
      final BaseModel<T> $this_doError;
      private Object L$0;
      int label;

      {
         super(2, var3);
         this.$errorBlock = var1;
         this.$this_doError = var2;
      }

      @NotNull
      public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$errorBlock, this.$this_doError, var2);
         var3.L$0 = var1;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super BaseModel<T>> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
      }

      @Nullable
      public final Object invokeSuspend(@NotNull Object var1) {
         var var3: Any = IntrinsicsKt.d();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.b(var1);
         } else {
            ResultKt.b(var1);
            var1 = this.L$0 as CoroutineScope;
            var var4: Function3 = this.$errorBlock;
            if (this.$errorBlock != null) {
               var var5: java.lang.String = this.$this_doError.getMessage();
               this.label = 1;
               if (var4.invoke(var1, var5, this) === var3) {
                  return var3;
               }
            }
         }

         return this.$this_doError;
      }
   }, var2);
}

@JvmSynthetic
fun `doError$default`(var0: BaseModel, var1: Function3, var2: Continuation, var3: Int, var4: Any): Any {
   if ((var3 and 1) != 0) {
      var1 = null;
   }

   return doError(var0, var1, var2);
}

public suspend fun <T : Any> BaseModel<T>.doSuccess(successBlock: ((CoroutineScope, T?, Continuation<Unit>) -> Any?)?): BaseModel<T> {
   return CoroutineScopeKt.e(new Function2<CoroutineScope, Continuation<? super BaseModel<T>>, Object>(var1, var0, null) {
      final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
      final BaseModel<T> $this_doSuccess;
      private Object L$0;
      int label;

      {
         super(2, var3);
         this.$successBlock = var1;
         this.$this_doSuccess = var2;
      }

      @NotNull
      public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
         var var3: Function2 = new <anonymous constructor>(this.$successBlock, this.$this_doSuccess, var2);
         var3.L$0 = var1;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super BaseModel<T>> var2) {
         return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
      }

      @Nullable
      public final Object invokeSuspend(@NotNull Object var1) {
         var var3: Any = IntrinsicsKt.d();
         if (this.label != 0) {
            if (this.label != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.b(var1);
         } else {
            ResultKt.b(var1);
            var var5: CoroutineScope = this.L$0 as CoroutineScope;
            var var4: Function3 = this.$successBlock;
            if (this.$successBlock != null) {
               var1 = this.$this_doSuccess.getData();
               this.label = 1;
               if (var4.invoke(var5, var1, this) === var3) {
                  return var3;
               }
            }
         }

         return this.$this_doSuccess;
      }
   }, var2);
}

@JvmSynthetic
fun `doSuccess$default`(var0: BaseModel, var1: Function3, var2: Continuation, var3: Int, var4: Any): Any {
   if ((var3 and 1) != 0) {
      var1 = null;
   }

   return doSuccess(var0, var1, var2);
}

public suspend fun <T : Any> BaseModel<T>.executeResponse(
   successBlock: ((CoroutineScope, T?, Continuation<Unit>) -> Any?)?,
   errorBlock: ((CoroutineScope, Continuation<Unit>) -> Any?)?
): Result<T> {
   return CoroutineScopeKt.e(
      new Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object>(var0, var1, var2, null) {
         final Function2<CoroutineScope, Continuation<? super Unit>, Object> $errorBlock;
         final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
         final BaseModel<T> $this_executeResponse;
         private Object L$0;
         int label;

         {
            super(2, var4);
            this.$this_executeResponse = var1;
            this.$successBlock = var2;
            this.$errorBlock = var3;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_executeResponse, this.$successBlock, this.$errorBlock, var2);
            var3.L$0 = var1;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Result<? extends T>> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var5: Any = IntrinsicsKt.d();
            if (this.label != 0) {
               if (this.label == 1) {
                  ResultKt.b(var1);
                  return new Result.Success(null, this.$this_executeResponse.getMessage(), 1, null);
               }

               if (this.label == 2) {
                  ResultKt.b(var1);
                  return new Result.NoData(null, null, this.$this_executeResponse.getMessage(), 3, null);
               }

               if (this.label == 3) {
                  ResultKt.b(var1);
                  return new Result.Success(this.$this_executeResponse.getData(), null, 2, null);
               }

               if (this.label == 4) {
                  ResultKt.b(var1);
                  return new Result.Success<>(this.$this_executeResponse.getData(), this.$this_executeResponse.getMessage());
               }

               if (this.label != 5) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.b(var1);
            } else {
               ResultKt.b(var1);
               var1 = this.L$0 as CoroutineScope;
               if (this.$this_executeResponse.getCode() == 0L) {
                  if (this.$this_executeResponse.getData() == null) {
                     var var17: Function3 = this.$successBlock;
                     if (this.$successBlock != null) {
                        var var14: Any = this.$this_executeResponse.getData();
                        this.label = 1;
                        if (var17.invoke(var1, var14, this) === var5) {
                           return var5;
                        }
                     }

                     return new Result.Success(null, this.$this_executeResponse.getMessage(), 1, null);
                  }

                  if (this.$this_executeResponse.getData() is java.util.List) {
                     if ((this.$this_executeResponse.getData() as java.util.List).isEmpty()) {
                        var var13: Function3 = this.$successBlock;
                        if (this.$successBlock != null) {
                           var var16: Any = this.$this_executeResponse.getData();
                           this.label = 2;
                           if (var13.invoke(var1, var16, this) === var5) {
                              return var5;
                           }
                        }

                        return new Result.NoData(null, null, this.$this_executeResponse.getMessage(), 3, null);
                     }

                     var var12: Function3 = this.$successBlock;
                     if (this.$successBlock != null) {
                        var var15: Any = this.$this_executeResponse.getData();
                        this.label = 3;
                        if (var12.invoke(var1, var15, this) === var5) {
                           return var5;
                        }
                     }

                     return new Result.Success(this.$this_executeResponse.getData(), null, 2, null);
                  }

                  var var7: Function3 = this.$successBlock;
                  if (this.$successBlock != null) {
                     var var11: Any = this.$this_executeResponse.getData();
                     this.label = 4;
                     if (var7.invoke(var1, var11, this) === var5) {
                        return var5;
                     }
                  }

                  return new Result.Success<>(this.$this_executeResponse.getData(), this.$this_executeResponse.getMessage());
               }

               var var6: Function2 = this.$errorBlock;
               if (this.$errorBlock != null) {
                  this.label = 5;
                  if (var6.invoke(var1, this) === var5) {
                     return var5;
                  }
               }
            }

            return new Result.Error(
               null, this.$this_executeResponse.getMessage(), this.$this_executeResponse.getData(), this.$this_executeResponse.getCode(), 1, null
            );
         }
      },
      var3
   );
}

@JvmSynthetic
fun `executeResponse$default`(var0: BaseModel, var1: Function3, var2: Function2, var3: Continuation, var4: Int, var5: Any): Any {
   if ((var4 and 1) != 0) {
      var1 = null;
   }

   if ((var4 and 2) != 0) {
      var2 = null;
   }

   return executeResponse(var0, var1, var2, var3);
}

public suspend fun <T : Any> BaseModel<T>.executeResponseSpecial(
   successBlock: ((CoroutineScope, T?, Continuation<Unit>) -> Any?)?,
   errorBlock: ((CoroutineScope, Continuation<Unit>) -> Any?)?,
   otherResult: ((CoroutineScope, BaseModel<Any>, Continuation<Unit>) -> Any?)?
): Result<T> {
   return CoroutineScopeKt.e(
      new Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object>(var0, var1, var3, var2, null) {
         final Function2<CoroutineScope, Continuation<? super Unit>, Object> $errorBlock;
         final Function3<CoroutineScope, BaseModel<Object>, Continuation<? super Unit>, Object> $otherResult;
         final Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
         final BaseModel<T> $this_executeResponseSpecial;
         private Object L$0;
         int label;

         {
            super(2, var5);
            this.$this_executeResponseSpecial = var1;
            this.$successBlock = var2;
            this.$otherResult = var3;
            this.$errorBlock = var4;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_executeResponseSpecial, this.$successBlock, this.$otherResult, this.$errorBlock, var2);
            var3.L$0 = var1;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Result<? extends T>> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            label111: {
               var var4: CoroutineScope;
               var var5: Any;
               label164: {
                  label165: {
                     label166: {
                        label167: {
                           var5 = IntrinsicsKt.d();
                           switch (this.label) {
                              case 0:
                                 ResultKt.b(var1);
                                 var1 = this.L$0 as CoroutineScope;
                                 if (this.$this_executeResponseSpecial.getCode() != 0L) {
                                    var var27: Function2 = this.$errorBlock;
                                    var4 = var1;
                                    if (this.$errorBlock != null) {
                                       this.L$0 = var1;
                                       this.label = 9;
                                       var4 = var1;
                                       if (var27.invoke(var1, this) === var5) {
                                          return var5;
                                       }
                                    }
                                    break label164;
                                 }

                                 if (this.$this_executeResponseSpecial.getData() != null) {
                                    if (this.$this_executeResponseSpecial.getData() !is java.util.List) {
                                       var var25: Function3 = this.$successBlock;
                                       var4 = var1;
                                       if (this.$successBlock != null) {
                                          var var31: Any = this.$this_executeResponseSpecial.getData();
                                          this.L$0 = var1;
                                          this.label = 7;
                                          var4 = var1;
                                          if (var25.invoke(var1, var31, this) === var5) {
                                             return var5;
                                          }
                                       }
                                       break label165;
                                    }

                                    if (!(this.$this_executeResponseSpecial.getData() as java.util.List).isEmpty()) {
                                       var var30: Function3 = this.$successBlock;
                                       var4 = var1;
                                       if (this.$successBlock != null) {
                                          var var23: Any = this.$this_executeResponseSpecial.getData();
                                          this.L$0 = var1;
                                          this.label = 5;
                                          var4 = var1;
                                          if (var30.invoke(var1, var23, this) === var5) {
                                             return var5;
                                          }
                                       }
                                       break label166;
                                    }

                                    var var29: Function3 = this.$successBlock;
                                    var4 = var1;
                                    if (this.$successBlock != null) {
                                       var var21: Any = this.$this_executeResponseSpecial.getData();
                                       this.L$0 = var1;
                                       this.label = 3;
                                       var4 = var1;
                                       if (var29.invoke(var1, var21, this) === var5) {
                                          return var5;
                                       }
                                    }
                                    break label167;
                                 }

                                 var var6: Function3 = this.$successBlock;
                                 var4 = var1;
                                 if (this.$successBlock != null) {
                                    var var7: Any = this.$this_executeResponseSpecial.getData();
                                    this.L$0 = var1;
                                    this.label = 1;
                                    var4 = var1;
                                    if (var6.invoke(var1, var7, this) === var5) {
                                       return var5;
                                    }
                                 }
                                 break;
                              case 1:
                                 var4 = this.L$0 as CoroutineScope;
                                 ResultKt.b(var1);
                                 break;
                              case 2:
                                 ResultKt.b(var1);
                                 return new Result.Success(null, this.$this_executeResponseSpecial.getMessage(), 1, null);
                              case 3:
                                 var4 = this.L$0 as CoroutineScope;
                                 ResultKt.b(var1);
                                 break label167;
                              case 4:
                                 ResultKt.b(var1);
                                 return new Result.NoData(null, null, this.$this_executeResponseSpecial.getMessage(), 3, null);
                              case 5:
                                 var4 = this.L$0 as CoroutineScope;
                                 ResultKt.b(var1);
                                 break label166;
                              case 6:
                                 ResultKt.b(var1);
                                 return new Result.Success(this.$this_executeResponseSpecial.getData(), null, 2, null);
                              case 7:
                                 var4 = this.L$0 as CoroutineScope;
                                 ResultKt.b(var1);
                                 break label165;
                              case 8:
                                 ResultKt.b(var1);
                                 return new Result.Success<>(this.$this_executeResponseSpecial.getData(), this.$this_executeResponseSpecial.getMessage());
                              case 9:
                                 var4 = this.L$0 as CoroutineScope;
                                 ResultKt.b(var1);
                                 break label164;
                              case 10:
                                 ResultKt.b(var1);
                                 break label111;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var var20: Function3 = this.$otherResult;
                           if (this.$otherResult != null) {
                              var var9: BaseModel = new BaseModel(
                                 0L,
                                 null,
                                 this.$this_executeResponseSpecial.getTotalRows(),
                                 this.$this_executeResponseSpecial.getTablestore(),
                                 null,
                                 this.$this_executeResponseSpecial.getTimestampStr(),
                                 this.$this_executeResponseSpecial.getPath(),
                                 this.$this_executeResponseSpecial.getTimestamp(),
                                 this.$this_executeResponseSpecial.getHttpStatus(),
                                 this.$this_executeResponseSpecial.getSuccess(),
                                 this.$this_executeResponseSpecial.getExecuteTime(),
                                 this.$this_executeResponseSpecial.getCurrentTime(),
                                 19,
                                 null
                              );
                              this.L$0 = null;
                              this.label = 2;
                              if (var20.invoke(var4, var9, this) === var5) {
                                 return var5;
                              }
                           }

                           return new Result.Success(null, this.$this_executeResponseSpecial.getMessage(), 1, null);
                        }

                        var var22: Function3 = this.$otherResult;
                        if (this.$otherResult != null) {
                           var var11: BaseModel = new BaseModel(
                              0L,
                              null,
                              this.$this_executeResponseSpecial.getTotalRows(),
                              this.$this_executeResponseSpecial.getTablestore(),
                              null,
                              this.$this_executeResponseSpecial.getTimestampStr(),
                              this.$this_executeResponseSpecial.getPath(),
                              this.$this_executeResponseSpecial.getTimestamp(),
                              this.$this_executeResponseSpecial.getHttpStatus(),
                              this.$this_executeResponseSpecial.getSuccess(),
                              this.$this_executeResponseSpecial.getExecuteTime(),
                              this.$this_executeResponseSpecial.getCurrentTime(),
                              19,
                              null
                           );
                           this.L$0 = null;
                           this.label = 4;
                           if (var22.invoke(var4, var11, this) === var5) {
                              return var5;
                           }
                        }

                        return new Result.NoData(null, null, this.$this_executeResponseSpecial.getMessage(), 3, null);
                     }

                     var var24: Function3 = this.$otherResult;
                     if (this.$otherResult != null) {
                        var var12: BaseModel = new BaseModel(
                           0L,
                           null,
                           this.$this_executeResponseSpecial.getTotalRows(),
                           this.$this_executeResponseSpecial.getTablestore(),
                           null,
                           this.$this_executeResponseSpecial.getTimestampStr(),
                           this.$this_executeResponseSpecial.getPath(),
                           this.$this_executeResponseSpecial.getTimestamp(),
                           this.$this_executeResponseSpecial.getHttpStatus(),
                           this.$this_executeResponseSpecial.getSuccess(),
                           this.$this_executeResponseSpecial.getExecuteTime(),
                           this.$this_executeResponseSpecial.getCurrentTime(),
                           19,
                           null
                        );
                        this.L$0 = null;
                        this.label = 6;
                        if (var24.invoke(var4, var12, this) === var5) {
                           return var5;
                        }
                     }

                     return new Result.Success(this.$this_executeResponseSpecial.getData(), null, 2, null);
                  }

                  var var26: Function3 = this.$otherResult;
                  if (this.$otherResult != null) {
                     var var13: BaseModel = new BaseModel(
                        0L,
                        null,
                        this.$this_executeResponseSpecial.getTotalRows(),
                        this.$this_executeResponseSpecial.getTablestore(),
                        null,
                        this.$this_executeResponseSpecial.getTimestampStr(),
                        this.$this_executeResponseSpecial.getPath(),
                        this.$this_executeResponseSpecial.getTimestamp(),
                        this.$this_executeResponseSpecial.getHttpStatus(),
                        this.$this_executeResponseSpecial.getSuccess(),
                        this.$this_executeResponseSpecial.getExecuteTime(),
                        this.$this_executeResponseSpecial.getCurrentTime(),
                        19,
                        null
                     );
                     this.L$0 = null;
                     this.label = 8;
                     if (var26.invoke(var4, var13, this) === var5) {
                        return var5;
                     }
                  }

                  return new Result.Success<>(this.$this_executeResponseSpecial.getData(), this.$this_executeResponseSpecial.getMessage());
               }

               var var28: Function3 = this.$otherResult;
               if (this.$otherResult != null) {
                  var var14: BaseModel = new BaseModel(
                     0L,
                     null,
                     this.$this_executeResponseSpecial.getTotalRows(),
                     this.$this_executeResponseSpecial.getTablestore(),
                     null,
                     this.$this_executeResponseSpecial.getTimestampStr(),
                     this.$this_executeResponseSpecial.getPath(),
                     this.$this_executeResponseSpecial.getTimestamp(),
                     this.$this_executeResponseSpecial.getHttpStatus(),
                     this.$this_executeResponseSpecial.getSuccess(),
                     this.$this_executeResponseSpecial.getExecuteTime(),
                     this.$this_executeResponseSpecial.getCurrentTime(),
                     19,
                     null
                  );
                  this.L$0 = null;
                  this.label = 10;
                  if (var28.invoke(var4, var14, this) === var5) {
                     return var5;
                  }
               }
            }

            return new Result.Error(
               null,
               this.$this_executeResponseSpecial.getMessage(),
               this.$this_executeResponseSpecial.getData(),
               this.$this_executeResponseSpecial.getCode(),
               1,
               null
            );
         }
      },
      var4
   );
}

@JvmSynthetic
fun `executeResponseSpecial$default`(var0: BaseModel, var1: Function3, var2: Function2, var3: Function3, var4: Continuation, var5: Int, var6: Any): Any {
   if ((var5 and 1) != 0) {
      var1 = null;
   }

   if ((var5 and 2) != 0) {
      var2 = null;
   }

   if ((var5 and 4) != 0) {
      var3 = null;
   }

   return executeResponseSpecial(var0, var1, var2, var3, var4);
}

