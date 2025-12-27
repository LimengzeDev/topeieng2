package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

// $VF: synthetic class
public final class c implements ChannelFutureListener {
   public final NettyClient a;
   public final SocketResListener b;

   public final void operationComplete(Future var1) {
      NettyClient.a(this.a, this.b, (ChannelFuture)var1);
   }
}
