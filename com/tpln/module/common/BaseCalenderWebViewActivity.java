package com.tpln.module.common

import android.view.KeyEvent
import android.view.View
import android.webkit.CookieManager
import android.webkit.WebView
import com.readapp.basecommon.BaseNetUrl
import com.readapp.basecommon.utils.MyUtils
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.tpln.core.utils.L
import com.tpln.core.utils.ToastUtils
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityWebviewCalendarBinding
import com.tpln.view.dialog.LoadingDialog
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.listener.WebViewListener
import java.util.LinkedHashMap
import org.jetbrains.annotations.Nullable

abstract class BaseCalenderWebViewActivity : UiStateActivity<ActivityWebviewCalendarBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var KUrl: String
      internal set
   private final var calendarUrl: String?
   private final var loadingDialog: LoadingDialog?
   private final var mTimeOutCount: Int

   open fun BaseCalenderWebViewActivity() {
      this._$_findViewCache = new LinkedHashMap<>();
      super();
      var var1: StringBuilder = new StringBuilder();
      var1.append(BaseNetUrl.getH5BaseUrl());
      var1.append("/teacher_film_date/date_list");
      this.KUrl = var1.toString();
   }

   private fun clearAllCookies() {
      var var1: CookieManager = CookieManager.getInstance();
      var1.removeSessionCookie();
      var1.removeAllCookie();
   }

   open fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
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

   public fun disProgress() {
      if (this.loadingDialog != null) {
         this.loadingDialog.dismiss();
      }
   }

   public open fun getLayoutId(): Int {
      return layout.activity_webview_calendar;
   }

   public fun initWebView() {
      var var3: TPWebView = (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender;
      var var2: WebBuilder = new WebBuilder("");
      var2.mediaPlaybackRequiresUserGesture = false;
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
      var3.setWebAttribute(this, new WebSetting(var2), new WebViewListener(this) {
         final BaseCalenderWebViewActivity this$0;

         public void callJSMethod(@Nullable java.lang.String var1) {
         }

         public void callJSMethod(@Nullable java.lang.String var1, @Nullable java.lang.String var2) {
         }

         public void closeWin() {
         }

         public void isCanClose(boolean var1) {
         }

         public void onPageLoadErrorPage(@Nullable java.lang.String var1) {
         }

         public void onPageLoadFinished(@Nullable java.lang.String var1) {
         }

         public void onPageStarted(@Nullable java.lang.String var1) {
         }

         public boolean shouldOverrideUrlLoading(@Nullable WebView var1, @Nullable java.lang.String var2) {
            return false;
         }
      });
      var var4: TPWebView = (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender;
      var4.getSettings().setLoadWithOverviewMode(true);
      var4.getSettings().setDefaultTextEncodingName("utf-8");
      var4.setInitialScale(100);
   }

   protected open fun onDestroy() {
      super.onDestroy();
      (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.destroy();
      this.clearAllCookies();
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      if (var1 == 4 && (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.canGoBack()) {
         (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.goBack();
         return true;
      } else {
         return super.onKeyDown(var1, var2);
      }
   }

   protected open fun onPause() {
      (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.onPause();
      super.onPause();
   }

   protected open fun onResume() {
      (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.onResume();
      super.onResume();
   }

   protected fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
      if (!NetworkUtilsKt.isNetConnected()) {
         (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.loadErrorHtml();
         ToastUtils.show(this.getApplication(), MyUtils.getString(string.spoken_internet_fail));
      } else {
         var var3: Int = 0;
         if (var2 != null) {
            var3 = 0;
            if (StringsKt.P(var2, "/timeout", false, 2, null)) {
               var3 = 1;
            }
         }

         if (var3) {
            L.el(" === ", "shouldOverrideUrlLoading = timeout");
            var3 = this.mTimeOutCount + 1;
            this.mTimeOutCount += 1;
            if (var3 < 10) {
               this.clearAllCookies();
            } else {
               (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.loadErrorHtml();
            }
         } else if (var2 != null && var1 != null) {
            var1.loadUrl(var2);
            SensorsDataAutoTrackHelper.loadUrl2(var1, var2);
         }
      }

      return true;
   }

   public fun showProgress() {
      if (this.loadingDialog == null) {
         this.loadingDialog = new LoadingDialog(this, null, null, <unrepresentable>.INSTANCE);
      }

      if (this.loadingDialog != null) {
         this.loadingDialog.show();
      }
   }

   public fun webViewLoadUrl(url: String?) {
      if (var1 == null) {
         (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender.loadErrorHtml();
         ToastUtils.show(this.getApplication(), MyUtils.getString(string.spoken_internet_fail));
      } else {
         this.calendarUrl = var1;
         var var2: TPWebView = (this.getBinding() as ActivityWebviewCalendarBinding).twbActivityWebviewCalender;
         var2.loadUrl(var1);
         SensorsDataAutoTrackHelper.loadUrl2(var2, var1);
      }
   }
}
