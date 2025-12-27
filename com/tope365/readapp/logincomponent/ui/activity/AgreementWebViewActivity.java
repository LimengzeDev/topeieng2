package com.tope365.readapp.logincomponent.ui.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.RelativeLayout.LayoutParams;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.readapp.basecommon.commonutils.AppUtils;
import com.readapp.basecommon.commonutils.net.NetWatchDog;
import com.readapp.basecommon.commonutils.net.UrlLegalUtil;
import com.readapp.basecommon.commonutils.net.NetWatchDog.NetChangeListener;
import com.readapp.basecommon.commonutils.router.ARouterUtils;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.readapp.basecommon.utils.MyUtils;
import com.readapp.basecommonnet.oldhelper.BaseResponse;
import com.readapp.basecommonnet.oldhelper.GetParams;
import com.readapp.basecommonnet.oldhelper.NetUrl;
import com.readapp.basecommonnet.oldhelper.PostParams;
import com.readapp.bean.LoginModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.componentservice.security.SecurityLoginPwdProvider;
import com.tope365.readapp.logincomponent.model.bean.AgreementUpdateBean;
import com.tope365.readapp.logincomponent.model.bean.DataBean;
import com.tope365.readapp.logincomponent.model.response.PriceListResponse;
import com.tope365.readapp.logincomponent.ui.view.AgreementDialog;
import com.tope365.readapp.logincomponent.utils.FunctionsExtKt;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.exts.ActivityKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.core.utils.ToastUtils;
import com.tpln.module.exts.ThemeExtKt;
import com.tpln.module.login.LoginUtilsKt;
import com.tpln.module.pay.PayUtils;
import com.tpln.refactor.R.color;
import com.tpln.refactor.R.dimen;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import com.tpln.webview.TPWebView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Route(
   name = "用户协议",
   path = "/logincomponent/agreementwebview"
)
public class AgreementWebViewActivity extends BaseMvcActivity implements OnCheckedChangeListener, OnClickListener {
   protected TextView a;
   protected TPWebView b = new TPWebView(AppManagerKt.getApplication());
   protected CheckBox c;
   protected TextView d;
   protected String e;
   protected boolean f = false;
   protected boolean g = false;
   protected String h = "";
   protected String i;
   protected String j;
   protected boolean k = false;
   protected int l;
   protected ImageView m;
   protected TextView n;
   protected LoginModel o;
   protected HashMap<String, String> p;
   protected Activity q;
   protected boolean r;
   protected RelativeLayout s;
   protected NetWatchDog t;
   public SecurityLoginPwdProvider u;
   private boolean v = false;

   private void k() {
      ThemeExpandKt.setViewThemeIcon(this.findViewById(id.ll_agreement), "theme_login_icon_bg_agreement", false, false);
      ThemeExpandKt.setViewThemeIcon(this.findViewById(id.rl_root), "theme_login_icon_bg_web_agreement", false, false);
      ThemeExpandKt.setViewThemeIcon(this.findViewById(id.iv_back), "theme_login_icon_ic_back", false, false);
      StateListDrawable var3 = new StateListDrawable();
      ThemeResourceManager var2 = ThemeResourceManager.INSTANCE;
      Drawable var4 = var2.getThemeIconResourceDrawable(this, "theme_login_icon_cb_agreement_agree_def");
      if (var4 != null) {
         var3.addState(new int[]{-16842912}, var4);
      }

      var4 = var2.getThemeIconResourceDrawable(this, "theme_login_icon_cb_agreement_agree_press");
      if (var4 != null) {
         var3.addState(new int[]{16842912}, var4);
         this.c.setBackground(var3);
      }

      Integer var11 = var2.getThemeColorResource("theme_login_color_btn_next_def");
      Integer var6 = var2.getThemeColorResource("theme_login_color_btn_next_press");
      Integer var8 = var2.getThemeColorResource("theme_login_color_btn_next_stoke");
      TextView var7 = (TextView)this.findViewById(id.tv_sure);
      if (var11 != null && var6 != null && var8 != null) {
         StateListDrawable var5 = new StateListDrawable();
         GradientDrawable var13 = ThemeExtKt.createGradientDrawable(0, var6, var6, (float)ScreenUtils.dp2px(90.0F));
         GradientDrawable var12 = ThemeExtKt.createGradientDrawable(0, var11, var11, (float)ScreenUtils.dp2px(90.0F));
         int var1 = (int)TypedValue.applyDimension(1, 2.0F, this.getResources().getDisplayMetrics());
         var13.setStroke(var1, var8);
         var12.setStroke(var1, var8);
         var5.addState(new int[]{16842910}, var13);
         var5.addState(new int[]{-16842910}, var12);
         var7.setBackground(var5);
      }

      ArrayList var9 = new ArrayList();
      var9.add(new Triple(-16842910, "theme_login_color_tv_next_def", 0.0F));
      var9.add(new Triple(16842910, "theme_login_color_tv_next_press", 0.0F));
      ThemeExpandKt.setViewThemeSelectorDrawable(var7, var9, true);
   }

   private void l() {
      if (AppManagerKt.isInternationChannel()) {
         this.n();
      } else {
         this.x();
      }
   }

   private void m() {
      this.v = false;
      PayUtils.Companion.getInstance().checkPayUrl(this, "iEnglish");
   }

   private void q() {
      LDBus.INSTANCE.multiObservers(this, "ldbus_key_pay_success", new c(this));
   }

   private void v() {
      this.disPross();
      LoginModel var2 = this.o;
      if (var2 != null) {
         int var1 = var2.getIsLogined();
         LoginUtilsKt.markSigned(this.o);
         if (!AppManagerKt.isInternationChannel() && var1 == 1) {
            Intent var3 = new Intent();
            var3.putExtra("login_model_key", this.o);
            this.setResult(-1, var3);
            this.finish();
         } else if (AppManagerKt.isInternationChannel()) {
            this.n();
         } else {
            this.o();
         }
      }
   }

   private void w() {
      LoginUtilsKt.postSkipEvaluationToRegister(this, this.o, new Function0<Unit>(this) {
         final AgreementWebViewActivity a;

         public Unit a() {
            return null;
         }
      });
   }

   private void x() {
      Resources var2 = this.getResources();
      int var1 = string.loading;
      this.showProgressDialog(var2.getString(var1));
      PostParams var3 = new PostParams();
      var3.addParams("agreementId", this.j);
      var3.addParams("status", "1");
      this.toNetWorkNew(NetUrl.UPDATEAGREE, new Gson().toJson(var3), BaseResponse.class, MyUtils.getString(var1));
   }

   protected void assignViews() {
      this.a = (TextView)this.findViewById(id.tv_title);
      this.m = (ImageView)this.findViewById(id.iv_back);
      this.c = (CheckBox)this.findViewById(id.rb_accpet);
      this.d = (TextView)this.findViewById(id.tv_sure);
      this.n = (TextView)this.findViewById(id.tv_accpet);
      RelativeLayout var2 = (RelativeLayout)this.findViewById(id.net_error);
      this.s = var2;
      var2.setOnClickListener(this);
      this.c.setOnCheckedChangeListener(this);
      this.c.setChecked(false);
      this.d.setOnClickListener(this);
      this.m.setOnClickListener(this);
      if (this.f) {
         this.d.setVisibility(8);
         this.c.setVisibility(8);
         this.n.setVisibility(8);
      }

      var2 = (RelativeLayout)this.findViewById(id.rl_root);
      LayoutParams var3 = new LayoutParams(-1, -1);
      var3.bottomMargin = ResourceUtils.getDimens(dimen.y100);
      int var1 = dimen.x40;
      var3.leftMargin = ResourceUtils.getDimens(var1);
      var3.rightMargin = ResourceUtils.getDimens(var1);
      var3.topMargin = ResourceUtils.getDimens(dimen.y50);
      var2.addView(this.b, var3);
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
      this.b.setOnLongClickListener(com.tope365.readapp.logincomponent.ui.activity.a.a);
      this.b.setWebChromeClient(new WebChromeClient(this) {
      });
      this.b.setWebViewClient(new WebViewClient(this) {
         final AgreementWebViewActivity a;

         public void onPageFinished(WebView var1, String var2) {
         }

         public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
         }

         @Nullable
         public WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2) {
            return null;
         }

         public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
            return false;
         }
      });
      if (TPSKVExtKt.getIsInsure(TPSKV.INSTANCE)) {
         this.a.setText("");
         this.m.setBackground(this.getResources().getDrawable(drawable.icon_title_back_insure));
      } else {
         this.a.setText(this.getResources().getString(string.Login_user_agreement));
         this.m.setBackground(this.getResources().getDrawable(drawable.icon_title_back_white));
      }
   }

   public void initBefore() {
      this.q = this;
      this.setDialogCanShow(false);
      Bundle var1 = this.getIntent().getExtras();
      this.e = var1.getString("login_agreement_type_key");
      this.f = var1.getBoolean("login_agreement_type_button");
      this.g = var1.getBoolean("agreement_is_show_url");
      this.h = var1.getString("agreement_show_url");
      this.r = this.getIntent().getExtras().getBoolean("isFromJump");
      this.o = (LoginModel)var1.getParcelable("login_model_key");
      this.l = var1.getInt("backPersonalInfo", 0);
      StringBuilder var2 = new StringBuilder();
      TPSKV var4 = TPSKV.INSTANCE;
      var2.append(TPSKVExtKt.getInternetProtocol(var4));
      var2.append("?_tt=");
      var2.append(AppUtils.getSystemTime());
      var2.toString();
      this.j = this.getIntent().getExtras().getString("login_mode_code", "");
      if (this.g) {
         var2 = new StringBuilder();
         var2.append(this.h);
         var2.append("?_tt=");
         var2.append(AppUtils.getSystemTime());
         this.i = var2.toString();
      } else {
         String var3 = this.getIntent().getExtras().getString("login_model_url");
         if (!TextUtils.isEmpty(var3)) {
            var2 = new StringBuilder();
            var2.append(var3);
            var2.append("?_tt=");
            var2.append(System.currentTimeMillis());
            var2.append("&productPower=");
            var2.append(var4.getProductType());
            this.i = var2.toString();
         } else {
            var2 = new StringBuilder();
            var2.append(this.o.getCompanyProtocol());
            var2.append("?_tt=");
            var2.append(AppUtils.getSystemTime());
            var2.append("&productPower=");
            var2.append(var4.getProductType());
            this.i = var2.toString();
         }
      }

      var2 = new StringBuilder();
      var2.append(TPSKVExtKt.getPayProtocol(var4));
      var2.append("?_tt=");
      var2.append(AppUtils.getSystemTime());
      var2.toString();
      this.u = (SecurityLoginPwdProvider)ARouter.getInstance().navigation(SecurityLoginPwdProvider.class);
   }

   public void initView() {
      if (TPSKVExtKt.getIsInsure(TPSKV.INSTANCE)) {
         ActivityKt.setFullScreen(this);
      }

      this.assignViews();
      this.q();
      this.k();
   }

   public void initdata() {
      this.showProgressDialog(this.getResources().getString(string.Login_user_agreement_loading), true);
      HashMap var1 = new HashMap();
      this.p = var1;
      var1.put("HttpType", "https");
      HashMap var2 = this.p;
      TPSKV var4 = TPSKV.INSTANCE;
      var2.put("authorization", TPSKVExtKt.getTokenId(var4));
      if (this.e.equals("pay_user_agreement")) {
         PostParams var7 = new PostParams();
         var7.addParams("subjectType", "1");
         var7.addParams("target", var4.getProductType());
         this.toNetWorkNew(NetUrl.AGREEMENT_UPDATE_DIALOGSTR, new Gson().toJson(var7), AgreementUpdateBean.class, null);
         if (UrlLegalUtil.urlIsLegal(this.i)) {
            TPWebView var8 = this.b;
            String var3 = this.i;
            var1 = this.p;
            var8.loadUrl(var3, var1);
            SensorsDataAutoTrackHelper.loadUrl2(var8, var3, var1);
         }
      } else {
         if (this.e.contains("no_pay_user_agreement")) {
            GetParams var5 = new GetParams();
            if (this.o.getSendPaymentId() != null) {
               var5.addParams("sendPaymentId", this.o.getSendPaymentId());
               this.toNetWorkNew(
                  NetUrl.GETPRICELIST_URL, new Gson().toJson(var5), PriceListResponse.class, this.getResources().getString(string.Login_get_pay_info)
               );
            }
         }
      }
   }

   public void n() {
      Bundle var1 = new Bundle();
      var1.putParcelable("login_model_key", this.o);
      if (this.r) {
         var1.putBoolean("isFromJump", true);
      }

      this.toActivityForResult("/logincomponent/reg", var1, 1001);
   }

   public void o() {
      Bundle var1 = new Bundle();
      var1.putParcelable("login_model_key", this.o);
      ARouterUtils.toActivityForResult(this, "/logincomponent/primary_pwd_set", var1, 1001);
   }

   protected void onActivityResult(int var1, int var2, @Nullable Intent var3) {
      super.onActivityResult(var1, var2, var3);
      if (var1 == 1001 && var3 != null) {
         LoginModel var4 = (LoginModel)var3.getParcelableExtra("login_model_key");
         var3 = new Intent();
         var3.putExtra("login_model_key", var4);
         this.setResult(-1, var3);
         this.finish();
      }
   }

   @SensorsDataInstrumented
   public void onCheckedChanged(CompoundButton var1, boolean var2) {
      if (!TPSKVExtKt.getIsInsure(TPSKV.INSTANCE)) {
         if (var2) {
            this.n.setTextColor(this.getResources().getColor(color.color_3bccff));
            ThemeExpandKt.setViewThemeColor(this.findViewById(id.tv_accpet), "theme_login_color_agreement_btn_agree", true);
         } else {
            this.n.setTextColor(this.getResources().getColor(color.title_bar_line));
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.tv_sure) {
         if (!this.c.isChecked()) {
            this.showToast(this.getResources().getString(string.login_agreement_ok_select));
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         if (TextUtils.equals(this.e, "pay_user_agreement")) {
            if (AppManagerKt.isSupportDeskTop()) {
               this.x();
            } else {
               this.l();
            }
         } else if (TextUtils.equals(this.e, "no_pay_user_agreement")) {
            this.m();
         } else {
            this.finish();
         }
      } else if (var2 == id.iv_back) {
         if (!this.k && this.l != 1) {
            LoginUtilsKt.logOut();
         } else {
            this.finish();
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      NetWatchDog var1 = this.t;
      if (var1 != null) {
         var1.stopWatch();
         this.t.onDestory();
      }

      this.b.release();
      this.b.stopLoading();
      this.b.getSettings().setJavaScriptEnabled(false);
      this.b.clearHistory();
      this.b.clearView();
      this.b.removeAllViews();
      this.b.destroy();
      this.b = null;
      super.onDestroy();
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (var1 != 4 || var2.getAction() != 0) {
         return super.onKeyDown(var1, var2);
      } else if (!this.k && this.l != 1) {
         LoginUtilsKt.logOut();
         return true;
      } else {
         return super.onKeyDown(var1, var2);
      }
   }

   protected void onResume() {
      super.onResume();
      if (this.v) {
         LoginUtilsKt.logOut();
      }
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
      this.disPross();
      if (var1 == 37) {
         PriceListResponse var6 = (PriceListResponse)var3;
         if (var6.code != 0) {
            this.showToast(var6.message);
         } else if (var6.getData() != null && var6.getData().getSendPayment() != null) {
            if (UrlLegalUtil.urlIsLegal(var6.getData().getSendPayment().getPayProtocol())) {
               var3 = this.b;
               StringBuilder var4 = new StringBuilder();
               var4.append(var6.getData().getSendPayment().getPayProtocol());
               var4.append("?_tt=");
               var4.append(System.currentTimeMillis());
               var4.append("&productPower=");
               var4.append(TPSKV.INSTANCE.getProductType());
               String var9 = var4.toString();
               HashMap var5 = this.p;
               var3.loadUrl(var9, var5);
               SensorsDataAutoTrackHelper.loadUrl2(var3, var9, var5);
            }

            TPSKVExtKt.setPayInfo(TPSKV.INSTANCE, new Gson().toJson(var6.getData()));
         } else {
            this.showToast(this.getResources().getString(string.data_error_call_customer_service));
         }
      } else if (var1 == 1701) {
         if (((BaseResponse)var3).code == 0) {
            if (FunctionsExtKt.m()) {
               this.w();
            } else {
               this.v();
            }
         } else {
            ToastUtils.show(AppManagerKt.getApplication(), this.getResources().getString(string.login_net_error_click_retry));
            this.disPross();
         }
      } else if (var1 == 1723) {
         DataBean var7 = ((AgreementUpdateBean)var3).getData();
         if (var7 != null && !TextUtils.isEmpty(var7.getVersionName())) {
            new AgreementDialog(this, var7, com.tope365.readapp.logincomponent.ui.activity.b.a, false).show();
         }
      }
   }

   public void onfail(int var1, String var2) {
      this.disPross();
   }

   public void reflash() {
      if (this.t == null) {
         NetWatchDog var1 = new NetWatchDog(this);
         this.t = var1;
         var1.startWatch();
         this.t.setNetChangeListener(new NetChangeListener(this) {
            final AgreementWebViewActivity a;

            public void on4GToWifi() {
            }

            public void onNetDisconnected() {
            }

            public void onWifiTo4G() {
            }
         });
      }
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.login_agreement_title);
   }

   public int setXMLView() {
      return TPSKVExtKt.getIsInsure(TPSKV.INSTANCE) ? layout.login_activity_agreement_insure : layout.login_activity_agreement;
   }
}
