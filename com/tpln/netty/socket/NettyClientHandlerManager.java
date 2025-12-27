package com.tpln.netty.socket

import java.util.ArrayList
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class NettyClientHandlerManager {
   private final var mConnectedCallbackOut: MutableList<NettyConnectListener> = new ArrayList()
   public final var mIsChannelActive: Boolean
      internal final set(value) {
         this.mIsChannelActive = var1;
         if (!var1) {
            this.mIsChannelActiveAndAuth = false;
         }
      }

   public final var mIsChannelActiveAndAuth: Boolean
      internal set


   public fun addConnectListener(listener: NettyConnectListener) {
      Intrinsics.g(var1, "listener");
      if (!this.mConnectedCallbackOut.contains(var1)) {
         this.mConnectedCallbackOut.add(var1);
      }
   }

   public fun callBackResult(isSuccess: Boolean, code: Int, msg: String) {
      Intrinsics.g(var3, "msg");

      for (NettyConnectListener var5 : this.mConnectedCallbackOut) {
         BuildersKt.d(GlobalScope.a, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, var1, var2, var3, null) {
            final int $code;
            final boolean $isSuccess;
            final NettyConnectListener $it;
            final java.lang.String $msg;
            int label;

            {
               super(2, var5);
               this.$it = var1;
               this.$isSuccess = var2;
               this.$code = var3;
               this.$msg = var4;
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
               return new <anonymous constructor>(this.$it, this.$isSuccess, this.$code, this.$msg, var2);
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
                  this.$it.onConnect(this.$isSuccess, this.$code, this.$msg);
                  return Unit.a;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }, 2, null);
      }
   }

   public fun clearListener() {
      this.mConnectedCallbackOut.clear();
   }

   public fun removeConnectListener(listener: NettyConnectListener) {
      Intrinsics.g(var1, "listener");
      var var2: java.util.Iterator = this.mConnectedCallbackOut.iterator();

      while (var2.hasNext()) {
         if (Intrinsics.b(var2.next() as NettyConnectListener, var1)) {
            var2.remove();
         }
      }
   }
}
