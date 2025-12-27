package com.tpln.view.adapter.adapterHelper.diff

import androidx.recyclerview.widget.DiffUtil.ItemCallback
import java.util.concurrent.Executor

class BrvahAsyncDifferConfig<T>(mainThreadExecutor: Executor?, backgroundThreadExecutor: Executor, diffCallback: ItemCallback<Any>) {
   public final val backgroundThreadExecutor: Executor
   public final val diffCallback: ItemCallback<Any>
   public final val mainThreadExecutor: Executor?


   class Builder<T>(mDiffCallback: ItemCallback<Any>) {
      @JvmStatic
      public BrvahAsyncDifferConfig.Builder.Companion Companion = new BrvahAsyncDifferConfig.Builder.Companion(null);
      @JvmStatic
      private Executor sDiffExecutor;
      @JvmStatic
      private Object sExecutorLock = new Object();

      private final var mBackgroundThreadExecutor: Executor?
      private final val mDiffCallback: ItemCallback<Any>
      private final var mMainThreadExecutor: Executor?


      public fun build(): BrvahAsyncDifferConfig<Any> {
         return null;
      }

      public fun setBackgroundThreadExecutor(executor: Executor?): com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDifferConfig.Builder<Any> {
         return null;
      }

      public fun setMainThreadExecutor(executor: Executor?): com.tpln.view.adapter.adapterHelper.diff.BrvahAsyncDifferConfig.Builder<Any> {
         return null;
      }

      companion object Companion private constructor() {
         private final var sDiffExecutor: Executor?
         private final val sExecutorLock: Any

      }
   }
}
