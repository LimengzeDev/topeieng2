package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.netty.socket.SocketResListener

class EnNettyAvPreloadTaskCallback : SocketResListener("S2C0008", 10008L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      LDBus.INSTANCE.sendSpecial("ld_bus_netty_av_preload_change", "");
   }
}
