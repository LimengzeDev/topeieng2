package com.tpln.module.home.sensors

import androidx.lifecycle.ViewModelStore
import androidx.lifecycle.ViewModelStoreOwner

object CustomViewModelStoreOwner private constructor() : ViewModelStoreOwner {
   @JvmStatic
   public CustomViewModelStoreOwner INSTANCE = new CustomViewModelStoreOwner();

   private final val viewModelStore: ViewModelStore = new ViewModelStore()


   public fun clear() {
      viewModelStore.clear();
   }

   public open fun getViewModelStore(): ViewModelStore {
      return viewModelStore;
   }
}
