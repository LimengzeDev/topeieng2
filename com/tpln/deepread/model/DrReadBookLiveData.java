package com.tpln.deepread.model

import androidx.lifecycle.MutableLiveData

class DrReadBookLiveData : MutableLiveData<java.lang.Boolean> {
   @JvmStatic
   public DrReadBookLiveData.Companion Companion = new DrReadBookLiveData.Companion(null);


   companion object Companion private constructor() {
      public final val instance: DrReadBookLiveData
         public final get() {
            return null;
         }


   }

   private object Holder private constructor() {
      @JvmStatic
      public DrReadBookLiveData.Holder INSTANCE = new DrReadBookLiveData.Holder();
      @JvmStatic
      private DrReadBookLiveData INSTANCE$1 = new DrReadBookLiveData();

      public final val INSTANCE: DrReadBookLiveData

   }
}
