package com.tope365.readapp.maincomponent.ui.activity.webview

import android.view.View
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.basecommon.commonutils.Utils
import com.readapp.basecommonnet.cookie.CookieUtils
import com.tpln.module.common.BaseCalenderWebViewActivity
import com.tpln.mvvm.viewmodel.BaseViewModel

@Route(name = "教师平台", path = "/maincomponent/teacherweb")
class TeacherWebViewActivity : BaseCalenderWebViewActivity {
   open public java.util.Map<Integer, View> _$_findViewCache;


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
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      this.setKUrl(java.lang.String.valueOf(this.getIntent().getStringExtra("url")));
      this.initWebView();
      this.webViewLoadUrl(this.getKUrl());
   }

   public open fun setTag(): String {
      return "教师平台";
   }
}
