package com.tope365.readapp.maincomponent.ui.activity.webview

import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.basecommon.commonutils.Utils
import com.readapp.basecommon.utils.MyUtils
import com.readapp.basecommonnet.cookie.CookieUtils
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil
import com.tope365.readapp.maincomponent.utils.WebUrlConfigUtil.WebUrlEntity
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.module.common.BaseCalenderWebViewActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.refactor.R.string
import kotlin.jvm.internal.Intrinsics

@Route(name = "观影日历", path = "/maincomponent/calendarwebview")
class CalendarWebViewActivity : BaseCalenderWebViewActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;


   private fun loadUrl() {
      if (!NetworkUtilsKt.isNetConnected()) {
         this.webViewLoadUrl(null);
      } else {
         WebUrlConfigUtil.b(this.getApplication(), new com.tope365.readapp.maincomponent.ui.activity.webview.a(this));
      }
   }

   @JvmStatic
   fun `loadUrl$lambda-0`(var0: CalendarWebViewActivity, var1: WebUrlEntity) {
      Intrinsics.g(var0, "this$0");
      Intrinsics.g(var1, "webUrlEntity");
      if (var1.data != null && var1.data.calendarUrl != null && var1.data.calendarUrl.url != null) {
         var0.webViewLoadUrl(var1.data.calendarUrl.url);
         return;
      } else {
         UIExtsKt.toast$default(var0, MyUtils.getString(string.person_info_init_fail), 0, 2, null);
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

   public open fun bindVm(): BaseViewModel? {
      return this.getBaseViewModel();
   }

   public open fun initData() {
      this.showProgress();
      CookieUtils.getInstance(Utils.getApp()).synCookies(this.getKUrl());
      this.loadUrl();
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      this.initWebView();
   }

   public open fun setTag(): String {
      return "听读数据";
   }
}
