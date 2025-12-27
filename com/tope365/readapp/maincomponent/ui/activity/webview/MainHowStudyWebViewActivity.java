package com.tope365.readapp.maincomponent.ui.activity.webview;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.View.OnLongClickListener;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings.LayoutAlgorithm;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.interaction.IEnglishCommonInteraction;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.webview.TPWebView;

@Route(
   name = "学习方法",
   path = "/maincomponent/mainhowstudy"
)
public class MainHowStudyWebViewActivity extends BaseMvcActivity {
   Activity context;
   TPWebView help_webview;

   public void initBefore() {
   }

   public void initView() {
      this.context = this;
      this.help_webview = (TPWebView)this.findViewById(id.help_webview);
   }

   public void initdata() {
      this.showProgressDialog(this.getResources().getString(string.maincomponent_help_upload), true);
      WebSettings var1 = this.help_webview.getSettings();
      var1.setJavaScriptEnabled(true);
      var1.setMixedContentMode(0);
      var1.setDomStorageEnabled(true);
      var1.setCacheMode(-1);
      var1.setAllowFileAccess(true);
      var1.setAppCacheEnabled(true);
      var1.setDatabaseEnabled(true);
      var1.setJavaScriptCanOpenWindowsAutomatically(true);
      var1.setSaveFormData(true);
      TPWebView var2 = this.help_webview;
      var2.addJavascriptInterface(new IEnglishCommonInteraction(this, var2), "commInteract");
      var1.setBuiltInZoomControls(true);
      var1.setDatabasePath(this.getApplicationContext().getDir("database", 0).getPath());
      var1.setGeolocationEnabled(true);
      var1.setSupportZoom(true);
      var1.setUseWideViewPort(true);
      var1.setLayoutAlgorithm(LayoutAlgorithm.NARROW_COLUMNS);
      var1.setLoadWithOverviewMode(true);
      this.help_webview.setOnLongClickListener(new OnLongClickListener(this) {
         final MainHowStudyWebViewActivity this$0;

         public boolean onLongClick(View var1) {
            return true;
         }
      });
      this.help_webview.setWebViewClient(new WebViewClient(this) {
         final MainHowStudyWebViewActivity this$0;

         public void onLoadResource(WebView var1, String var2) {
         }

         public void onPageFinished(WebView var1, String var2) {
         }

         public void onPageStarted(WebView var1, String var2, Bitmap var3) {
         }

         @Nullable
         public WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2) {
            return null;
         }
      });
      WebUrlConfigUtil.b(this.getApplication(), new d(this));
   }

   public void onBackPressed() {
      super.onBackPressed();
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
      return layout.activity_main_howstudy;
   }
}
