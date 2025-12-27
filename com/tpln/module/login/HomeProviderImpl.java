package com.tpln.module.login

import android.app.Activity
import android.content.Context
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.bean.LoginModel
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.router.provider.IHomeProvider
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.module.start.utils.DeskTopUtil
import kotlin.jvm.internal.Intrinsics

@Route(name = "登录模块服务", path = "/home/homeProviderImpl")
class HomeProviderImpl : IHomeProvider {
   public open fun init(context: Context?) {
   }

   public open fun saveEvaluationStatus() {
      var var2: TPSKV = TPSKV.INSTANCE;
      var var1: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
      if (var1 != null) {
         var1.setIsChild(-1);
      }

      var2.setIsChild(-1);
      if (AppManagerKt.isSupportDeskTop()) {
         DeskTopUtil.INSTANCE.updateLoginData(var1);
      } else {
         TPSKVExtKt.setUserInfo(var2, var1);
      }
   }

   public open fun toGuideOrMain(activity: Activity, index: Int) {
      Intrinsics.g(var1, "activity");
      var var3: TPSKV = TPSKV.INSTANCE;
      var var4: LoginModel = TPSKVExtKt.getUserInfo(TPSKV.INSTANCE);
      if (var4 != null) {
         var4.setIsChild(-1);
      }

      var3.setIsChild(-1);
      if (AppManagerKt.isSupportDeskTop()) {
         DeskTopUtil.INSTANCE.updateLoginData(var4);
         LoginUtilsKt.toGuideOrMainFunction(var1);
      } else if (var4 != null) {
         LoginUtilsKt.thenLogin(var1, var4);
      }
   }
}
