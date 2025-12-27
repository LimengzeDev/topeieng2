package com.tpln.module.home.lotterydraw

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebView
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.utils.LDBus
import com.tpln.webview.TPWebView
import com.tpln.webview.WebViewLandscapeActivity
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.databinding.ActivityWebviewShowBinding
import com.tpln.webview.interation.WebCommonInteraction
import com.tpln.webview.listener.WebViewListener
import java.io.Serializable

@Route(name = "抽奖续费H5页面", path = "/maincomponent/main_sub/lottery_draw_web")
class LotteryDrawWebActivity : WebViewLandscapeActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var currentLotteryDrawInfo: LotteryDrawInfo?
   private final var statusChanged: Boolean


   override fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   override fun `_$_findCachedViewById`(var1: Int): View? {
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

   public override fun finish() {
      if (this.statusChanged && this.currentLotteryDrawInfo != null) {
         LDBus.INSTANCE.sendSpecial("LD_BUS_HOME_LOTTERY_DRAW_STATUS", this.currentLotteryDrawInfo);
      }

      super.finish();
   }

   public override fun initView() {
      var var6: Serializable;
      label28: {
         super.initView();
         var var1: Intent = this.getIntent();
         if (var1 != null) {
            var var5: Bundle = var1.getExtras();
            if (var5 != null) {
               var6 = var5.getSerializable("webSettingKey");
               break label28;
            }
         }

         var6 = null;
      }

      var var4: WebSetting = var6 as WebSetting;
      var var7: View = (this.getBinding() as ActivityWebviewShowBinding).rootLayout.getChildAt(0);
      if (var7 is TPWebView) {
         var var3: TPWebView = var7 as TPWebView;
         var var8: java.lang.String = null;
         if (var4 != null) {
            var8 = var4.getGson();
         }

         var3.addJavascriptInterface(new LotteryDrawWebActivity.LotteryDrawWebInteraction(this, this, var3, var8, this), "commInteract");
      }

      var var9: Intent = this.getIntent();
      if (var9 != null) {
         var var10: Bundle = var9.getExtras();
         if (var10 != null) {
            var6 = var10.getSerializable("lottery_draw_infos");
            if (var6 != null) {
               this.currentLotteryDrawInfo = var6 as LotteryDrawInfo;
            }
         }
      }
   }

   inner class LotteryDrawWebInteraction(context: Context?, webView: WebView?, gson: String?, mWebViewListener: WebViewListener?) : WebCommonInteraction {
      LotteryDrawWebActivity this$0;


      @JavascriptInterface
      public fun changeLotteryStatus(lotteryStatus: String) {
      }
   }
}
