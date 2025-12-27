package com.tpln.module.home

import android.text.TextUtils
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.L
import com.tpln.core.utils.net.NetworkUtilsKt
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

public fun checkSameDayRequest(request: REQUEST, requestFunction: () -> Unit) {
   Intrinsics.g(var0, "request");
   Intrinsics.g(var1, "requestFunction");
   if (!NetworkUtilsKt.isNetConnected()) {
      L.e("doOneTimeDay 网络未连接，不执行一天一次的操作");
      BuildersKt.d(GlobalScope.a, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, null) {
         final REQUEST $request;
         final Function0<Unit> $requestFunction;
         int label;

         {
            super(2, var3);
            this.$request = var1;
            this.$requestFunction = var2;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$request, this.$requestFunction, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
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
               this.label = 1;
               if (DelayKt.a(5000L, this) === var3) {
                  return var3;
               }
            }

            if (NetworkUtilsKt.isNetConnected() && !DateUtil.INSTANCE.isSameDay(this.$request.toString())) {
               this.$requestFunction.invoke();
            }

            return Unit.a;
         }
      }, 2, null);
   } else {
      if (!DateUtil.INSTANCE.isSameDay(var0.toString())) {
         var1.invoke();
      }
   }
}

public fun clearSameDayRequest() {
   var var3: Array<REQUEST> = REQUEST.values();
   var var1: Int = var3.length;

   for (int var0 = 0; var0 < var1; var0++) {
      TPSKV.INSTANCE.setLastDayTime(var3[var0].toString(), "");
   }
}

public fun DateUtil.isSameTime(key: String): Boolean {
   Intrinsics.g(var0, "<this>");
   Intrinsics.g(var1, "key");
   var var3: TPSKV = TPSKV.INSTANCE;
   var var2: java.lang.String = TPSKV.INSTANCE.getLastDayTime(var1);
   if (TextUtils.isEmpty(var2)) {
      var3.setLastDayTime(var1, java.lang.String.valueOf(System.currentTimeMillis()));
      return false;
   } else if (System.currentTimeMillis() - java.lang.Long.parseLong(var2) > 600000L) {
      var3.setLastDayTime(var1, java.lang.String.valueOf(System.currentTimeMillis()));
      return false;
   } else {
      return true;
   }
}

