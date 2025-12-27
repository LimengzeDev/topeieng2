package com.tope365.readapp.maincomponent.ui.activity.help;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.AppConstant;
import com.readapp.basecommon.GlobalStaticVariables;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.logincomponent.utils.FunctionsExtKt;
import com.tope365.readapp.logincomponent.utils.UserUtil;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.module.devLog.xsengine.OSSUploadManager;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.string;
import com.tpln.refactor.databinding.HelpActivityMainAboutBinding;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;
import s.h.e.l.l.C;

@Route(
   name = "关于我们",
   path = "/maincomponent/mainabout"
)
public class MainAboutActivity extends BaseBlueTitleActivity {
   private HelpActivityMainAboutBinding binding;
   private int clickPwdCount;
   long[] counts;
   private long[] mHints = new long[7];
   private OnClickListener mOnClickListener;

   static {
      C.i(167772177);
   }

   public MainAboutActivity() {
      this.clickPwdCount = 0;
      this.counts = new long[5];
      this.mOnClickListener = new OnClickListener(this) {
         final MainAboutActivity this$0;

         private void showSDCardLog() {
         }

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      };
   }

   private void showUserInfo() {
      TPSKV var2 = TPSKV.INSTANCE;
      String var1 = TPSKVExtKt.getUserId(var2);
      String var5 = TPSKVExtKt.getEnStudentName(var2);

      try {
         long[] var3 = this.mHints;
         System.arraycopy(var3, 1, var3, 0, var3.length - 1);
         var3 = this.mHints;
         var3[var3.length - 1] = SystemClock.uptimeMillis();
         if (SystemClock.uptimeMillis() - this.mHints[0] <= 10000L) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var1);
            var7.append("-");
            var7.append(var5);
            this.showToast(var7.toString());
         }
      } catch (Exception var4) {
      }
   }

   private void uploadBookLogs() {
      new Handler(Looper.getMainLooper()).postDelayed(new k(this), 500L);
   }

   private void uploadJarLogs() {
      new Handler(Looper.getMainLooper()).postDelayed(new q(this), 1200L);
   }

   private void uploadLogs() {
      this.showProgressDialog("upload log now,please wait...");
      OSSUploadManager.INSTANCE.doUploadLogs(new f(this), new m(this), new d(this));
   }

   public void init() {
      TextView var5 = this.binding.tvVersion;
      StringBuilder var4 = new StringBuilder();
      var4.append(this.getString(string.maincomponent_help_versions));
      var4.append(AppConstant.getProduitVersionName());
      var5.setText(var4.toString());
      this.binding.tvAgreement.setText(ResourceUtils.stringFormat(string.agreement, new UserUtil().b()));
      boolean var3 = GlobalStaticVariables.isFrench;
      byte var1 = 0;
      if (var3) {
         this.binding.ivLogoEng.setVisibility(8);
         this.binding.ivLogoFrench.setVisibility(0);
      }

      if (FunctionsKt.isChildAgeStage()) {
         this.binding.tvAgreement.setText(string.agreement_not_child);
      }

      if (TPSKV.INSTANCE.isFutureBabyUser()) {
         this.binding.ivLogoEng.setVisibility(8);
         this.binding.tvAgreement.setText(string.agreement_future_child);
      }

      if (FunctionsExtKt.n()) {
         int var2 = dimen.x302;
         LayoutParams var6 = new LayoutParams(ResourceUtils.getDimens(var2), ResourceUtils.getDimens(var2));
         this.binding.ivLogoEng.setLayoutParams(var6);
         this.binding.ivLogoEng.setBackgroundResource(new UserUtil().a());
      }

      this.binding.tvIcp.setOnClickListener(this.mOnClickListener);
      this.binding.llShowMyinfo.setOnClickListener(this.mOnClickListener);
      this.binding.tvAgreement.setOnClickListener(this.mOnClickListener);
      this.binding.tvVersion.setOnClickListener(this.mOnClickListener);
      this.binding.tvCopyright.setOnClickListener(this.mOnClickListener);
      TextView var7 = this.binding.tvJacoco;
      if (!AppManagerKt.getDebug()) {
         var1 = 8;
      }

      var7.setVisibility(var1);
      this.binding.tvJacoco.setOnClickListener(this.mOnClickListener);
      this.binding.ivLogoEng.setOnLongClickListener(new i(this));
   }

   protected native void onCreate(Bundle var1);

   protected void onResume() {
      super.onResume();
      SensorUtilsKt.bindTrack("1438225799721176453", new HashMap());
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("143835745870377788", new HashMap());
   }
}
