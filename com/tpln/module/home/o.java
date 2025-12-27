package com.tpln.module.home;

import android.content.DialogInterface;
import android.content.DialogInterface.OnDismissListener;
import com.readapp.basecommon.widget.DialogTag;

// $VF: synthetic class
public final class o implements OnDismissListener {
   public final CMHomeActivity a;
   public final DialogTag b;

   public final void onDismiss(DialogInterface var1) {
      CMHomeActivity.n(this.a, this.b, var1);
   }
}
