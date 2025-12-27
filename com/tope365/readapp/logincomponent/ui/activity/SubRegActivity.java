package com.tope365.readapp.logincomponent.ui.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.layout;

@Route(
   name = "注册",
   path = "/logincomponent/reg"
)
public class SubRegActivity extends CMSubRegActivity {
   public int setXMLView() {
      return TPSKVExtKt.getIsInsure(TPSKV.INSTANCE) ? layout.login_activity_sub_reg_insure : layout.login_activity_sub_reg;
   }
}
