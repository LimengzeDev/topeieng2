package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.refactor.databinding.HelpActivityContactUsBinding;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;
import s.h.e.l.l.C;

@Route(
   name = "联系我们",
   path = "/maincomponent/maincontactus"
)
public class MainContactUsActivity extends BaseBlueTitleActivity {
   private HelpActivityContactUsBinding binding;
   private OnClickListener mOnClickListener = new OnClickListener(this) {
      final MainContactUsActivity this$0;

      @SensorsDataInstrumented
      public void onClick(View var1) {
      }
   };

   static {
      C.i(167772178);
   }

   public void init() {
      this.binding.tvContactUsKefu.setText("010-52527739");
      this.binding.tvContactUs.setOnClickListener(this.mOnClickListener);
      if (FunctionsKt.isChildAgeStage() || TextUtils.equals("107", TPSKV.INSTANCE.getProductType())) {
         this.binding.ivLogo.setVisibility(4);
      }

      boolean var4 = TPSKV.INSTANCE.getStudentType().equals("2");
      byte var3 = 0;
      boolean var1;
      if (!var4 && !AppManagerKt.isInternationChannel()) {
         var1 = false;
      } else {
         var1 = true;
      }

      LinearLayout var5 = this.binding.customerTime;
      byte var2;
      if (var1) {
         var2 = 8;
      } else {
         var2 = 0;
      }

      var5.setVisibility(var2);
      TextView var7 = this.binding.tvContactUs;
      var2 = var3;
      if (var1) {
         var2 = 8;
      }

      var7.setVisibility(var2);
   }

   protected native void onCreate(Bundle var1);

   protected void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack("1438573582945992222", new HashMap());
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("1438157774640914512", new HashMap());
   }
}
