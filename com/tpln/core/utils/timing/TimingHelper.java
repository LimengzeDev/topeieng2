package com.tpln.core.utils.timing

import android.os.Handler
import android.os.Looper
import android.os.Message
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelayKt
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.JobKt
import kotlinx.coroutines.Job.DefaultImpls
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

internal class TimingHelper(observer: TimingObserver) : CoroutineScope {
   public open val coroutineContext: CoroutineContext
      public open get() {
         return Dispatchers.b().plus(JobKt.b(null, 1, null));
      }

   public final var intervalTime: Long
      internal set
   private final var job: Job?
   private final var mHandler: Handler
   public final val observer: TimingObserver
   private final var timing: AtomicBoolean

   init {
      Intrinsics.g(var1, "observer");
      super();
      this.observer = var1;
      this.intervalTime = 10000L;
      this.timing = new AtomicBoolean();
      this.mHandler = new Handler(this, Looper.getMainLooper()) {
         final TimingHelper this$0;

         {
            super(var2);
            this.this$0 = var1;
         }

         public void handleMessage(@NotNull Message var1) {
            Intrinsics.g(var1, "msg");
            super.handleMessage(var1);
            BuildersKt.d(this.this$0, null, null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
               private Object L$0;
               int label;
               final TimingHelper this$0;

               {
                  super(2, var2);
                  this.this$0 = var1;
               }

               @NotNull
               public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                  var var3: Function2 = new <anonymous constructor>(this.this$0, var2);
                  var3.L$0 = var1;
                  return var3;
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
                     var1 = this.L$0 as CoroutineScope;
                     this.this$0.getObserver().dispatch(var1);
                     return Unit.a;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }, 3, null);
         }
      };
   }

   private fun startTime() {
      this.job = BuildersKt.d(this, Dispatchers.b(), null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null) {
         long J$0;
         long J$1;
         int label;
         final TimingHelper this$0;

         {
            super(2, var2);
            this.this$0 = var1;
         }

         @NotNull
         public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
            return new <anonymous constructor>(this.this$0, var2);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         @Nullable
         public final Object invokeSuspend(@NotNull Object var1) {
            var var12: Any = IntrinsicsKt.d();
            var var3: Long;
            var var5: Long;
            if (this.label != 0) {
               if (this.label != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var5 = this.J$1;
               var3 = this.J$0;
               ResultKt.b(var1);
               var1 = this;
            } else {
               ResultKt.b(var1);
               var3 = 1L;
               if (!TimingHelper.access$getTiming$p(this.this$0).get()) {
                  return Unit.a;
               }

               this.J$0 = 1L;
               this.J$1 = 1000L;
               this.label = 1;
               var5 = 1000L;
               var1 = this;
               if (DelayKt.a(1000L, this) === var12) {
                  return var12;
               }
            }

            var var11: <unrepresentable>;
            var var17: Long;
            do {
               var var9: Long = var3 + 1000L;
               var17 = var5;
               var3 = var9;
               var11 = var1;
               if (var1.this$0.getIntervalTime() < var9) {
                  var3 = System.currentTimeMillis();
                  TimingHelper.access$getMHandler$p(var1.this$0).sendEmptyMessage(1);
                  var5 = (long)1000 - (System.currentTimeMillis() - var3);
                  var3 = 1L;
                  var11 = var1;
                  var17 = var5;
               }

               if (!TimingHelper.access$getTiming$p(var11.this$0).get()) {
                  return Unit.a;
               }

               var11.J$0 = var3;
               var11.J$1 = var17;
               var11.label = 1;
               var5 = var17;
               var1 = var11;
            } while (DelayKt.a(var17, var11) != var12);

            return var12;
         }
      }, 2, null);
   }

   public fun isDoing(): Boolean {
      return this.timing.get();
   }

   public fun pause() {
      if (this.job != null) {
         DefaultImpls.b(this.job, null, 1, null);
      }

      this.timing.set(false);
   }

   public fun start() {
      this.timing.set(true);
      this.startTime();
   }
}
