package com.tpln.core.utils.timing

import com.tpln.core.utils.L
import java.util.Objects
import java.util.Map.Entry
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.TypeIntrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class TimingObserver {
   private final var listener: ConcurrentHashMap<String, Any?>
   private final val timingHelper: TimingHelper = new TimingHelper(this)


   private fun getSize(): Int {
      return this.listener.size();
   }

   public fun addObserver(name: String, observer: () -> Unit) {
      Intrinsics.g(var1, "name");
      Intrinsics.g(var2, "observer");
      if (!this.timingHelper.isDoing()) {
         this.timingHelper.start();
      }

      if (this.listener.containsKey(var1)) {
         L.e("TimingObserver addObserver repeat");
      } else {
         this.listener.put(var1, var2);
      }
   }

   public fun dispatch(scope: CoroutineScope) {
      Intrinsics.g(var1, "scope");

      for (Entry var3 : this.listener.entrySet()) {
         if (var3.getValue() != null && TypeIntrinsics.o(var3.getValue(), 0)) {
            BuildersKt.d(var1, Dispatchers.c(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, null) {
               final Entry<java.lang.String, Object> $it;
               int label;

               {
                  super(2, var2);
                  this.$it = var1;
               }

               @NotNull
               public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                  return new <anonymous constructor>(this.$it, var2);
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
                     var1 = this.$it.getValue();
                     Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.Function0<*>");
                     TypeIntrinsics.g(var1, 0);
                     (var1 as Function0).invoke();
                     return Unit.a;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }, 2, null);
         }
      }
   }

   public fun isRunning(name: String): Boolean {
      Intrinsics.g(var1, "name");
      var var2: Boolean;
      if (this.timingHelper.isDoing() && this.listener.containsKey(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun removeObserver(name: String?) {
      if (this.listener.containsKey(var1)) {
         TypeIntrinsics.d(this.listener).remove(var1);
      }

      if (this.getSize() == 0) {
         this.timingHelper.pause();
      }
   }

   public fun spaceTime(time: Long) {
      this.timingHelper.setIntervalTime(var1);
   }
}
