package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.tpln.refactor.databinding.HelpAcitivitySecurityVerificationSetBinding;
import s.h.e.l.l.C;

@Route(
   name = "安全验证设置",
   path = "/maincomponent/securityVerification"
)
public class LoginSecurityVerificationSetActivity extends BaseBlueTitleActivity {
   private HelpAcitivitySecurityVerificationSetBinding binding;

   static {
      C.i(167772176);
   }

   public void init() {
   }

   protected native void onCreate(Bundle var1);
}
