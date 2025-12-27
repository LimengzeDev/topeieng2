package com.tope365.readapp.logincomponent.ui.activity;

import android.net.Uri;
import android.net.http.SslError;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.net.UrlLegalUtil;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.GetParams;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.bean.LoginModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.logincomponent.model.response.GetTalkResponse;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.network.AliyunDnsResolver;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.webview.TPWBUtilKt;
import com.tpln.webview.TPWebView;

@Route(
   name = "在线联系我们聊天室",
   path = "/logincomponent/maincontactwebview"
)
public class MainContactWebViewActivity extends BaseMvcActivity implements OnClickListener {
   private RelativeLayout a;
   private TextView b;
   private TPWebView c;
   private LinearLayout d;
   private String e;
   private String f;

   private void assignViews() {
      this.a = (RelativeLayout)this.findViewById(id.rl_titlebar);
      this.b = (TextView)this.findViewById(id.tv_titlebar_title);
      this.c = (TPWebView)this.findViewById(id.webView);
      LinearLayout var1 = (LinearLayout)this.findViewById(id.ll_error);
      this.d = var1;
      var1.setOnClickListener(this);
      this.a.setOnClickListener(this);
   }

   private void j() {
      GetParams var2 = new GetParams();
      LoginModel var1 = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
      if (var1 != null && var1.isEngAccountExpired()) {
         var2.addParams("studentId", "");
      } else {
         var2.addParams("studentId", this.e);
      }

      var2.addParams("openId", AppManagerKt.getIMEI());
      this.toNetWorkNew(
         NetUrl.GETTALK_URL, new Gson().toJson(var2), GetTalkResponse.class, this.getResources().getString(string.Login_contact_customer_service_ing)
      );
   }

   private String k() {
      String var2 = TPSKVExtKt.getUserId(TPSKV.INSTANCE);
      String var1 = var2;
      if (TextUtils.equals(var2, "-1")) {
         var1 = "";
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("&openId=pad");
      var3.append(AppManagerKt.getIMEI());
      var3.append("&partnerid=pad");
      var3.append(var1);
      return var3.toString();
   }

   private String l(String var1, String var2) {
      String var4 = Uri.parse(var1).getHost();
      String var3 = var1;
      if (var4 != null) {
         if (TextUtils.isEmpty(var2)) {
            var3 = var1;
         } else {
            var3 = var1.replace(var4, var2);
         }
      }

      return var3;
   }

   public void initBefore() {
      this.setDialogCanShow(false);
   }

   public void initView() {
      this.assignViews();
      this.c.setWebChromeClient(new MainContactWebViewActivity.MyWebChromeClient(this));
      this.c.setWebViewClient(new MainContactWebViewActivity.MyWebViewClient2(this));
      WebSettings var1 = this.c.getSettings();
      var1.setSupportZoom(false);
      var1.setJavaScriptEnabled(true);
      var1.setCacheMode(-1);
      if (VERSION.SDK_INT > 21) {
         var1.setMixedContentMode(0);
      }

      var1.setBlockNetworkImage(false);
      this.c.setOnLongClickListener(new OnLongClickListener(this) {
         public boolean onLongClick(View var1) {
            return true;
         }
      });
   }

   public void initdata() {
      this.d.setVisibility(8);
      this.b.setText(this.getResources().getString(string.Login_contact_customer_service));
      this.e = TPSKVExtKt.getUserId(TPSKV.INSTANCE);
      this.j();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_titlebar || var2 == id.linear_titlebar_left || var2 == id.tv_titlebar_title) {
         this.finish();
      } else if (var2 == id.ll_error) {
         this.d.setVisibility(8);
         this.j();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      super.onDestroy();
      TPWebView var1 = this.c;
      if (var1 != null) {
         var1.loadUrl("about:blank");
         SensorsDataAutoTrackHelper.loadUrl2(var1, "about:blank");
         this.c.clearCache(true);
         this.c.destroy();
         this.c = null;
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 == 17) {
         GetTalkResponse var6 = (GetTalkResponse)var3;
         if (var6.code != 0) {
            this.c.setVisibility(8);
            this.d.setVisibility(0);
            this.showToast(var6.message);
         } else if (var6.getData() != null) {
            var2 = var6.getData().getRequestUrl();
            this.c.setVisibility(0);
            var3 = AliyunDnsResolver.Companion;
            boolean var4 = var3.isEnable();
            if (!TextUtils.isEmpty(var2)) {
               if (var4) {
                  String var13 = var3.getInstance().hostToDns(var2);
                  this.f = var13;
                  String var14 = this.l(var2, var13);
                  if (!TextUtils.isEmpty(this.f)) {
                     TPWBUtilKt.adDynamicsLegalityUrl(this.f);
                  }

                  TPWebView var8 = this.c;
                  var8.loadUrl(var14);
                  SensorsDataAutoTrackHelper.loadUrl2(var8, var14);
               } else {
                  if (!TextUtils.isEmpty(var2)) {
                     TPWBUtilKt.adDynamicsLegalityUrl(var2);
                  }

                  TPWebView var15 = this.c;
                  var15.loadUrl(var2);
                  SensorsDataAutoTrackHelper.loadUrl2(var15, var2);
               }
            } else if (UrlLegalUtil.urlIsLegal("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&")) {
               if (var4) {
                  var2 = var3.getInstance()
                     .hostToDns("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&");
                  this.f = var2;
                  String var5 = this.l("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&", var2);
                  if (!TextUtils.isEmpty(this.f)) {
                     TPWBUtilKt.adDynamicsLegalityUrl(this.f);
                  }

                  TPWebView var10 = this.c;
                  StringBuilder var16 = new StringBuilder();
                  var16.append(var5);
                  var16.append(this.k());
                  String var17 = var16.toString();
                  var10.loadUrl(var17);
                  SensorsDataAutoTrackHelper.loadUrl2(var10, var17);
               } else {
                  if (!TextUtils.isEmpty("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&")) {
                     TPWBUtilKt.adDynamicsLegalityUrl("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&");
                  }

                  TPWebView var11 = this.c;
                  StringBuilder var18 = new StringBuilder();
                  var18.append("https://support.tope365.com:8922/TPLNCRM/chat/weixinClientServiceCQTPLN.jsp?channel=assistant&type=pad&");
                  var18.append(this.k());
                  String var19 = var18.toString();
                  var11.loadUrl(var19);
                  SensorsDataAutoTrackHelper.loadUrl2(var11, var19);
               }
            }
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
      TPWebView var3 = this.c;
      if (var3 != null) {
         var3.setVisibility(8);
      }

      this.showToast(MyUtils.getString(string.error_data));
      LinearLayout var4 = this.d;
      if (var4 != null) {
         var4.setVisibility(0);
      }
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.Login_contact_customer_service);
   }

   public int setXMLView() {
      return layout.login_activity_contact_web;
   }

   final class MyWebChromeClient extends WebChromeClient {
      MyWebChromeClient(MainContactWebViewActivity var1) {
      }
   }

   public class MyWebViewClient2 extends WebViewClient {
      public MyWebViewClient2(MainContactWebViewActivity var1) {
      }

      public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
      }
   }
}
