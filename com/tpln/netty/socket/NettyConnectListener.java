package com.tpln.netty.socket

interface NettyConnectListener {
   public abstract fun onConnect(isSuccess: Boolean, code: Int, msg: String) {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
