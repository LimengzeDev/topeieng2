package com.tpln.module.netty.listener

import com.tope365.readapp.maincomponent.ext.TPSKVExtKt
import com.tpln.core.storage.TPSKV
import com.tpln.netty.socket.SocketResListener

class EnNettyTaskListRespCallback : SocketResListener("S2C0003", 10003L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      TPSKVExtKt.setNeedRequestTaskList(TPSKV.INSTANCE, true);
   }
}
