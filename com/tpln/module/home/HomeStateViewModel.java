package com.tpln.module.home

import com.tpln.core.storage.TPS
import com.tpln.mvvm.viewmodel.BaseViewModel

class HomeStateViewModel : BaseViewModel {
   @JvmStatic
   private java.lang.String CLICK_BACK = "back_click";
   @JvmStatic
   public HomeStateViewModel.Companion Companion = new HomeStateViewModel.Companion(null);

   public final var bookFragmentVideoIsFull: Boolean
      public final get() {
         return TPS.INSTANCE.get("bookFragmentVideoIsFull", java.lang.Boolean.FALSE) as java.lang.Boolean;
      }

      public final set(value) {
         this.bookFragmentVideoIsFull = var1;
         TPS.INSTANCE.set("bookFragmentVideoIsFull", var1);
      }

   public final var mCurrentPage: Int = -1
      internal set


   companion object Companion private constructor() {
      public final val CLICK_BACK: String

   }
}
