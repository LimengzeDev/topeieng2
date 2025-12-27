package com.tpln.crossprocess

import android.app.Application
import android.content.Context
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.router.provider.ConnectionCallback
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.PadType

object EyeAidlService private constructor() {
   @JvmStatic
   public EyeAidlService INSTANCE = new EyeAidlService();

   public const val TAG: String = "EyeProtectionService"
   private final val mProvider: EyeProtectionProvider = ARouter.getInstance().navigation(EyeProtectionProvider.class) as EyeProtectionProvider


   @JvmStatic
   public fun bindEyeService() {
      if (AppManagerKt.getDeviceType() === PadType.I3 || AppManagerKt.getDeviceType() === PadType.I4 || AppManagerKt.getDeviceType() === PadType.I5) {
         var var1: EyeProtectionProvider = mProvider;
         var var0: Application = AppManagerKt.getApplication();
         var var2: Context;
         if (var0 != null) {
            var2 = var0.getApplicationContext();
         } else {
            var2 = null;
         }

         var1.bindService(var2, new ConnectionCallback() {
            @Override
            public void onConnection() {
               L.d("视力保护服务绑定成功！！！");
               EyeAidlService.access$getMProvider$p().setToken(TPSKV.INSTANCE.getToken());
               EyeAidlService.access$getMProvider$p().setFrom(1);
            }

            @Override
            public void onDisConnection() {
               L.e("EyeProtectionService------>onConnection: 护眼服务绑定失败");
            }
         });
      }
   }

   @JvmStatic
   public fun show(isShow: Int) {
      var var1: Boolean = false;
      if (var0 == 1) {
         var1 = false;
         if (!AppManagerKt.isSchoolStudent()) {
            var1 = true;
         }
      }

      mProvider.show(var1);
   }
}
