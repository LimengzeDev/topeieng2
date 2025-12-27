package com.tpln.tpetp.activity

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.os.Handler
import android.view.KeyEvent
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import com.alibaba.android.arouter.facade.annotation.Route
import com.tpln.core.router.provider.SmartGoHomeService
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.core.utils.tts.TextToSpeechProxy
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.tpetp.databinding.EtpActivityGameWebBinding
import com.tpln.tpetp.dict.DictProvider
import com.tpln.tpetp.provider.ETPWebLoadService
import com.tpln.tpetp.provider.EtpProvider
import com.tpln.tpetp.provider.ETPWebLoadService.onLoginListener
import com.tpln.tpetp.utils.ETPVolumeChangeUtil
import com.tpln.tpetp.view.ETPDialogInterface
import com.tpln.tpetp.view.ETPWebChromeClient
import com.tpln.tpetp.view.EtpBaseDialog
import com.tpln.tpetp.viewmodel.EtpOneViewModel
import com.tpln.webview.TPWebView

@Route(name = "ETP游戏页面", path = "/etp/game")
class ETPGameWebViewActivity : UiStateActivity<EtpActivityGameWebBinding> {
   private final val ETP_TYPE_ONE: Int
   private final val ETP_TYPE_TWO: Int
   private final var KUrl: String
   protected final var chapterId: String?
      internal set
   private final var classId: String?
   public final var dictProvider: DictProvider?
      private set
   public final var etpProvider: EtpProvider?
      private set
   private final var etp_type: Int
   protected final var friendId: String?
      internal set
   private final var hideNext: Boolean
   private final var isGoToHome: Boolean
   private final var isScreenOff: Boolean
   private final var isSecurityShow: Boolean
   private final var isWifi: Int
   public final var loadService: ETPWebLoadService?
      private set
   protected final var loginListener: onLoginListener
      internal set
   private final var mActivity: Activity?
   private final val mSmartGoHomeService: SmartGoHomeService?
      private final get() {
         return null;
      }

   private final val mStatisticService: StatisticService?
      private final get() {
         return null;
      }

   private final var mTimeOutCount: Int
   protected final var mtoken: String
      internal set
   public final var mwebHandler: Handler
      internal set
   private final val netChangeWatcher: NetChangeWatcher
   private final var netTypeChangeDialog: ETPDialogInterface?
   private final val padType: String
   protected final var playerId: String?
      internal set
   public final var runnable: Runnable
      internal set
   protected final var serviceId: String?
      internal set
   private final var soundDialog: EtpBaseDialog?
   protected final var source: String?
      internal set
   private final val textToSpeechProxy: TextToSpeechProxy
   private final val tpWebView: TPWebView
      private final get() {
         return null;
      }

   private final var type: Int
   private final var url: String?
   public final val viewModel: EtpOneViewModel
      public final get() {
         return null;
      }

   private final var volumeChangeUtil: ETPVolumeChangeUtil?


   @JvmStatic
   fun `runnable$lambda-0`(var0: ETPGameWebViewActivity) {
   }

   private fun showExitDialog() {
   }

   @JvmStatic
   fun `showExitDialog$lambda-3`(var0: ETPGameWebViewActivity) {
   }

   private fun showSoundDialog(etpType: Int, stringResEtp2: Int, stringResDefault: Int) {
   }

   public open fun bindVm(): BaseViewModel {
      return null;
   }

   public fun connectErrorDialog() {
   }

   public open fun finish() {
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   protected fun getWebViewClient(): WebViewClient {
      return null;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public fun initVolumeListener() {
   }

   public open fun isShowProtection(): Boolean {
      return false;
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected open fun onStart() {
   }

   public open fun onWindowFocusChanged(hasFocus: Boolean) {
   }

   public fun reflash() {
   }

   protected fun shouldOverrideUrlLoading(view: WebView?, url: String): Boolean {
      return false;
   }

   inner class CommonInteraction {
      ETPGameWebViewActivity this$0;

      public final val sourceType: String?
         public final get() {
            return null;
         }

      public final val studentID: String?
         public final get() {
            return null;
         }



      @JvmStatic
      fun `connectError$lambda-4`(var0: ETPGameWebViewActivity) {
      }

      @JvmStatic
      fun `getSource$lambda-1`(var0: java.lang.String, var1: ETPGameWebViewActivity) {
      }

      @JvmStatic
      fun `relogin$lambda-0`(var0: ETPGameWebViewActivity) {
      }

      @JvmStatic
      fun `toClose$lambda-3`(var0: ETPGameWebViewActivity) {
      }

      @JvmStatic
      fun `toRead$lambda-2`(var0: ETPGameWebViewActivity) {
      }

      @JavascriptInterface
      public fun closeWin() {
      }

      @JavascriptInterface
      public fun connectError() {
      }

      @JavascriptInterface
      public fun coutryCode(): String {
         return null;
      }

      @JavascriptInterface
      public fun getChapterId(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getClassId(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getDeviceType(): String {
         return null;
      }

      @JavascriptInterface
      public fun getFriendId(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getPlayerId(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getRecommendMode(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun getRegisterSource(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun getServiceId(): String? {
         return null;
      }

      @JavascriptInterface
      public fun getSource(html: String) {
      }

      @JavascriptInterface
      public fun getToken(): String {
         return null;
      }

      @JavascriptInterface
      public fun getUserChoiceLanguage(): String {
         return null;
      }

      @JavascriptInterface
      public fun hideNext(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun hostToDns(host: String): String? {
         return null;
      }

      @JavascriptInterface
      public fun isCanContinue(type: Int, isDone: Boolean): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun isFromRecommend(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun isGameOver() {
      }

      @JavascriptInterface
      public fun isScreenOff(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun isSupportHttpDns(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun jSBindTrack(trackCode: String?, content: String?) {
      }

      @JavascriptInterface
      public fun languageType(): Int {
         return 0;
      }

      @JavascriptInterface
      public fun needReturnRecommend(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun productPower(): String {
         return null;
      }

      @JavascriptInterface
      public fun queryClassifyCardWords(wordsClassifyList: String): String {
         return null;
      }

      @JavascriptInterface
      public fun queryWordTranslate(targetWord: String) {
      }

      @JavascriptInterface
      public fun relogin() {
      }

      @JavascriptInterface
      public fun requestWithDns(jsonStr: String) {
      }

      @JavascriptInterface
      public fun securePwdDetection() {
      }

      @JavascriptInterface
      public fun showReportDialog(objectID: String, sentenceIndex: Int, status: String, sentenceContent: String?) {
      }

      @JavascriptInterface
      public fun showWordPhonation(targetWord: String, type: String) {
      }

      @JavascriptInterface
      public fun subError(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun switchStatus(): Boolean {
         return false;
      }

      @JavascriptInterface
      public fun timeZone(): String {
         return null;
      }

      @JavascriptInterface
      @SuppressLint(["SimpleDateFormat"])
      public fun timeZoneConvert(time: Long, format: String?): String {
         return null;
      }

      @JavascriptInterface
      public fun toClose() {
      }

      @JavascriptInterface
      public fun toRead() {
      }

      @JavascriptInterface
      public fun toRecommend() {
      }
   }

   inner class ProgressWebChromeClient(context: Context) : ETPWebChromeClient {
      ETPGameWebViewActivity this$0;


      public open fun onProgressChanged(view: WebView, newProgress: Int) {
      }
   }
}
