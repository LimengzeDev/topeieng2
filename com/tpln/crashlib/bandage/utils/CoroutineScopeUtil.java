package com.tpln.crashlib.bandage.utils

import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.JobKt
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

object CoroutineScopeUtil private constructor() {
   @JvmStatic
   public CoroutineScopeUtil INSTANCE = new CoroutineScopeUtil();

   private final val mScope: CoroutineScope = CoroutineScopeKt.a(Dispatchers.c().plus(JobKt.b(null, 1, null)))


   @JvmStatic
   public fun cancel() {
      CoroutineScopeKt.d(mScope, null, 1, null);
   }

   @JvmStatic
   public fun launchIO(callback: () -> Unit) {
      Intrinsics.g(var0, "callback");
      BuildersKt.d(mScope, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, null) {
         final Function0<Unit> $callback;
         int label;

         {
            super(2, var2);
            this.$callback = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$callback, var2);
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
               this.$callback.invoke();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 2, null);
   }

   @JvmStatic
   public fun launchMain(callback: () -> Boolean) {
      Intrinsics.g(var0, "callback");
      BuildersKt.d(mScope, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, null) {
         final Function0<java.lang.Boolean> $callback;
         int label;

         {
            super(2, var2);
            this.$callback = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.$callback, var2);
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
               this.$callback.invoke();
               return Unit.a;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }, 2, null);
   }
}
