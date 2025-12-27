package com.tpln.netty

import android.app.Activity
import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build.VERSION
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.netty.activity.LogActivity
import com.tpln.netty.receiver.DuzeReceiver
import com.tpln.netty.socket.NettyClient
import com.tpln.netty.socket.NettyConnectListener
import com.tpln.netty.socket.SocketResListener
import com.tpln.netty.util.NetUti
import java.util.LinkedHashMap
import kotlin.jvm.internal.Intrinsics

object TpNetty private constructor() {
   @JvmStatic
   public TpNetty INSTANCE = new TpNetty();

   private final val dozeReceiver: DuzeReceiver = new DuzeReceiver()
   public final var isDeviceIdle: Boolean
      internal set
   public final val tpNettyClientList: MutableMap<Int, NettyClient> = new LinkedHashMap()


   public fun addRespListener(messageSource: Int, listener: SocketResListener) {
      Intrinsics.g(var2, "listener");
      var var3: NettyClient = tpNettyClientList.get(var1);
      if (var3 != null) {
         var3.addRespListener(var2);
      }
   }

   public fun checkAndReConnect() {
      var var1: java.util.Iterator = tpNettyClientList.values().iterator();

      while (var1.hasNext()) {
         (var1.next() as NettyClient).updateReadAndWriteTime();
      }

      isDeviceIdle = false;
      NetUti.INSTANCE.nettLog("-----开始检查是否连接，未连接的话进行重连-----");

      for (NettyClient var2 : tpNettyClientList.values()) {
         if (!var2.isConnectedAndAuth()) {
            NetUti.INSTANCE.nettLog("-----未连接,进行连接-----");
            var2.connect();
         } else {
            NetUti.INSTANCE.nettLog("-----连接中,不做操作-----");
         }
      }
   }

   public fun getNettyClient(messageSource: Int): NettyClient? {
      return tpNettyClientList.get(var1);
   }

   public fun init(cluster: String, messageSource: Int, callBack: NettyConnectListener?, messageDest: Int) {
      Intrinsics.g(var1, "cluster");
      var var5: Boolean;
      if (var1.length() == 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!var5) {
         var var6: java.util.Map = tpNettyClientList;
         if (!tpNettyClientList.containsKey(var2)) {
            var var7: NettyClient = NettyClient.Companion.getInstance$default(NettyClient.Companion, var1, var2, null, var4, 4, null);
            var7.setUserIsOnline(true);
            var7.requestHost(var3);
            var6.put(var2, var7);
            var var8: StringBuilder = new StringBuilder();
            var8.append("初始化netty连接--获取地址成功--1 messageSource:");
            var8.append(var2);
            var8.append(' ');
            L.el$default(var8.toString(), null, 2, null);
         } else {
            var var9: NettyClient = this.getNettyClient(var2);
            if (var9 != null) {
               var9.setUserIsOnline(true);
            }

            var var10: NettyClient = this.getNettyClient(var2);
            if (var10 != null) {
               var10.requestHost(var3);
            }

            var var11: StringBuilder = new StringBuilder();
            var11.append("初始化netty连接--获取地址成功--2 messageSource:");
            var11.append(var2);
            var11.append(' ');
            L.el$default(var11.toString(), null, 2, null);
         }
      } else {
         throw new Exception("集群不能为空");
      }
   }

   public fun isConnectSuccess(messageSource: Int): Boolean {
      var var3: NettyClient = tpNettyClientList.get(var1);
      var var2: Boolean;
      if (var3 != null) {
         var2 = var3.isConnectedAndAuth();
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun logOut() {
      var var2: java.util.Iterator = tpNettyClientList.keySet().iterator();

      while (var2.hasNext()) {
         var var1: Int = (var2.next() as java.lang.Number).intValue();
         var var4: java.util.Map = tpNettyClientList;
         var var3: NettyClient = tpNettyClientList.get(var1);
         if (var3 != null) {
            var3.setUserIsOnline(false);
         }

         var3 = var4.get(var1) as NettyClient;
         if (var3 != null) {
            var3.clearListener();
         }
      }

      tpNettyClientList.clear();
   }

   public fun registerDeviceIdleReceiver(context: Context) {
      Intrinsics.g(var1, "context");
      var var2: IntentFilter = new IntentFilter();
      if (VERSION.SDK_INT >= 23) {
         var2.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
      }

      var1.registerReceiver(dozeReceiver, var2);
   }

   public fun removeRespListener(messageSource: Int, listener: SocketResListener) {
      Intrinsics.g(var2, "listener");
      var var3: NettyClient = tpNettyClientList.get(var1);
      if (var3 != null) {
         var3.removeRespListener(var2);
      }
   }

   public fun sendMsg(byteArray: ByteArray, messageSource: Int, listener: SocketResListener?, url: String?) {
      Intrinsics.g(var1, "byteArray");
      var var5: NettyClient = tpNettyClientList.get(var2);
      if (var5 != null) {
         var5.send(var1, var3, var4);
         if (var3 != null) {
            var3.onResponse(-1, null);
         }
      }
   }

   public fun startNettyLogActivity(activity: Activity?) {
      if (var1 != null) {
         var var2: Intent = new Intent(var1, LogActivity::class.java);
         var2.addFlags(268435456);
         var1.startActivity(var2);
      } else {
         var var3: Intent = new Intent(AppManagerKt.getApplication(), LogActivity::class.java);
         var3.addFlags(268435456);
         var var4: Application = AppManagerKt.getApplication();
         if (var4 != null) {
            var4.startActivity(var3);
         }
      }
   }

   public fun unRegisterDeviceIdleReceiver(context: Context) {
      Intrinsics.g(var1, "context");
      if (VERSION.SDK_INT >= 23) {
         try {
            var1.unregisterReceiver(dozeReceiver);
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }
   }
}
