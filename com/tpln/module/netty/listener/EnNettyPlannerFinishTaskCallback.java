package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.netty.socket.SocketResListener

class EnNettyPlannerFinishTaskCallback : SocketResListener("S2C0006", 10006L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      if (InternationalConfig.getStatus("planner") && var2 != null) {
         LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_MSG_PLANNER_FINISH_TASK", new java.lang.String(var2, Charsets.b));
      }
   }
}
