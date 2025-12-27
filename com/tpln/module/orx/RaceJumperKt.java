package com.tpln.module.orx

import android.text.TextUtils
import com.alibaba.android.arouter.facade.Postcard
import com.alibaba.android.arouter.launcher.ARouter
import com.tope365.readapp.logincomponent.model.bean.GameModel
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.crossprocess.EyeAidlService
import com.tpln.webview.builder.WebBuilder
import com.tpln.webview.builder.WebSetting
import com.tpln.webview.builder.WebType
import java.util.HashMap
import kotlin.jvm.internal.Intrinsics

public fun openRace(gameModel: GameModel) {
   Intrinsics.g(var0, "gameModel");
   var var2: TPSKV = TPSKV.INSTANCE;
   var var3: java.lang.String = TPSKV.INSTANCE.getStudentId();
   var var1: JsonUtil = JsonUtil.INSTANCE;
   TPSKVExtKt.setEtpGameJson(var2, var3, JsonUtil.INSTANCE.toJson(var0));
   EyeAidlService.show(0);
   var2.setIsCrashCourse(0);
   var var7: Postcard = ARouter.getInstance().build("/orx/race/entrance");
   var var8: WebBuilder = new WebBuilder(var0.getGameUrl());
   var8.titleBar = true;
   var8.hideSystemUI = true;
   var8.webType = WebType.GAME_WEB;
   var8.cache = true;
   var8.keepScreenOn = true;
   var8.webNetCache = true;
   var8.isSupportEyeProtection = false;
   var var4: HashMap = new HashMap();
   var var5: java.lang.String = var0.getServerId();
   Intrinsics.f(var5, "serverId");
   var4.put("serviceId", var5);
   var8.gson = var1.toJson(var4);
   var7.withSerializable("webSettingKey", var8.build()).navigation();
}

public fun openRace(gameUrl: String, serverId: String) {
   Intrinsics.g(var0, "gameUrl");
   Intrinsics.g(var1, "serverId");
   EyeAidlService.show(0);
   var var2: StringBuilder = new StringBuilder();
   var2.append("openRace:");
   var2.append(var0);
   var2.append(",serverId=");
   var2.append(var1);
   L.e(var2.toString());
   var var6: Postcard = ARouter.getInstance().build("/orx/race/entrance");
   var var4: WebBuilder = new WebBuilder(var0);
   var4.titleBar = true;
   var4.hideSystemUI = true;
   var4.webType = WebType.GAME_WEB;
   var4.cache = true;
   var4.keepScreenOn = true;
   var4.webNetCache = true;
   var4.isSupportEyeProtection = false;
   var var3: HashMap = new HashMap();
   var3.put("serviceId", var1);
   var4.gson = JsonUtil.INSTANCE.toJson(var3);
   var6.withSerializable("webSettingKey", var4.build()).navigation();
}

public fun toRaceVideo(isFrom: String, url: String, webTitle: String) {
   Intrinsics.g(var0, "isFrom");
   Intrinsics.g(var1, "url");
   Intrinsics.g(var2, "webTitle");
   if (StringsKt.P(var1, "?", false, 2, null)) {
      var var4: StringBuilder = new StringBuilder();
      var4.append(var1);
      var4.append("&timestamp=");
      var4.append(System.currentTimeMillis());
      var1 = var4.toString();
   } else {
      var var9: StringBuilder = new StringBuilder();
      var9.append(var1);
      var9.append("?timestamp=");
      var9.append(System.currentTimeMillis());
      var1 = var9.toString();
   }

   var var10: Postcard = ARouter.getInstance().build("/orx/race/h5helper").withString("IS_FROM", var0);
   var var8: WebBuilder = new WebBuilder(var1);
   var8.webType = WebType.WEB;
   var8.isFileAccess = true;
   var8.hardware = true;
   var8.hideSystemUI = true;
   if (TextUtils.isEmpty(var2)) {
      var0 = null;
   } else {
      var0 = var2;
   }

   var8.title = var0;
   var8.titleBar = TextUtils.isEmpty(var2) xor true;
   var8.keepScreenOn = true;
   var8.isSupportEyeProtection = false;
   var10.withSerializable("webSettingKey", new WebSetting(var8)).navigation();
}

public fun toTalentShowH5Voice(url: String, webTitle: String) {
   Intrinsics.g(var0, "url");
   Intrinsics.g(var1, "webTitle");
   var var2: Postcard = ARouter.getInstance().build("/orx/race/h5helper").withString("IS_FROM", "1");
   var var3: WebBuilder = new WebBuilder(var0);
   var3.webType = WebType.WEB;
   var3.isFileAccess = true;
   var3.hardware = true;
   var3.hideSystemUI = true;
   var3.title = var1;
   var3.titleBar = true;
   var3.isSupportEyeProtection = false;
   var2.withSerializable("webSettingKey", new WebSetting(var3)).navigation();
}

