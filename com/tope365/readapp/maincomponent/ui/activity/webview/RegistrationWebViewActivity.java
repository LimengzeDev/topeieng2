package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.BaseNetUrl;
import com.readapp.basecommon.commonutils.net.UrlLegalUtil;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.webview.TPWebView;
import java.util.HashMap;

@Route(
   name = "中高考成绩报名页",
   path = "/maincomponent/registrationwebview"
)
public class RegistrationWebViewActivity extends BaseMvcActivity {
   private String TAG = RegistrationWebViewActivity.class.getSimpleName();
   private RegistrationWebViewActivity activity;
   private ImageView mIvBack;
   private String mTitle;
   private TextView mTvTitle;
   private String mUrl;
   private TPWebView mWebView;

   public void finish() {
      ((ViewGroup)this.getWindow().getDecorView()).removeAllViews();
      super.finish();
   }

   public void initBefore() {
      if (this.getIntent() != null) {
         Bundle var1 = this.getIntent().getExtras();
         this.mUrl = var1.getString("url");
         this.mTitle = var1.getString("title");
      }
   }

   public void initView() {
      if (TextUtils.isEmpty(this.mUrl)) {
         this.finish();
      } else {
         this.activity = this;
         this.mIvBack = (ImageView)this.findViewById(id.iv_back);
         this.mTvTitle = (TextView)this.findViewById(id.tv_title);
         this.mWebView = (TPWebView)this.findViewById(id.webView);
      }
   }

   public void initdata() {
      this.mWebView.setWebViewClient(new WebViewClient(this) {
         final RegistrationWebViewActivity this$0;

         public void onPageFinished(WebView var1, String var2) {
         }

         public void onPageStarted(WebView var1, String var2, Bitmap var3) {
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
      WebSettings var3 = this.mWebView.getSettings();
      var3.setSupportZoom(true);
      var3.setBuiltInZoomControls(true);
      var3.setLoadWithOverviewMode(true);
      var3.setUseWideViewPort(true);
      var3.setJavaScriptEnabled(true);
      var3.setAllowFileAccess(true);
      var3.setAllowFileAccessFromFileURLs(true);
      var3.setAllowUniversalAccessFromFileURLs(true);
      var3.setDomStorageEnabled(true);
      var3.setCacheMode(1);
      RegistrationWebViewActivity.RegistrationInteraction var2 = new RegistrationWebViewActivity.RegistrationInteraction(this, this, this.mWebView);
      var2.setContext(this);
      this.mWebView.addJavascriptInterface(var2, "commInteract");
      if (UrlLegalUtil.urlIsLegal(this.mUrl)) {
         String var6;
         if (BaseNetUrl.mHttpType == "http://") {
            var6 = "http";
         } else {
            var6 = "https";
         }

         HashMap var4 = new HashMap();
         var4.put("HttpType", var6);
         var4.put("authorization", TPSKVExtKt.getTokenId(TPSKV.INSTANCE));
         TPWebView var7 = this.mWebView;
         String var5 = this.mUrl;
         var7.loadUrl(var5, var4);
         SensorsDataAutoTrackHelper.loadUrl2(var7, var5, var4);
      }

      this.mTvTitle.setText(this.mTitle);
      this.mIvBack.setOnClickListener(new OnClickListener(this) {
         final RegistrationWebViewActivity this$0;

         @SensorsDataInstrumented
         public void onClick(View var1) {
         }
      });
      int var1 = VERSION.SDK_INT;
      if (var1 >= 21) {
         var3.setMixedContentMode(0);
      }

      if (var1 >= 19) {
         this.mWebView.setLayerType(2, null);
      } else {
         this.mWebView.setLayerType(1, null);
      }

      this.mWebView.setKeepScreenOn(true);
   }

   protected void onDestroy() {
      TPWebView var1 = this.mWebView;
      if (var1 != null) {
         var1.setWebChromeClient(null);
         this.mWebView.setWebViewClient(null);
         this.mWebView.getSettings().setJavaScriptEnabled(false);
         this.mWebView.clearCache(true);
         this.mWebView.removeAllViews();
         this.mWebView.destroy();
         this.mWebView.setVisibility(8);
         this.mWebView = null;
      }

      super.onDestroy();
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return null;
   }

   public int setXMLView() {
      return layout.activity_webviewex;
   }

   public class RegistrationInteraction extends IEnglishCommonInteraction {
      final RegistrationWebViewActivity this$0;

      public RegistrationInteraction(@Nullable RegistrationWebViewActivity var1, @NonNull Context var2, TPWebView var3) {
      }

      @JavascriptInterface
      public String getSourceType() {
         return null;
      }

      @JavascriptInterface
      public void setPageTitle(String var1) {
      }
   }
}
