package com.tope365.readapp.maincomponent.ui.activity.help

import android.net.http.SslError
import android.os.Bundle
import android.view.View
import android.webkit.SslErrorHandler
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.common.mvvm.base.BaseBlueTitleActivity
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity
import com.tpln.core.storage.TPSKV
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.HelpActivityMainQuestionBinding
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.builder.WebType
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

@Route(name = "常见问题", path = "/maincomponent/mainquestion")
class MainQuestionWebViewActivity : BaseBlueTitleActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var binding: HelpActivityMainQuestionBinding?


   @JvmStatic
   fun `init$lambda-1`(var0: MainQuestionWebViewActivity, var1: WebUrlEntity) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "webUrlEntity");
      if (var1.data != null && var1.data.commonProblemUrl != null && var1.data.commonProblemUrl.url != null) {
         if (var0.binding != null) {
            var var9: TPWebView = var0.binding.webView;
            if (var0.binding.webView != null) {
               var var4: StringBuilder = new StringBuilder();
               var4.append(var1.data.commonProblemUrl.url);
               var4.append("?productPower=");
               var4.append(TPSKV.INSTANCE.getProductType());
               var var5: WebBuilder = new WebBuilder(var4.toString());
               var5.webType = WebType.WEB;
               var5.isFileAccess = true;
               var5.useWideViewPort = true;
               var5.loadWithOverviewMode = true;
               var5.displayZoomControls = true;
               var5.loadWithOverviewMode = true;
               var5.isBlockLongClick = true;
               var5.isJavaScriptCanOpenWindowsAutomatically = true;
               var9.setWebAttribute(var0, new WebSetting(var5), null);
            }
         }

         var var6: TPWebView = null;
         if (var0.binding != null) {
            var6 = var0.binding.webView;
         }

         if (var6 != null) {
            var6.setWebViewClient(new WebViewClient(var0) {
               final MainQuestionWebViewActivity this$0;

               public void onPageFinished(@NotNull WebView var1, @NotNull java.lang.String var2) {
               }

               public void onReceivedSslError(@NotNull WebView var1, @NotNull SslErrorHandler var2, @NotNull SslError var3) {
               }

               @Nullable
               public WebResourceResponse shouldInterceptRequest(@Nullable WebView var1, @Nullable WebResourceRequest var2) {
                  return null;
               }

               public boolean shouldOverrideUrlLoading(@NotNull WebView var1, @NotNull java.lang.String var2) {
                  return false;
               }
            });
         }

         return;
      } else {
         var0.showToast(var0.getResources().getString(string.maincomponent_help_initialize_error));
      }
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

   public open fun init() {
      this.showLoadDialog(this.getResources().getString(string.maincomponent_help_upload));
      WebUrlConfigUtil.b(this.getApplication(), new u(this));
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
      super.onCreate(var1);
      this.binding = this.setContentViewOnlyLeft(layout.help_activity_main_question, this.getResources().getString(string.maincomponent_help_issue)) as HelpActivityMainQuestionBinding;
      this.init();
   }
}
