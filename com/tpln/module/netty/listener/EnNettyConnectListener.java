package com.tpln.module.netty.listener

import android.util.Log
import com.tpln.core.utils.LDBus
import com.tpln.module.netty.NettyConstants
import com.tpln.netty.socket.NettyConnectListener
import kotlin.jvm.internal.Intrinsics

class EnNettyConnectListener : NettyConnectListener {
   public final var mLastRequestRewardTime: Long
      internal set


   public override fun onConnect(isSuccess: Boolean, code: Int, msg: String) {
      Intrinsics.g(var3, "msg");
      var var4: NettyConstants = NettyConstants.INSTANCE;
      if (NettyConstants.INSTANCE.getNettyConnectedTime() == 0L) {
         var4.setNettyConnectedTime(System.currentTimeMillis());
      }

      if (System.currentTimeMillis() - this.mLastRequestRewardTime >= 3600000L) {
         this.mLastRequestRewardTime = System.currentTimeMillis();
         if (var1) {
            Log.e("netty", "Netty连接成功");
         } else {
            LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_REQUEST_REWARD_GOLD", "");
            var var5: StringBuilder = new StringBuilder();
            var5.append("Netty连接失败，或断开连接, code = ");
            var5.append(var2);
            var5.append(", msg = ");
            var5.append(var3);
            Log.e("netty", var5.toString());
         }
      }
   }

   public fun resetNettyConnectTime() {
      NettyConstants.INSTANCE.setNettyConnectedTime(0L);
   }
}
