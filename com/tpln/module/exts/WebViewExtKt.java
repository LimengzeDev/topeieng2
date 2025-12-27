package com.tpln.module.exts

import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.base.constants.ConstantsKt
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebType
import java.util.Date

public fun openCommonGame(url: String?) {
   if (var0 != null) {
      var var1: Postcard = ARouter.getInstance().build("/web/portrait");
      if (!StringsKt.K(var0, "https", false, 2, null)) {
         var0 = StringsKt.E(var0, "http", "https", false, 4, null);
      }

      var var2: StringBuilder = new StringBuilder();
      if (StringsKt.P(var0, "?", false, 2, null)) {
         var var3: StringBuilder = new StringBuilder();
         var3.append(var0);
         var3.append("&t=");
         var0 = var3.toString();
      } else {
         var var9: StringBuilder = new StringBuilder();
         var9.append(var0);
         var9.append("?t=");
         var0 = var9.toString();
      }

      var2.append(var0);
      var2.append(new Date().getTime());
      var var5: WebBuilder = new WebBuilder(var2.toString());
      var5.hideSystemUI = true;
      var5.cache = true;
      var5.webNetCache = true;
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("webview/web/");
      var5.cacheDirPath = var2.toString();
      var5.hardware = true;
      var5.title = "";
      var5.isSupportEyeProtection = false;
      var5.webType = WebType.GAME_WEB;
      var5.titleBar = true;
      var5.screenOrientation = 0;
      var5.keepScreenOn = true;
      var5.mediaPlaybackRequiresUserGesture = false;
      var var6: Postcard = var1.withSerializable("webSettingKey", var5.build());
      if (var6 != null) {
         var6.navigation();
      }
   }
}

