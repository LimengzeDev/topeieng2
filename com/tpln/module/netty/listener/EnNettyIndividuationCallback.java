package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.netty.socket.SocketResListener

class EnNettyIndividuationCallback : SocketResListener("S2C0007", 10007L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_INDIVIDUATION_CHANGE", "");
   }
}
