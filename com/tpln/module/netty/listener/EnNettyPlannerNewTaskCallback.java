package com.tpln.module.netty.listener

import com.tpln.core.utils.LDBus
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.netty.socket.SocketResListener

class EnNettyPlannerNewTaskCallback : SocketResListener("S2C0005", 10005L, false) {
   public override fun onResponse(code: Int, data: ByteArray?) {
      if (InternationalConfig.getStatus("planner") && var2 != null) {
         LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_MSG_PLANNER_NEW_TASK", new java.lang.String(var2, Charsets.b));
      }
   }
}
