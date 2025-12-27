package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import android.net.http.SslError;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.readapp.basecommon.utils.MyUtils;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.webview.TPWebView;

@Route(
   name = "活动webview",
   path = "/maincomponent/campaignwebview"
)
public class CampaignWebViewActivity extends BaseMvcActivity implements OnClickListener {
   private boolean isLoadError = false;
   private ImageView ivBack;
   private ImageView ivBackLine;
   private LinearLayout llError;
   private Activity mActivity;
   private RelativeLayout rlTitle;
   private TextView tvTitle;
   private TPWebView webView;

   private void assignViews() {
      this.mActivity = this;
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.ivBack = (ImageView)this.findViewById(id.iv_back);
      this.ivBackLine = (ImageView)this.findViewById(id.iv_back_line);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.webView = (TPWebView)this.findViewById(id.webView);
      this.llError = (LinearLayout)this.findViewById(id.ll_error);
      this.rlTitle.setOnClickListener(this);
      this.llError.setOnClickListener(this);
      WebSettings var1 = this.webView.getSettings();
      var1.setSupportZoom(false);
      var1.setJavaScriptEnabled(true);
      var1.setCacheMode(2);
      var1.setDomStorageEnabled(true);
      TPWebView var2 = this.webView;
      var2.addJavascriptInterface(new IEnglishCommonInteraction(this, var2), "commInteract");
      this.webView.setOnLongClickListener(new OnLongClickListener(this) {
         final CampaignWebViewActivity this$0;

         public boolean onLongClick(View var1) {
            return true;
         }
      });
      this.webView.setWebChromeClient(new WebChromeClient(this) {
         final CampaignWebViewActivity this$0;
      });
      this.webView.setWebViewClient(new WebViewClient(this) {
         final CampaignWebViewActivity this$0;

         public void onPageFinished(WebView var1, String var2) {
         }

         public void onReceivedError(WebView var1, int var2, String var3, String var4) {
         }

         public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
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
   }

   private void showError() {
      this.webView.setVisibility(8);
      this.llError.setVisibility(0);
   }

   private void showNone() {
      this.webView.setVisibility(8);
      this.llError.setVisibility(8);
   }

   private void showWeb() {
      this.webView.setVisibility(0);
      this.llError.setVisibility(8);
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
      this.showProgressDialog(this.getResources().getString(string.maincomponent_help_upload), true);
   }

   public void initdata() {
      this.tvTitle.setText(MyUtils.getString(string.learning_circle_reading_activity));
      WebUrlConfigUtil.b(this.getApplication(), new b(this));
      this.isLoadError = false;
   }

   public void onBackPressed() {
      TPWebView var1 = this.webView;
      if (var1 != null) {
         var1.loadUrl("about:blank");
         SensorsDataAutoTrackHelper.loadUrl2(var1, "about:blank");
         this.webView.destroy();
      }

      this.finish();
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         TPWebView var3 = this.webView;
         if (var3 != null) {
            var3.loadUrl("about:blank");
            SensorsDataAutoTrackHelper.loadUrl2(var3, "about:blank");
            this.webView.destroy();
         }

         this.finish();
      } else if (var2 == id.ll_error) {
         this.showProgressDialog(MyUtils.getString(string.loading), true);
         this.webView.reload();
         this.isLoadError = false;
         this.showNone();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
   }

   public void onfail(int var1, String var2) {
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
      return layout.activity_campaign;
   }
}
