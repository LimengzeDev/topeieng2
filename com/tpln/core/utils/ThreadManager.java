package com.tpln.core.utils

import android.os.Handler
import android.os.Looper
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors
import java.util.concurrent.ScheduledExecutorService
import java.util.concurrent.TimeUnit
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.Intrinsics

class ThreadManager private constructor() {
   @JvmStatic
   public ThreadManager.Companion Companion = new ThreadManager.Companion(null);
   @JvmStatic
   private Lazy<ThreadManager> INSTANCE$delegate = LazyKt.b(<unrepresentable>.INSTANCE);

   private final val executorService: ExecutorService
   private final val mHandler: Handler
   private final val scheduledExecutorService: ScheduledExecutorService = Executors.newSingleThreadScheduledExecutor()

   init {
      this.mHandler = new Handler(Looper.getMainLooper());
      this.executorService = Executors.newFixedThreadPool(3);
   }

   @JvmStatic
   fun `mainThread$lambda-0`(var0: Function0) {
      Intrinsics.g(var0, "$doMainThread");
      var0.invoke();
   }

   public fun mainThread(doMainThread: () -> Unit) {
      Intrinsics.g(var1, "doMainThread");
      this.mHandler.post(new c(var1));
   }

   public fun setExecutors(runnable: Runnable?) {
      var var2: Boolean = true;
      if (this.executorService == null || !this.executorService.isShutdown()) {
         var2 = false;
      }

      if (!var2) {
         this.executorService.submit(var1);
      }
   }

   public fun setRatExecutors(runnable: Runnable?, milliseconds: Int) {
      var var3: Boolean = true;
      if (this.scheduledExecutorService == null || !this.scheduledExecutorService.isShutdown()) {
         var3 = false;
      }

      if (!var3) {
         this.scheduledExecutorService.schedule(var1, (long)var2, TimeUnit.MILLISECONDS);
      }
   }

   public fun shutDown() {
      if (this.executorService != null) {
         this.executorService.shutdownNow();
      }

      if (this.scheduledExecutorService != null) {
         this.scheduledExecutorService.shutdownNow();
      }
   }

   companion object Companion private constructor() {
      public final val INSTANCE: ThreadManager
         public final get() {
            return ThreadManager.access$getINSTANCE$delegate$cp().getValue() as ThreadManager;
         }


   }
}
