package com.tpln.dub.studycircle.activity

import android.content.Context
import android.view.View
import android.webkit.JavascriptInterface
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.core.router.provider.DubProvider
import com.tpln.dub.BaseDubActivity
import com.tpln.dub.databinding.DubActivityEbookDetailBinding
import com.tpln.dub.studycircle.viewmode.StudyCircleViewMode
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.webview.TPWebView

@Route(name = "DUB_EBook_webview", path = "/dub/circle/ebooklistdetailview")
open class EbookListDetailViewActivity : BaseDubActivity<DubActivityEbookDetailBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val dubProvider: DubProvider?
      private final get() {
         return null;
      }

   private final var ebookKind: Int?
   private final var mTimeOutCount: Int
   private final val mViewModel: StudyCircleViewMode
      private final get() {
         return null;
      }

   private final var mcontext: Context?
   private final var strAttentionId: String?
   private final var strStudentEbookId: String?
   private final val tpWebView: TPWebView
      private final get() {
         return null;
      }



   @SensorsDataInstrumented
   @JvmStatic
   fun `assignViews$lambda-1`(var0: EbookListDetailViewActivity, var1: View) {
   }

   private fun clearAllCookies() {
   }

   private fun initWebView() {
   }

   private fun loadUrl(url: String?) {
   }

   open fun `_$_clearFindViewByIdCache`() {
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun assignViews() {
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public open fun initArgus() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun isShowProtection(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 0L;
   }

   protected open fun onDestroy() {
   }

   public fun shouldOverrideUrlLoading(url: String?): Boolean {
      return false;
   }

   public fun synAndLoad() {
   }

   inner class CommonInteraction {
      EbookListDetailViewActivity this$0;

      public final val studentID: String
         public final get() {
            return null;
         }

      public final val token: String
         public final get() {
            return null;
         }



      @JavascriptInterface
      public fun coutryCode(): String {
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
      public fun timeZone(): String {
         return null;
      }

      @JavascriptInterface
      public fun updateFav(isFav: Boolean) {
      }
   }
}
