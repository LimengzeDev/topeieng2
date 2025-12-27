package com.tope365.readapp.logincomponent.ui.activity;

import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.webkit.WebSettings;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.BaseNetUrl;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommon.commonutils.net.UrlLegalUtil;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.webview.TPWebView;
import java.util.HashMap;

@Route(
   name = "协议关于我们",
   path = "/logincomponent/mainagreementwebview"
)
public class MainAgreementWebViewActivity extends BaseMvcActivity implements OnClickListener {
   private TextView a;
   protected TPWebView b;
   private RelativeLayout c;
   protected String d;

   private void assignViews() {
      ImageView var1 = (ImageView)this.findViewById(id.iv_back);
      this.a = (TextView)this.findViewById(id.tv_title);
      this.b = (TPWebView)this.findViewById(id.webView);
      RelativeLayout var2 = (RelativeLayout)this.findViewById(id.rl_title);
      this.c = var2;
      var2.setOnClickListener(this);
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      this.a.setText(this.getResources().getString(string.Login_user_agreement));
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (var1.getId() == id.rl_title) {
         this.finish();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
   }

   public void onfail(int var1, String var2) {
   }

   public void reflash() {
      TPSKV var2 = TPSKV.INSTANCE;
      if (!TextUtils.isEmpty(TPSKVExtKt.getUserProtocol(var2))) {
         StringBuilder var1 = new StringBuilder();
         var1.append(TPSKVExtKt.getUserProtocol(var2));
         var1.append("?_tt=");
         var1.append(AppUtils.getSystemTime());
         var1.append("&productPower=");
         var1.append(var2.getProductType());
         this.d = var1.toString();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(TPSKVExtKt.getCompanyProtocol(var2));
         var4.append("?_tt=");
         var4.append(AppUtils.getSystemTime());
         var4.append("&productPower=");
         var4.append(var2.getProductType());
         this.d = var4.toString();
      }

      WebSettings var5 = this.b.getSettings();
      var5.setSupportZoom(false);
      var5.setJavaScriptEnabled(true);
      var5.setAllowFileAccess(true);
      var5.setUseWideViewPort(true);
      var5.setLoadWithOverviewMode(true);
      var5.setJavaScriptCanOpenWindowsAutomatically(true);
      var5.setBlockNetworkImage(false);
      var5.setBuiltInZoomControls(false);
      TPWebView var6 = this.b;
      var6.addJavascriptInterface(new IEnglishCommonInteraction(this, var6), "commInteract");
      if (UrlLegalUtil.urlIsLegal(this.d)) {
         String var7;
         if (BaseNetUrl.mHttpType == "http://") {
            var7 = "http";
         } else {
            var7 = "https";
         }

         HashMap var3 = new HashMap();
         var3.put("HttpType", var7);
         var3.put("authorization", var2.getToken());
         TPWebView var9 = this.b;
         String var8 = this.d;
         var9.loadUrl(var8, var3);
         SensorsDataAutoTrackHelper.loadUrl2(var9, var8, var3);
      }

      this.b.setOnLongClickListener(new OnLongClickListener(this) {
         public boolean onLongClick(View var1) {
            return true;
         }
      });
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.Login_user_agreement);
   }

   public int setXMLView() {
      return layout.login_activity_main_agreement;
   }
}
