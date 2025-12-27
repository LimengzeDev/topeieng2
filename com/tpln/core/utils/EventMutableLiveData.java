package com.tpln.core.utils

import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import java.lang.reflect.Field
import java.lang.reflect.Method
import java.util.HashMap
import java.util.Objects
import java.util.Map.Entry
import kotlin.jvm.internal.Intrinsics

private class EventMutableLiveData<T> : MutableLiveData<T> {
   private final val observerMap: MutableMap<Observer<in Any>, Observer<Any>> = new HashMap()


   @Throws(java/lang/Exception::class)
   private fun hook(observer: Observer<in Any>) {
      var var2: Field = LiveData.class.getDeclaredField("mObservers");
      Intrinsics.f(var2, "classLiveData.getDeclaredField(\"mObservers\")");
      var2.setAccessible(true);
      var var5: Any = var2.get(this);
      var var7: Class;
      if (var5 != null) {
         var7 = var5.getClass();
      } else {
         var7 = null;
      }

      var var8: Method;
      if (var7 != null) {
         var8 = var7.getDeclaredMethod("get", Object.class);
      } else {
         var8 = null;
      }

      if (var8 != null) {
         var8.setAccessible(true);
      }

      var var9: Any;
      if (var8 != null) {
         var9 = (Class)var8.invoke(var5, var1);
      } else {
         var9 = null;
      }

      var var6: Any = null;
      if (var9 is Entry) {
         var6 = (var9 as Entry).getValue();
      }

      Objects.requireNonNull(var6, "Wrapper can not be null!");
      var9 = var6.getClass().getSuperclass();
      Intrinsics.d(var9);
      var var11: Field = var9.getDeclaredField("mLastVersion");
      Intrinsics.f(var11, "classObserverWrapper!!.g…aredField(\"mLastVersion\")");
      var11.setAccessible(true);
      var var12: Field = LiveData.class.getDeclaredField("mVersion");
      Intrinsics.f(var12, "classLiveData.getDeclaredField(\"mVersion\")");
      var12.setAccessible(true);
      var11.set(var6, var12.get(this));
   }

   public open fun observe(owner: LifecycleOwner, observer: Observer<in Any>) {
      Intrinsics.g(var1, "owner");
      Intrinsics.g(var2, "observer");
      super.observe(var1, var2);

      try {
         this.hook(var2);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public open fun observeForever(observer: Observer<in Any>) {
      Intrinsics.g(var1, "observer");
      if (!this.observerMap.containsKey(var1)) {
         this.observerMap.put(var1, new ObserverWrapper<>(var1));
      }

      super.observeForever(var1);
   }

   public open fun removeObserver(observer: Observer<in Any>) {
      Intrinsics.g(var1, "observer");
      var var2: Observer = var1;
      if (this.observerMap.containsKey(var1)) {
         var2 = this.observerMap.remove(var1);
      }

      if (var2 != null) {
         super.removeObserver(var2);
      }
   }
}
