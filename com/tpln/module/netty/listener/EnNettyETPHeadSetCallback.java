package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.netty.socket.SocketResListener

class EnNettyETPHeadSetCallback : SocketResListener("S2C0009", 10009L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      LDBus.INSTANCE.sendSpecial("ld_bus_netty_etp_headset_change", "");
   }
}
