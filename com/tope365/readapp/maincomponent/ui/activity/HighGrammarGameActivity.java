package com.tope365.readapp.maincomponent.ui.activity

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.BroadcastReceiver
import android.content.IntentFilter
import android.content.res.Configuration
import android.os.Bundle
import android.os.Handler
import android.text.TextUtils
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.Menu
import android.view.View
import android.view.Window
import android.view.View.OnClickListener
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings.PluginState
import android.webkit.WebSettings.RenderPriority
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommon.widget.BaseDialog
import com.readapp.basecommon.widget.DialogInterface
import com.readapp.basecommon.widget.webview.MyWebChromeClient
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper
import com.tope365.mvc.activity.BaseMvcActivity
import com.tope365.readapp.componentservice.login.LoginService
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.maincomponent.utils.GameWebViewLoadUtil
import com.tpln.core.exts.WindowKt
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.webview.TPWBUtilKt
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.builder.WebType
import java.io.Serializable
import kotlin.jvm.internal.Intrinsics

@Route(name = "语法训练游戏界面", path = "/maincomponent/grammargameplay")
open class HighGrammarGameActivity : BaseMvcActivity, OnClickListener {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var GAME_STATUS: Int
   private final val TAG: String
   public final var loginService: LoginService?
      private set
   private final var mGameUrl: String
   private final val mHandler: Handler
   private final var mModuleCode: String?
   private final var mName: String?
   private final var mPbLoading: ProgressBar?
   private final val mPlannerReceiver: BroadcastReceiver
   private final var mServiceId: String
   private final var mVersion: String?
   private final var mWebView: TPWebView?
   protected final val mWebViewClient: WebViewClient
   private final var mZipUrl: String?
   private final var netTypeChangeDialog: BaseDialog?
   private final var source: String?
   private final var stepId: String?


   private fun connectErrorDialog() {
      this.runOnUiThread(new m(this));
   }

   @JvmStatic
   fun `connectErrorDialog$lambda-10`(var0: HighGrammarGameActivity) {
      Intrinsics.g(var0, "this$0");
      if (!var0.isFinishing()) {
         if (var0.netTypeChangeDialog == null) {
            var0.netTypeChangeDialog = new BaseDialog()
               .create(var0)
               .setIsCancelable(false)
               .setIsCanceledOnTouchOutside(false)
               .setTitle(var0.getString(string.net_error_hint))
               .setContent(var0.getString(string.net_wifi_retry))
               .setAccept(var0.getString(string.net_set), new k(var0))
               .setCancel(var0.getString(string.ok), new h(var0));
         }

         if (var0.netTypeChangeDialog != null) {
            var0.netTypeChangeDialog.show();
         }
      }
   }

   @JvmStatic
   fun `connectErrorDialog$lambda-10$lambda-8`(var0: HighGrammarGameActivity, var1: Any, var2: DialogInterface) {
      Intrinsics.g(var0, "this$0");
      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onForceExitByNet", null, 2, null);
      }

      NetworkUtilsKt.openWifiSettings();
      var0.portraitScreen();
   }

   @JvmStatic
   fun `connectErrorDialog$lambda-10$lambda-9`(var0: HighGrammarGameActivity, var1: Any, var2: DialogInterface) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var2, "dialog");
      var2.dismiss();
      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onForceExitByNet", null, 2, null);
      }

      var0.portraitScreen();
   }

   @SuppressLint(["JavascriptInterface", "SetJavaScriptEnabled"])
   private fun initWebView() {
      var var1: TPWebView = this.findViewById(id.qim_webView_H5) as TPWebView;
      this.mWebView = var1;
      if (var1 != null) {
         var1.setWebChromeClient(new HighGrammarGameActivity.ProgressWebChromeClient(this));
         var1.setWebViewClient(this.mWebViewClient);
      }

      if (TextUtils.isEmpty(this.mGameUrl) || TextUtils.isEmpty(this.mModuleCode)) {
         this.showToast(this.getResources().getString(string.menu_data_error));
         this.portraitScreen();
      } else if (!NetworkUtilsKt.isNetConnected()) {
         this.showToast(this.getResources().getString(string.net_error));
         this.portraitScreen();
      } else {
         if (this.mWebView != null) {
            var var5: WebSettings = this.mWebView.getSettings();
            if (var5 != null) {
               var5.setJavaScriptEnabled(true);
               var5.setDomStorageEnabled(true);
               var5.setAllowFileAccess(true);
               var5.setAllowContentAccess(true);
               var5.setAllowFileAccessFromFileURLs(true);
               var5.setAllowUniversalAccessFromFileURLs(true);
               var5.setAppCacheEnabled(true);
               var5.setAppCachePath(GameWebViewLoadUtil.e().c(this.mName, this.mModuleCode));
               var5.setUseWideViewPort(true);
               var5.setLoadWithOverviewMode(true);
               var5.setCacheMode(-1);
               var5.setSupportMultipleWindows(true);
               var5.setGeolocationEnabled(true);
               var5.setNeedInitialFocus(true);
               var5.setSaveFormData(false);
               var5.setSavePassword(false);
               var5.setRenderPriority(RenderPriority.HIGH);
               var5.setPluginState(PluginState.ON);
               var5.setMixedContentMode(0);
               var5.setMediaPlaybackRequiresUserGesture(false);
               var5.setJavaScriptCanOpenWindowsAutomatically(true);
            }
         }

         var1 = this.mWebView;
         if (this.mWebView != null) {
            var var2: WebBuilder = new WebBuilder(GameWebViewLoadUtil.e().d(this.mName, this.mGameUrl, this.mZipUrl, this.mVersion, this.mModuleCode));
            var2.webType = WebType.HIGH_GRAMMAR;
            var2.mediaPlaybackRequiresUserGesture = false;
            var2.useWideViewPort = true;
            var2.loadWithOverviewMode = true;
            var2.cache = true;
            var2.isClearCache = true;
            var2.isSaveFormData = false;
            var2.displayZoomControls = false;
            var2.isJavaScriptCanOpenWindowsAutomatically = true;
            var2.hardware = true;
            var2.webNetCache = true;
            var var3: java.lang.String = GameWebViewLoadUtil.e().c(this.mName, this.mModuleCode);
            Intrinsics.f(var3, "getInstance()\n          …tPath(mName, mModuleCode)");
            var2.cacheDirPath = var3;
            var2.keepScreenOn = true;
            var2.gson = JsonUtil.INSTANCE
               .toJson(
                  MapsKt.k(
                     new Pair[]{
                        TuplesKt.a("source", this.source),
                        TuplesKt.a("stepId", this.stepId),
                        TuplesKt.a("serviceId", this.mServiceId),
                        TuplesKt.a("mModuleCode", this.mModuleCode),
                        TuplesKt.a("mVersion", this.mVersion),
                        TuplesKt.a("mName", this.mName)
                     }
                  )
               );
            var1.setWebAttribute(this, new WebSetting(var2), null);
         }
      }
   }

   @JvmStatic
   fun `onConfigurationChanged$lambda-11`(var0: HighGrammarGameActivity) {
      Intrinsics.g(var0, "this$0");
      var0.finish();
   }

   @SuppressLint(["SourceLockedOrientationActivity"])
   private fun portraitScreen() {
      this.setRequestedOrientation(1);
   }

   private fun registPlannerReceiver() {
      if (InternationalConfig.getStatus("planner")) {
         var var1: IntentFilter = new IntentFilter();
         var1.addAction("planner_action_finish_orderly_task");
         this.registerReceiver(this.mPlannerReceiver, var1);
      }
   }

   private fun showExitDialog() {
      this.GAME_STATUS = 4;
      if (this.mWebView != null) {
         TPWebView.callJSMethod$default(this.mWebView, "onPause", null, 2, null);
      }

      this.runOnUiThread(new l(this));
   }

   @JvmStatic
   fun `showExitDialog$lambda-7`(var0: HighGrammarGameActivity) {
      Intrinsics.g(var0, "this$0");
      var var2: Dialog = new Dialog(var0);
      var2.setCancelable(false);
      var var1: Window = var2.getWindow();
      if (var1 != null) {
         var1.setGravity(17);
      }

      var var3: Window = var2.getWindow();
      if (var3 != null) {
         var3.setBackgroundDrawableResource(17170445);
      }

      var var6: View = LayoutInflater.from(var0).inflate(layout.dialog_exit_grammar, null, false);
      var var4: TextView = var6.findViewById(id.grammar_game_finish) as TextView;
      var var5: TextView = var6.findViewById(id.grammar_game_continue) as TextView;
      var var7: ImageView = var6.findViewById(id.grammar_game_finish_cancle) as ImageView;
      var4.setOnClickListener(new i(var0, var2));
      var5.setOnClickListener(new j(var0, var2, var1));
      var7.setOnClickListener(new g(var0, var2, var1));
      var2.setContentView(var6);
      var2.show();
   }

   @JvmStatic
   fun `showExitDialog$lambda-7$lambda-4`(var0: HighGrammarGameActivity, var1: Dialog, var2: View) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$dialog");
      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onStopWnd", null, 2, null);
      }

      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onClosedByClient", null, 2, null);
      }

      var1.dismiss();
      var0.portraitScreen();
   }

   @JvmStatic
   fun `showExitDialog$lambda-7$lambda-5`(var0: HighGrammarGameActivity, var1: Dialog, var2: Window, var3: View) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$dialog");
      var0.GAME_STATUS = 3;
      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onResume", null, 2, null);
      }

      var1.dismiss();
      if (var2 != null) {
         WindowKt.hideSystemUI(var2);
      }
   }

   @JvmStatic
   fun `showExitDialog$lambda-7$lambda-6`(var0: HighGrammarGameActivity, var1: Dialog, var2: Window, var3: View) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "$dialog");
      var0.GAME_STATUS = 3;
      if (var0.mWebView != null) {
         TPWebView.callJSMethod$default(var0.mWebView, "onResume", null, 2, null);
      }

      var1.dismiss();
      if (var2 != null) {
         WindowKt.hideSystemUI(var2);
      }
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

   public open fun initBefore() {
      var var5: Bundle = this.getIntent().getExtras();
      var var3: Serializable;
      if (var5 != null) {
         var3 = var5.getSerializable("gameInfo");
      } else {
         var3 = null;
      }

      var var6: GameModel = var3 as GameModel;
      if (var3 as GameModel != null) {
         var var7: java.lang.String;
         if (TextUtils.isEmpty(var6.getServerId())) {
            var7 = "";
         } else {
            var7 = var6.getServerId();
            Intrinsics.f(var7, "serverId");
         }

         this.mServiceId = var7;
         var var8: java.lang.String;
         if (TextUtils.isEmpty(var6.getGameUrl())) {
            var8 = "";
         } else {
            var8 = var6.getGameUrl();
            Intrinsics.f(var8, "gameUrl");
         }

         this.mGameUrl = var8;
         var var9: java.lang.String;
         if (TextUtils.isEmpty(var6.getZipUrl())) {
            var9 = "";
         } else {
            var9 = var6.getZipUrl();
         }

         this.mZipUrl = var9;
         var var10: java.lang.String;
         if (TextUtils.isEmpty(var6.getVersion())) {
            var10 = "0";
         } else {
            var10 = var6.getVersion();
         }

         this.mVersion = var10;
         var var11: java.lang.String;
         if (TextUtils.isEmpty(var6.getModuleCode())) {
            var11 = "100";
         } else {
            var11 = var6.getModuleCode();
         }

         this.mModuleCode = var11;
         var var12: java.lang.String;
         if (TextUtils.isEmpty(var6.getName())) {
            var12 = "grammar";
         } else {
            var12 = var6.getName();
         }

         this.mName = var12;
      }

      var var1: Long;
      if (var5 != null) {
         var1 = var5.getLong("CheckPointId", 0L);
      } else {
         var1 = 0L;
      }

      var var13: java.lang.String;
      if (var1 > 0L) {
         var13 = java.lang.String.valueOf(var1);
      } else {
         var13 = "";
      }

      this.stepId = var13;
      var var14: java.lang.String = null;
      if (var5 != null) {
         var14 = var5.getString("source", "");
      }

      this.source = var14;
   }

   public open fun initView() {
      this.registPlannerReceiver();
      if (!TextUtils.isEmpty(this.mGameUrl) && !TextUtils.isEmpty(this.source)) {
         ARouter.getInstance().inject(this);
         this.setRequestedOrientation(0);
         this.getWindow().setFlags(1024, 1024);
         var var1: Window = this.getWindow();
         if (var1 != null) {
            WindowKt.hideSystemUI(var1);
         }

         this.mPbLoading = this.findViewById(id.grammar_pb_loading) as ProgressBar;
         this.initWebView();
      } else {
         this.showToast(this.getResources().getString(string.menu_data_error));
         this.portraitScreen();
      }
   }

   public open fun initdata() {
   }

   public open fun onConfigurationChanged(newConfig: Configuration) {
      Intrinsics.g(var1, "newConfig");
      super.onConfigurationChanged(var1);
      this.mHandler.postDelayed(new n(this), 300L);
   }

   protected open fun onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages(null);

      var var10000: Exception;
      label57: {
         try {
            if (InternationalConfig.getStatus("planner")) {
               this.unregisterReceiver(this.mPlannerReceiver);
            }
         } catch (Exception var7) {
            var10000 = var7;
            break label57;
         }

         var var1: TPWebView;
         try {
            var1 = this.mWebView;
         } catch (Exception var6) {
            var10000 = var6;
            break label57;
         }

         if (var1 != null) {
            try {
               var1.loadUrl("about:blank");
               SensorsDataAutoTrackHelper.loadUrl2(var1, "about:blank");
            } catch (Exception var5) {
               var10000 = var5;
               break label57;
            }
         }

         try {
            TPWBUtilKt.clearCookie();
            var1 = this.mWebView;
         } catch (Exception var4) {
            var10000 = var4;
            break label57;
         }

         if (var1 != null) {
            try {
               var1.destroy();
            } catch (Exception var3) {
               var10000 = var3;
               break label57;
            }
         }

         try {
            this.mWebView = null;
            return;
         } catch (Exception var2) {
            var10000 = var2;
         }
      }

      var10000.printStackTrace();
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent): Boolean {
      Intrinsics.g(var2, "event");
      if (var1 == 4) {
         this.GAME_STATUS = 4;
         if (this.mWebView != null) {
            TPWebView.callJSMethod$default(this.mWebView, "onPause", null, 2, null);
         }

         this.showExitDialog();
         var var4: Window = this.getWindow();
         if (var4 != null) {
            WindowKt.hideSystemUI(var4);
         }

         return true;
      } else {
         return super.onKeyDown(var1, var2);
      }
   }

   public open fun onOptionsMenuClosed(menu: Menu) {
      Intrinsics.g(var1, "menu");
      super.onOptionsMenuClosed(var1);
      this.GAME_STATUS = 2;
      if (this.mWebView != null) {
         TPWebView.callJSMethod$default(this.mWebView, "onStopWnd", null, 2, null);
      }
   }

   protected open fun onResume() {
      if (this.mWebView != null) {
         this.mWebView.onResume();
      }

      var var2: java.lang.String = this.TAG;
      Intrinsics.f(this.TAG, "TAG");
      L.dl(var2, "onResume   ");
      if (this.mWebView != null) {
         this.mWebView.requestLayout();
      }

      super.onResume();
      var var4: Window = this.getWindow();
      if (var4 != null) {
         WindowKt.hideSystemUI(var4);
      }

      this.GAME_STATUS = 1;
      if (this.mWebView != null) {
         TPWebView.callJSMethod$default(this.mWebView, "onStartWnd", null, 2, null);
      }
   }

   protected open fun onStop() {
      super.onStop();
      this.GAME_STATUS = 2;
      if (this.mWebView != null) {
         TPWebView.callJSMethod$default(this.mWebView, "onStopWnd", null, 2, null);
      }
   }

   protected open fun onUserLeaveHint() {
      super.onUserLeaveHint();
      this.GAME_STATUS = 2;
      if (this.mWebView != null) {
         TPWebView.callJSMethod$default(this.mWebView, "onStopWnd", null, 2, null);
      }
   }

   public open fun reflash() {
   }

   public open fun setHasWL(): Boolean {
      return false;
   }

   public open fun setTag(): String {
      var var1: java.lang.String = this.getString(string.initiation_game_play);
      Intrinsics.f(var1, "getString(R.string.initiation_game_play)");
      return var1;
   }

   public open fun setXMLView(): Int {
      return layout.activity_grammar_game;
   }

   private inner class ProgressWebChromeClient : MyWebChromeClient {
      HighGrammarGameActivity this$0;


      public open fun onConsoleMessage(message: String?, lineNumber: Int, sourceID: String?) {
      }

      public open fun onProgressChanged(view: WebView, newProgress: Int) {
      }
   }
}
