package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.netty.socket.SocketResListener

class EnNettyRewardGoldCallback : SocketResListener("S2C0002", 10002L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_REQUEST_REWARD_GOLD", "");
   }
}
