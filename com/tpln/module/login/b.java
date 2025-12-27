package com.tpln.module.login;

import android.app.Activity;
import com.readapp.bean.LoginModel;
import com.tope365.readapp.logincomponent.listener.UpdateResourceZipListener;

// $VF: synthetic class
public final class b implements UpdateResourceZipListener {
   public final Activity a;
   public final LoginModel b;

   public final void complete() {
      LoginUtilsKt.b(this.a, this.b);
   }
}
