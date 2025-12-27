package com.tpln.module.home;

import androidx.lifecycle.Observer;
import com.tpln.network.entity.Result;

// $VF: synthetic class
public final class n implements Observer {
   public final CMHomeActivity a;

   public final void onChanged(Object var1) {
      CMHomeActivity.m(this.a, (Result)var1);
   }
}
