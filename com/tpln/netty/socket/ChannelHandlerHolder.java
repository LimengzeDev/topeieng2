package com.tpln.netty.socket

import io.netty.channel.ChannelHandler

interface ChannelHandlerHolder {
   public abstract fun handlers(): Array<ChannelHandler> {
   }
}
