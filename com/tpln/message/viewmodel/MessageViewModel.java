package com.tpln.message.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.message.R.string
import com.tpln.message.model.MsgTypeModel
import com.tpln.message.repository.MessageRepository
import com.tpln.message.util.ConvertExtKt
import com.tpln.message.util.SingleLiveData
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function3
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import okhttp3.RequestBody
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class MessageViewModel(msgRepository: MessageRepository) : BaseViewModel {
   private final val _errorState: SingleLiveData<Error<*>>
   private final val _unreadMsg: SingleLiveData<Success<MsgTypeModel>>
   public final val errorState: LiveData<Error<*>>
   private final val msgRepository: MessageRepository
   private final val responseError: MutableLiveData<Pair<Boolean, String?>>
   public final val unreadMsgList: LiveData<Success<MsgTypeModel>>

   fun MessageViewModel() {
      this(null, 1, null);
   }

   init {
      Intrinsics.g(var1, "msgRepository");
      super();
      this.msgRepository = var1;
      this.responseError = new MutableLiveData();
      var var2: SingleLiveData = new SingleLiveData();
      this._errorState = var2;
      this.errorState = ConvertExtKt.asLiveData(var2);
      var var3: SingleLiveData = new SingleLiveData();
      this._unreadMsg = var3;
      this.unreadMsgList = ConvertExtKt.asLiveData(var3);
   }

   public fun fetchMsgCount() {
      if (NetworkUtilsKt.isNetConnected()) {
         BaseViewModel.execute$default(
            this, string.data_isdoing, false, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
               Object L$0;
               int label;
               final MessageViewModel this$0;

               {
                  super(3, var2);
                  this.this$0 = var1;
               }

               @Nullable
               public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
                  return (new <anonymous constructor>(this.this$0, var3)).invokeSuspend(Unit.a);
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
                     var1 = MessageViewModel.access$getMsgRepository$p(this.this$0);
                     this.L$0 = var4;
                     this.label = 1;
                     var1 = (MessageRepository)var1.listUnreadCount(this);
                     if (var1 === var5) {
                        return var5;
                     }
                  }

                  var5 = var1 as Result;
                  var var8: <unrepresentable> = <unrepresentable>.INSTANCE;
                  if (var5 is Result.NoData) {
                     var var6: Result.NoData = var5 as Result.NoData;
                     (var5 as Result.NoData).setDrawable(null);
                     var6.setText(null);
                  }

                  var var3: Boolean = var5 is Result.Success;
                  if (var5 is Result.Success) {
                     (var5 as Result.Success).setDismissLoading(true);
                  }

                  ((BaseViewModel)var4).setLiveData("state_livedata_key", var5);
                  if (var3) {
                     var var10: Result.Success = var5 as Result.Success;
                     (var5 as Result.Success).getData();
                     if (var8 != null) {
                        var10.setDismissLoading(true);
                        var8.invoke(var5);
                     }
                  } else if (var5 !is Result.Error) {
                     var3 = var5 is Result.NoNet;
                  }

                  return Unit.a;
               }
            }, 12, null
         );
      }
   }

   public fun listUnreadCount() {
      if (!NetworkUtilsKt.isNetConnected()) {
         this.responseError.setValue(new Pair(java.lang.Boolean.TRUE, null));
      } else {
         BaseViewModel.execute$default(
            this, string.data_isdoing, true, false, null, new Function3<CoroutineScope, RequestBody, Continuation<? super Unit>, Object>(this, null) {
               Object L$0;
               int label;
               final MessageViewModel this$0;

               {
                  super(3, var2);
                  this.this$0 = var1;
               }

               @Nullable
               public final Object invoke(@NotNull CoroutineScope var1, @NotNull RequestBody var2, @Nullable Continuation<? super Unit> var3) {
                  return (new <anonymous constructor>(this.this$0, var3)).invokeSuspend(Unit.a);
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
                     var1 = MessageViewModel.access$getMsgRepository$p(this.this$0);
                     this.L$0 = var4;
                     this.label = 1;
                     var1 = (MessageRepository)var1.listUnreadCount(this);
                     if (var1 === var5) {
                        return var5;
                     }
                  }

                  var var9: Result = var1 as Result;
                  var5 = new Function1<Result.Success<MsgTypeModel>, Unit>(this.this$0) {
                     final MessageViewModel this$0;

                     public final void invoke(@NotNull Result.Success<MsgTypeModel> var1) {
                     }
                  };
                  var var7: Function1 = new Function1<Result.Error<MsgTypeModel>, Unit>(this.this$0) {
                     final MessageViewModel this$0;

                     public final void invoke(@NotNull Result.Error<MsgTypeModel> var1) {
                     }
                  };
                  if (var9 is Result.NoData) {
                     var var6: Result.NoData = var9 as Result.NoData;
                     (var9 as Result.NoData).setDrawable(null);
                     var6.setText(null);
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
            }, 12, null
         );
      }
   }
}
