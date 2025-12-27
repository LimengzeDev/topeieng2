package com.tpln.netty.socket;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

// $VF: synthetic class
public final class f implements ChannelFutureListener {
   public final NettyClient a;

   public final void operationComplete(Future var1) {
      NettyClient.d(this.a, (ChannelFuture)var1);
   }
}
