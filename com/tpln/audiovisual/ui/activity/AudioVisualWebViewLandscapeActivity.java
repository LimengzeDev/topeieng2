package com.tpln.audiovisual.ui.activity

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.os.Bundle
import android.view.KeyEvent
import android.webkit.WebView
import com.tpln.audiovisual.ui.dialog.VolumeDialog
import com.tpln.audiovisual.ui.utils.VolumeChangeUtil
import com.tpln.core.router.provider.BookAssistProvider
import com.tpln.core.router.provider.EyeProtectionProvider
import com.tpln.core.utils.net.NetChangeWatcher
import com.tpln.mvvm.activity.StateBarLessActivity
import com.tpln.webview.HomeKeyReceiver
import com.tpln.webview.TPWebView
import com.tpln.webview.builder.GameStatus
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.builder.WebType
import com.tpln.webview.databinding.ActivityWebviewShowBinding
import com.tpln.webview.listener.ExtraWebViewListener
import java.util.HashMap
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import me.jessyan.autosize.internal.CancelAdapt

open class AudioVisualWebViewLandscapeActivity : StateBarLessActivity<ActivityWebviewShowBinding>, CancelAdapt, ExtraWebViewListener {
   private final var bookAssist: BookAssistProvider?
   private final var eyeProtection: EyeProtectionProvider?
   private final var isCanClose: Boolean
   private final var isClose: Boolean
   private final var isInitOk: Boolean
   private final var isShowErrorUrl: Boolean
   private final var mEbookUploadInfoJob: Job?
   private final var mGameStatus: Int
   private final var mHeaders: HashMap<String, String>
   private final var mHomeKeyReceiver: HomeKeyReceiver?
   private final val mNextPageReceiver: BroadcastReceiver
   private final val mPlannerReceiver: BroadcastReceiver
   private final var mVolumeChangeUtil: VolumeChangeUtil?
   private final var mVolumeDialog: VolumeDialog?
   private final var mWebSetting: WebSetting?
   private final var mWebType: WebType
   private final var mbackEnable: Boolean
   private final val netChangeWatcher: NetChangeWatcher
   private final val receiver: BroadcastReceiver
   private final val scope: CoroutineScope
   private final val tpWebView: TPWebView
      private final get() {
         return null;
      }



   private fun ebookBack() {
   }

   private fun finishSkipOrientation() {
   }

   private fun initSysHomeListener() {
   }

   private fun registPlannerReceiver() {
   }

   private fun registPluginLoadReceiver() {
   }

   private fun registerNextPageReceiver() {
   }

   private fun sendEbookUploadInfoBroadcast() {
   }

   private fun showExitDialog() {
   }

   private fun showGameExitDialog() {
   }

   public fun callJSMethod(gameStatus: GameStatus) {
   }

   public open fun callJSMethod(method: String?) {
   }

   public open fun callJSMethod(method: String?, params: String?) {
   }

   public open fun callJSMethodForValue(method: String?): String? {
      return null;
   }

   @SuppressLint(["SourceLockedOrientationActivity"])
   public open fun closeWin() {
   }

   public open fun connectError() {
   }

   public open fun finish() {
   }

   public open fun getGameStatus(): Int {
      return 0;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun getStaySeconds(): Long {
      return 0L;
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

   public open fun isCanClose(isCanClose: Boolean) {
   }

   protected open fun onCreate(savedInstanceState: Bundle?) {
   }

   protected open fun onDestroy() {
   }

   public open fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
      return false;
   }

   public open fun onOpenRace(gameUrl: String) {
   }

   public open fun onPageLoadErrorPage(url: String?) {
   }

   public open fun onPageLoadFinished(url: String?) {
   }

   public open fun onPageStarted(url: String?) {
   }

   protected open fun onPause() {
   }

   protected open fun onResume() {
   }

   protected open fun onStart() {
   }

   protected open fun onStop() {
   }

   public open fun onWindowFocusChanged(hasFocus: Boolean) {
   }

   public open fun returnAchievement() {
   }

   public open fun setBackEnable(enable: Boolean) {
   }

   public open fun shouldOverrideUrlLoading(webView: WebView?, url: String?): Boolean {
      return false;
   }

   public open fun showTranslateDialog(paramBookId: String, paramTranslateType: Int, paramContent: String) {
   }
}
