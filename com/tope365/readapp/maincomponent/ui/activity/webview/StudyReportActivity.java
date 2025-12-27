package com.tope365.readapp.maincomponent.ui.activity.webview

import android.os.Bundle
import android.view.View
import android.webkit.CookieManager
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.utils.L
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityEbookwebBinding
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import java.util.Date
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

@Route(name = "学习报告web", path = "/maincomponent/ebookwebview")
class StudyReportActivity : StateLessActivity<ActivityEbookwebBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var murl: String?
   private final var title: String?


   @SensorsDataInstrumented
   @JvmStatic
   fun `initView$lambda-2`(var0: StudyReportActivity, var1: View) {
      Intrinsics.g(var0, "this$0");
      var0.finish();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private fun initWebView() {
      var var1: TPWebView = (this.getBinding() as ActivityEbookwebBinding).twvActivityEbookWeb;
      var var2: WebBuilder = new WebBuilder(this.murl);
      var2.mediaPlaybackRequiresUserGesture = false;
      var2.isAuthorization = true;
      var2.useWideViewPort = true;
      var2.loadWithOverviewMode = true;
      var2.cache = false;
      var2.isClearCache = true;
      var2.isSaveFormData = false;
      var2.displayZoomControls = false;
      var2.isJavaScriptCanOpenWindowsAutomatically = true;
      var2.isFileAccess = true;
      var2.hardware = true;
      var2.webNetCache = true;
      var2.keepScreenOn = true;
      var1.setWebAttribute(this, new WebSetting(var2), null);
      (this.getBinding() as ActivityEbookwebBinding)
         .twvActivityEbookWeb
         .addJavascriptInterface(new StudyReportActivity.CommonInteraction(this), "commInteract");
      var1 = (this.getBinding() as ActivityEbookwebBinding).twvActivityEbookWeb;
      var1.getSettings().setLoadWithOverviewMode(true);
      var1.getSettings().setDefaultTextEncodingName("utf-8");
      var1.setInitialScale(100);
      (this.getBinding() as ActivityEbookwebBinding).twvActivityEbookWeb.setWebViewClient(new WebViewClient(this) {
         final StudyReportActivity this$0;

         @Nullable
         public WebResourceResponse shouldInterceptRequest(@Nullable WebView var1, @Nullable WebResourceRequest var2) {
            return null;
         }

         public boolean shouldOverrideUrlLoading(@Nullable WebView var1, @Nullable java.lang.String var2) {
            return false;
         }
      });
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_ebookweb;
   }

   public open fun initArgus() {
      var var3: Bundle;
      var var6: java.lang.String;
      label26: {
         super.initArgus();
         var3 = this.getIntent().getExtras();
         if (var3 != null) {
            var6 = var3.getString("webUrl");
            if (var6 != null) {
               if (!StringsKt.K(var6, "https", false, 2, null)) {
                  var6 = StringsKt.E(var6, "http", "https", false, 4, null);
               }

               var var4: StringBuilder = new StringBuilder();
               Intrinsics.f(var6, "u");
               if (StringsKt.P(var6, "?", false, 2, null)) {
                  var var5: StringBuilder = new StringBuilder();
                  var5.append(var6);
                  var5.append("&t=");
                  var6 = var5.toString();
               } else {
                  var var10: StringBuilder = new StringBuilder();
                  var10.append(var6);
                  var10.append("?t=");
                  var6 = var10.toString();
               }

               var4.append(var6);
               var4.append(new Date().getTime());
               var6 = var4.toString();
               break label26;
            }
         }

         var6 = null;
      }

      this.murl = var6;
      var6 = null;
      if (var3 != null) {
         var6 = var3.getString("title");
      }

      this.title = var6;
      var var9: StringBuilder = new StringBuilder();
      var9.append("url: ");
      var9.append(this.murl);
      L.e(var9.toString());
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      if (Intrinsics.b(this.title, this.getString(string.report_learn))) {
         (this.getBinding() as ActivityEbookwebBinding).activityEbookwebTitle.rlTitle.setVisibility(8);
      } else {
         (this.getBinding() as ActivityEbookwebBinding).activityEbookwebTitle.rlTitle.setOnClickListener(new e(this));
         (this.getBinding() as ActivityEbookwebBinding).activityEbookwebTitle.tvTitle.setText(this.title);
      }

      this.initWebView();
   }

   protected open fun onDestroy() {
      super.onDestroy();
      (this.getBinding() as ActivityEbookwebBinding).twvActivityEbookWeb.destroy();
      var var1: CookieManager = CookieManager.getInstance();
      var1.removeSessionCookie();
      var1.removeAllCookie();
   }

   public open fun setTag(): String {
      var var1: java.lang.String = this.getString(string.report_learn);
      Intrinsics.f(var1, "getString(R.string.report_learn)");
      return var1;
   }

   inner class CommonInteraction {
      StudyReportActivity this$0;

      public final val productPower: String
         public final get() {
            return null;
         }



      @JavascriptInterface
      public fun closeWin() {
      }

      @JavascriptInterface
      public fun coutryCode(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getStudentID(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getToken(): String? {
         return null;
      }

      @JavascriptInterface
      public fun hostToDns(host: String): String? {
         return null;
      }

      @JavascriptInterface
      public fun isSupportHttpDns(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun languageType(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun requestWithDns(jsonStr: String) {
      }

      @JavascriptInterface
      public fun timeZone(): String? {
         return null;
      }

      @JavascriptInterface
      public fun toDubbingBook() {
      }

      @JavascriptInterface
      public fun toDubbingRead() {
      }

      @JavascriptInterface
      public fun toDubbingVideo() {
      }
   }
}
