package com.tpln.netty.socket

import io.netty.channel.socket.SocketChannel

interface ReconnectSuccessHolder {
   public abstract fun reconnectSuccess(channel: SocketChannel?) {
   }
}
