package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnKeyListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.webview.TPWebView;
import com.tpln.webview.listener.WebViewListener;
import org.jetbrains.annotations.Nullable;

@Route(
   name = "活动web",
   path = "/maincomponent/webview"
)
public class WebActivity extends BaseMvcActivity implements WebViewListener {
   private Activity mActivity;
   private WebChromeClient mWebChromeClient = new WebChromeClient(this) {
      final WebActivity this$0;

      public void onProgressChanged(WebView var1, int var2) {
      }

      public void onReceivedTitle(WebView var1, String var2) {
      }
   };
   private String noticeOnRoadUrl;
   private int pageType;
   private ProgressBar progressBar;
   private RelativeLayout rlTitle;
   private TextView tvTitle;
   private String url;
   private TPWebView webView;

   private void assignViews() {
      this.mActivity = this;
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.tvTitle = (TextView)this.findViewById(id.tv_title);
      this.webView = (TPWebView)this.findViewById(id.web_view);
      this.progressBar = (ProgressBar)this.findViewById(id.progress_bar);
      this.rlTitle.setOnClickListener(this);
      int var1 = this.pageType;
      if (var1 == 6100) {
         this.rlTitle.setVisibility(8);
      } else if (var1 == 6101) {
         this.rlTitle.setVisibility(8);
      }
   }

   public void callJSMethod(@Nullable String var1) {
      this.webView.callJSMethod(var1);
   }

   public void callJSMethod(@Nullable String var1, @Nullable String var2) {
      this.webView.callJSMethod(var1, var2);
   }

   public void closeWin() {
   }

   public void initBefore() {
      this.url = this.getIntent().getStringExtra("url");
      this.pageType = this.getIntent().getIntExtra("type_page", 0);
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      int var1 = string.data_isdoing;
      this.showProgressDialog(this.getString(var1), true);
      this.tvTitle.setText(var1);
      this.webView.setWebAttribute(this, null, this);
      this.webView.setVerticalScrollBarEnabled(false);
      this.webView.setHorizontalScrollBarEnabled(false);
      WebSettings var2 = this.webView.getSettings();
      var2.setJavaScriptEnabled(true);
      var2.setSupportZoom(true);
      var2.setAllowFileAccess(true);
      var2.setUseWideViewPort(true);
      var2.setLoadWithOverviewMode(true);
      var2.setJavaScriptCanOpenWindowsAutomatically(true);
      var2.setBlockNetworkImage(false);
      var2.setBuiltInZoomControls(false);
      if (VERSION.SDK_INT >= 21) {
         var2.setMixedContentMode(0);
      }

      this.webView.setScrollBarStyle(33554432);
      this.webView.setWebChromeClient(this.mWebChromeClient);
      TPWebView var3 = this.webView;
      var3.addJavascriptInterface(new IEnglishCommonInteraction(this, var3), "commInteract");
      this.webView.setOnKeyListener(new OnKeyListener(this) {
         final WebActivity this$0;

         public boolean onKey(View var1, int var2, KeyEvent var3) {
            return false;
         }
      });
      WebUrlConfigUtil.b(this.getApplication(), new f(this));
   }

   public void isCanClose(boolean var1) {
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      if (var1.getId() == id.rl_title) {
         this.finish();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onDestroy() {
      TPWebView var1 = this.webView;
      if (var1 != null) {
         var1.loadDataWithBaseURL(null, "", "text/html", "utf-8", null);
         SensorsDataAutoTrackHelper.loadDataWithBaseURL2(var1, null, "", "text/html", "utf-8", null);
         this.webView.clearHistory();
         ((ViewGroup)this.webView.getParent()).removeView(this.webView);
         this.webView.destroy();
         this.webView.removeAllViews();
      }

      this.disPross();
      super.onDestroy();
   }

   public void onPageLoadErrorPage(@Nullable String var1) {
      this.webView.setTag(Boolean.FALSE);
   }

   public void onPageLoadFinished(@Nullable String var1) {
      Activity var2 = this.mActivity;
      if (var2 != null && !var2.isFinishing()) {
         this.progressBar.setProgress(100);
         this.progressBar.postDelayed(new Runnable(this) {
            final WebActivity this$0;

            @Override
            public void run() {
            }
         }, 500L);
         this.disPross();
         this.tvTitle.setText(this.webView.getTitle());
      }
   }

   public void onPageStarted(@Nullable String var1) {
      this.progressBar.setVisibility(0);
   }

   public void reflash() {
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return "活动web页";
   }

   public int setXMLView() {
      return layout.activity_web;
   }

   public boolean shouldOverrideUrlLoading(@Nullable WebView var1, @Nullable String var2) {
      if (this.pageType == 5011) {
         return true;
      } else {
         var1.loadUrl(var2);
         SensorsDataAutoTrackHelper.loadUrl2(var1, var2);
         return false;
      }
   }
}
