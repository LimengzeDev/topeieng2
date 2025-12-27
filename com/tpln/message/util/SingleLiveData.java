package com.tpln.message.util

import androidx.annotation.MainThread
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.jvm.internal.Intrinsics

class SingleLiveData<T> : MutableLiveData<T> {
   private final val pending: AtomicBoolean = new AtomicBoolean(false)


   @JvmStatic
   fun `observe$lambda-0`(var0: SingleLiveData, var1: Observer, var2: Any) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$observer");
      if (var0.pending.compareAndSet(true, false)) {
         var1.onChanged(var2);
      }
   }

   @MainThread
   public open fun observe(owner: LifecycleOwner, observer: Observer<in Any>) {
      Intrinsics.g(var1, "owner");
      Intrinsics.g(var2, "observer");
      super.observe(var1, new com.tpln.message.util.a(this, var2));
   }

   @MainThread
   public open fun setValue(t: Any?) {
      this.pending.set(true);
      super.setValue(var1);
   }
}
