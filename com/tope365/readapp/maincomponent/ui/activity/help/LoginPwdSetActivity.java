package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tope365.readapp.maincomponent.ui.view.LoginCheckQuestionDialog;
import com.tope365.readapp.maincomponent.ui.view.RePWDDialog;
import com.tope365.readapp.maincomponent.ui.view.RePWDDialog.onClickListener;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.databinding.HelpAcitivityLoginPwdSetBinding;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;
import s.h.e.l.l.C;

@Route(
   name = "登录密码设置",
   path = "/maincomponent/mainrepwd"
)
public class LoginPwdSetActivity extends BaseBlueTitleActivity {
   private String answer;
   private HelpAcitivityLoginPwdSetBinding binding;
   private LoginCheckQuestionDialog loginCheckQuestionDialog;
   private OnClickListener mOnClickListener = new OnClickListener(this) {
      final LoginPwdSetActivity this$0;

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   };
   private OnServerResponseListener mOnServerResponseListener = new OnServerResponseListener(this) {
      final LoginPwdSetActivity this$0;

      public void error(int var1, Throwable var2) {
      }

      public void reTry(int var1) {
      }

      public void success(int var1, boolean var2, BaseModel var3) {
      }
   };
   private String newPWD;
   private String oldPWD;
   private String questionID;
   private RePWDDialog rePWDDialog;
   private String strUserPwd;

   static {
      C.i(167772175);
   }

   private void showReDialog() {
      RePWDDialog var1 = new RePWDDialog();
      this.rePWDDialog = var1;
      var1.createDialog(this);
      this.rePWDDialog.setOnClickListener(new onClickListener(this) {
         final LoginPwdSetActivity this$0;

         public void accpet(String var1, String var2) {
         }
      });
      this.rePWDDialog.show();
   }

   private void showReLoginDialog() {
      LoginCheckQuestionDialog var1 = new LoginCheckQuestionDialog();
      this.loginCheckQuestionDialog = var1;
      var1.createDialog(this);
      this.loginCheckQuestionDialog.setOnClickListener(new com.tope365.readapp.maincomponent.ui.view.LoginCheckQuestionDialog.onClickListener(this) {
         final LoginPwdSetActivity this$0;

         public void accpet(String var1, String var2, String var3) {
         }

         public void toGetList() {
         }
      });
      this.loginCheckQuestionDialog.show();
   }

   public void init() {
      this.binding.setListener(this.mOnClickListener);
      LinearLayout var2 = this.binding.llLoginSetPwdSecurity;
      byte var1;
      if (TPSKVExtKt.getIsAllowSecurityQuestionLogin(TPSKV.INSTANCE) == 1) {
         var1 = 0;
      } else {
         var1 = 8;
      }

      var2.setVisibility(var1);
   }

   protected native void onCreate(Bundle var1);

   protected void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack("1438960374712599056", new HashMap());
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("1438997592497115016", new HashMap());
   }
}
