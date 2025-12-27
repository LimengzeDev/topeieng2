package com.tpln.netty.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import android.os.Build.VERSION
import com.tpln.netty.TpNetty
import com.tpln.netty.util.NetUti
import kotlin.jvm.internal.Intrinsics

class DuzeReceiver : BroadcastReceiver {
   public open fun onReceive(context: Context?, intent: Intent?) {
      var var7: java.lang.String;
      if (var2 != null) {
         var7 = var2.getAction();
      } else {
         var7 = null;
      }

      if (Intrinsics.b(var7, "android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
         if (VERSION.SDK_INT >= 23) {
            var var8: Any = null;
            if (var1 != null) {
               var8 = var1.getSystemService("power");
            }

            var var5: PowerManager = var8 as PowerManager;
            var var3: Boolean;
            if (var8 as PowerManager != null) {
               var3 = var5.isDeviceIdleMode();
            } else {
               var3 = false;
            }

            if (var3) {
               TpNetty.INSTANCE.setDeviceIdle(true);
               NetUti.INSTANCE.nettLog("------------------设备进入休眠省电模式------------------");
            } else {
               var var6: TpNetty = TpNetty.INSTANCE;
               TpNetty.INSTANCE.setDeviceIdle(false);
               NetUti.INSTANCE.nettLog("------------------设备退出休眠省电模式------------------");
               var6.checkAndReConnect();
            }
         } else {
            TpNetty.INSTANCE.setDeviceIdle(false);
            NetUti.INSTANCE.nettLog("------------------设备不支持休眠模式------------------");
         }
      }
   }
}
